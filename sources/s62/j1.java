package s62;

import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import kotlinx.coroutines.flow.g3;
import qb2.u8;
import wq4.a72;
import wq4.he1;
import wq4.ji1;
import wq4.jp1;
import wq4.px3;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class j1 extends r62.s {

    /* renamed from: c, reason: collision with root package name */
    public final String f352205c;

    /* renamed from: d, reason: collision with root package name */
    public long f352206d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f352205c = "LiveUpdateFinderObjectInterceptor";
    }

    @Override // r62.q
    public void c() {
        this.f352206d = 0L;
    }

    @Override // r62.s
    public void d(LinkedList msgList) {
        Object next;
        com.tencent.mm.protobuf.g byteString;
        FinderObjectDesc objectDesc;
        FinderObjectDesc objectDesc2;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        FinderObjectDesc objectDesc3;
        LinkedList<FinderMedia> media2;
        FinderMedia finderMedia2;
        FinderObjectDesc objectDesc4;
        jp1 liveInfo;
        kotlin.jvm.internal.o.g(msgList, "msgList");
        Iterator it = msgList.iterator();
        ji1 liveDesc = null;
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                long j16 = ((xa1) next).getLong(12);
                do {
                    Object next2 = it.next();
                    long j17 = ((xa1) next2).getLong(12);
                    if (j16 < j17) {
                        next = next2;
                        j16 = j17;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        xa1 xa1Var = (xa1) next;
        if ((xa1Var != null ? xa1Var.getLong(12) : 0L) < this.f352206d) {
            StringBuilder sb6 = new StringBuilder("skip this updateFinderObject by invalid seq. [");
            sb6.append(xa1Var != null ? xa1Var.getLong(12) : 0L);
            sb6.append(" : ");
            sb6.append(this.f352206d);
            sb6.append(']');
            m2.j(this.f352205c, sb6.toString(), null);
            return;
        }
        tb2.e eVar = this.f342852a;
        if (xa1Var != null && (byteString = xa1Var.getByteString(4)) != null) {
            this.f352206d = xa1Var.getLong(12);
            he1 he1Var = new he1();
            try {
                he1Var.parseFrom(byteString.g());
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
            int i16 = 5;
            if (ah0.v.y((int) he1Var.getLong(5), 2)) {
                zd2.v0 v0Var = (zd2.v0) eVar.a(zd2.v0.class);
                String str = "updateCoverInfo updateFinderInfo.cover_img:" + ((px3) he1Var.getCustom(1));
                String str2 = v0Var.f444143f;
                m2.j(str2, str, null);
                px3 px3Var = (px3) he1Var.getCustom(1);
                if (px3Var != null) {
                    String string = px3Var.getString(0);
                    String string2 = he1Var.getString(2);
                    m2.j(str2, "updateCoverInfo url:" + string + " token:" + string2, null);
                    if (!(string == null || string.length() == 0)) {
                        StringBuilder sb7 = new StringBuilder();
                        sb7.append(string);
                        sb7.append(string2 != null ? string2 : "");
                        String string3 = sb7.toString();
                        v0Var.f444171k2 = string3;
                        FinderObject finderObject = v0Var.f444180m;
                        if (!((finderObject == null || (liveInfo = finderObject.getLiveInfo()) == null || liveInfo.getInteger(17) != 1) ? false : true)) {
                            FinderObject finderObject2 = v0Var.f444180m;
                            ji1 liveDesc2 = (finderObject2 == null || (objectDesc4 = finderObject2.getObjectDesc()) == null) ? null : objectDesc4.getLiveDesc();
                            if (liveDesc2 != null) {
                                liveDesc2.set(0, string3);
                            }
                        }
                        FinderObject finderObject3 = v0Var.f444180m;
                        if (finderObject3 != null && (objectDesc3 = finderObject3.getObjectDesc()) != null && (media2 = objectDesc3.getMedia()) != null && (finderMedia2 = (FinderMedia) ph5.n0.X(media2)) != null) {
                            finderMedia2.setThumbUrl(string3);
                            finderMedia2.setWidth(px3Var.getInteger(2));
                            finderMedia2.setHeight(px3Var.getInteger(1));
                            finderMedia2.setCoverUrl(string);
                            finderMedia2.setCover_url_token(string2);
                        }
                        ((g3) ((zd2.z0) v0Var.business(zd2.z0.class)).f444369p).i(string3);
                    }
                }
                FinderObject finderObject4 = v0Var.f444180m;
                if (finderObject4 != null && (objectDesc2 = finderObject4.getObjectDesc()) != null && (media = objectDesc2.getMedia()) != null && (finderMedia = (FinderMedia) ph5.n0.X(media)) != null) {
                    LinkedList list = he1Var.getList(3);
                    if ((list != null ? list.size() : 0) > 0) {
                        finderMedia.setLive_cover_imgs(he1Var.getList(3));
                    }
                }
                i16 = 5;
            }
            if (ah0.v.y((int) he1Var.getLong(i16), 1)) {
                zd2.v0 v0Var2 = (zd2.v0) eVar.a(zd2.v0.class);
                v0Var2.L1 = he1Var.getString(0);
                v0Var2.M1 = he1Var.getString(4);
                FinderObject finderObject5 = v0Var2.f444180m;
                FinderObjectDesc objectDesc5 = finderObject5 != null ? finderObject5.getObjectDesc() : null;
                if (objectDesc5 != null) {
                    objectDesc5.setDescription(he1Var.getString(0));
                }
                FinderObject finderObject6 = v0Var2.f444180m;
                if (finderObject6 != null && (objectDesc = finderObject6.getObjectDesc()) != null) {
                    liveDesc = objectDesc.getLiveDesc();
                }
                if (liveDesc != null) {
                    liveDesc.set(1, he1Var.getString(4));
                }
            }
            if (ah0.v.y((int) he1Var.getLong(5), 3)) {
                ((zd2.v0) eVar.a(zd2.v0.class)).R3 = (a72) he1Var.getCustom(6);
                u8.f334992a.c(eVar);
            }
        }
        ((zd2.v0) eVar.a(zd2.v0.class)).R6();
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20036};
    }
}
