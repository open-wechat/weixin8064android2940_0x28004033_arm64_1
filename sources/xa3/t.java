package xa3;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import ph5.n0;
import wq4.f72;
import wq4.h72;
import wq4.k72;
import wq4.lh4;

/* loaded from: classes9.dex */
public final class t {
    public t(kotlin.jvm.internal.i iVar) {
    }

    public final u a(lh4 data) {
        LinkedList list;
        LinkedList list2;
        FinderObjectDesc objectDesc;
        FinderContact contact;
        kotlin.jvm.internal.o.g(data, "data");
        u uVar = new u();
        uVar.f421964a = Long.valueOf(data.getLong(4));
        uVar.f421965b = data.getString(2);
        FinderObject finderObject = (FinderObject) data.getCustom(0);
        String nickname = (finderObject == null || (contact = finderObject.getContact()) == null) ? null : contact.getNickname();
        if (nickname == null) {
            nickname = "";
        }
        uVar.f421969f = nickname;
        LinkedList list3 = data.getList(1);
        kotlin.jvm.internal.o.f(list3, "getRefObjectList(...)");
        uVar.f421978o = list3;
        FinderObject finderObject2 = (FinderObject) data.getCustom(0);
        f72 mvInfo = (finderObject2 == null || (objectDesc = finderObject2.getObjectDesc()) == null) ? null : objectDesc.getMvInfo();
        if (mvInfo != null && (list2 = mvInfo.getList(0)) != null) {
            uVar.f421970g.addAll(list2);
        }
        if (mvInfo != null && (list = mvInfo.getList(5)) != null) {
            uVar.f421971h.addAll(list);
        }
        uVar.f421972i = mvInfo != null ? (h72) mvInfo.getCustom(2) : null;
        FinderObject finderObject3 = (FinderObject) data.getCustom(0);
        uVar.f421973j = finderObject3 != null ? finderObject3.getContact() : null;
        uVar.f421980q = (FinderObject) data.getCustom(0);
        uVar.f421988y = mvInfo != null ? mvInfo.getInteger(6) : 0;
        return uVar;
    }

    public final void b(FinderObject obj, u mv5) {
        boolean z16;
        boolean z17;
        f72 mvInfo;
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        kotlin.jvm.internal.o.g(obj, "obj");
        kotlin.jvm.internal.o.g(mv5, "mv");
        mv5.f421966c = Long.valueOf(obj.getId());
        mv5.f421967d = obj.getObjectNonceId();
        FinderContact contact = obj.getContact();
        String nickname = contact != null ? contact.getNickname() : null;
        if (nickname == null) {
            nickname = "";
        }
        mv5.f421969f = nickname;
        mv5.f421973j = obj.getContact();
        String str = mv5.f421968e;
        if ((str == null || str.length() == 0) && (objectDesc = obj.getObjectDesc()) != null && (media = objectDesc.getMedia()) != null && (finderMedia = (FinderMedia) n0.X(media)) != null) {
            mv5.f421968e = finderMedia.getThumbUrl() + finderMedia.getThumb_url_token();
        }
        FinderObjectDesc objectDesc2 = obj.getObjectDesc();
        if (objectDesc2 != null && (mvInfo = objectDesc2.getMvInfo()) != null) {
            mv5.f421972i = (h72) mvInfo.getCustom(2);
            LinkedList list = mvInfo.getList(0);
            kotlin.jvm.internal.o.f(list, "getOrderedTrackList(...)");
            mv5.f421970g = list;
            LinkedList list2 = mvInfo.getList(5);
            kotlin.jvm.internal.o.f(list2, "getOrdered_track_list_flex_clip(...)");
            mv5.f421971h = list2;
            mv5.f421988y = mvInfo.getInteger(6);
        }
        mv5.f421974k = obj.getLikeCount();
        mv5.f421975l = obj.getForwardCount();
        mv5.f421976m = obj.getCommentCount();
        mv5.f421977n = obj.getLikeFlag() != 0;
        mv5.f421980q = obj;
        if (mv5.f421988y == 1) {
            Iterator it = mv5.f421971h.iterator();
            int i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    z16 = true;
                    break;
                }
                Object next = it.next();
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                LinkedList list3 = ((k72) next).getList(11);
                kotlin.jvm.internal.o.f(list3, "getFeature_list(...)");
                Set setY0 = ph5.z.y0(new Integer[]{0, 1, 2});
                Iterator it5 = list3.iterator();
                while (true) {
                    if (it5.hasNext()) {
                        if (!setY0.contains(Integer.valueOf(((Number) it5.next()).intValue()))) {
                            z17 = false;
                            break;
                        }
                    } else {
                        z17 = true;
                        break;
                    }
                }
                if (!z17) {
                    z16 = false;
                    break;
                }
                i16 = i17;
            }
            if (z16) {
                return;
            }
            int i18 = 0;
            for (Object obj2 : mv5.f421971h) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                k72 k72Var = (k72) obj2;
                k72 k72Var2 = new k72();
                k72Var2.set(1, Integer.valueOf(k72Var.getInteger(1)));
                k72Var2.set(0, Long.valueOf(k72Var.getLong(0)));
                k72Var2.set(4, 0L);
                mv5.f421971h.set(i18, k72Var2);
                i18 = i19;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(wq4.lh4 r17, di5.l r18) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xa3.t.c(wq4.lh4, di5.l):void");
    }

    public final FinderObject d(u musicMv) {
        kotlin.jvm.internal.o.g(musicMv, "musicMv");
        FinderObject finderObject = musicMv.f421980q;
        if (finderObject != null) {
            if (!(finderObject.getId() != 0)) {
                finderObject = null;
            }
            if (finderObject != null) {
                return finderObject;
            }
        }
        FinderObject finderObject2 = musicMv.f421983t;
        if (finderObject2 == null) {
            return null;
        }
        if (finderObject2.getId() != 0) {
            return finderObject2;
        }
        return null;
    }

    public final boolean e(u musicMv) {
        kotlin.jvm.internal.o.g(musicMv, "musicMv");
        return d(musicMv) != null;
    }
}
