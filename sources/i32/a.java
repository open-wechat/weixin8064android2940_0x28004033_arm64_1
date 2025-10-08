package i32;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import g32.s2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import nt0.w1;
import oh5.n;
import ph5.d0;

/* loaded from: classes2.dex */
public final class a implements k {

    /* renamed from: a */
    public long f266591a;

    /* renamed from: b */
    public String f266592b = "";

    @Override // i32.k
    public boolean a(com.tencent.mm.plugin.finder.feed.model.e loadedInfo, int i16) {
        o.g(loadedInfo, "loadedInfo");
        return false;
    }

    @Override // i32.k
    public boolean b(com.tencent.mm.plugin.finder.feed.model.e loadedInfo, int i16) {
        o.g(loadedInfo, "loadedInfo");
        return false;
    }

    @Override // i32.k
    public boolean c(s2 resp, int i16, int i17) {
        FinderObject finderObject;
        int i18;
        Object next;
        o.g(resp, "resp");
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((n) a20.U1).getValue()).p()).intValue() == 1) {
            this.f266591a = resp.d().getLong(12);
            String string = resp.d().getString(19);
            if (string == null) {
                string = "";
            }
            this.f266592b = string;
            if (this.f266591a != 0 && !x8.K0(string)) {
                LinkedList list = resp.getList(1);
                if (list != null) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        if (((FinderObject) next).getId() == this.f266591a) {
                            break;
                        }
                    }
                    finderObject = (FinderObject) next;
                } else {
                    finderObject = null;
                }
                if (finderObject != null) {
                    LinkedList<FinderCommentInfo> likeList = finderObject.getLikeList();
                    o.f(likeList, "getLikeList(...)");
                    Iterator<FinderCommentInfo> it5 = likeList.iterator();
                    int i19 = 0;
                    while (true) {
                        i18 = -1;
                        if (!it5.hasNext()) {
                            i19 = -1;
                            break;
                        }
                        if (o.b(it5.next().getUsername(), w1.s())) {
                            break;
                        }
                        i19++;
                    }
                    if (i19 > 1) {
                        finderObject.getLikeList().add(1, finderObject.getLikeList().remove(i19));
                    }
                    LinkedList<FinderCommentInfo> likeList2 = finderObject.getLikeList();
                    o.f(likeList2, "getLikeList(...)");
                    Iterator<FinderCommentInfo> it6 = likeList2.iterator();
                    int i26 = 0;
                    while (true) {
                        if (!it6.hasNext()) {
                            break;
                        }
                        if (o.b(it6.next().getUsername(), this.f266592b)) {
                            i18 = i26;
                            break;
                        }
                        i26++;
                    }
                    if (i18 > 0) {
                        finderObject.getLikeList().add(0, finderObject.getLikeList().remove(i18));
                    }
                    StringBuilder sb6 = new StringBuilder("meExistIndex=");
                    sb6.append(i19);
                    sb6.append(" friendExistIndex=");
                    sb6.append(i18);
                    sb6.append(" redDotUsername=");
                    sb6.append(this.f266592b);
                    sb6.append(" self=");
                    sb6.append(w1.s());
                    sb6.append("likeList=");
                    LinkedList<FinderCommentInfo> likeList3 = finderObject.getLikeList();
                    o.f(likeList3, "getLikeList(...)");
                    ArrayList arrayList = new ArrayList(d0.q(likeList3, 10));
                    Iterator<T> it7 = likeList3.iterator();
                    while (it7.hasNext()) {
                        arrayList.add(((FinderCommentInfo) it7.next()).getUsername());
                    }
                    sb6.append(arrayList);
                    m2.j("Finder.AdjustOrderAvatarInterceptor", sb6.toString(), null);
                }
            }
        }
        return false;
    }
}
