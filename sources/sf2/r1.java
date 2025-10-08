package sf2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import pp2.ia;
import wq4.dd2;
import wq4.zd2;

/* loaded from: classes2.dex */
public class r1 extends BaseFinderFeed {

    /* renamed from: d */
    public boolean f355559d;

    /* renamed from: e */
    public boolean f355560e;

    /* renamed from: f */
    public boolean f355561f;

    /* renamed from: g */
    public final oh5.g f355562g;

    /* renamed from: h */
    public final List f355563h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(FinderItem feedObject) {
        super(feedObject);
        kotlin.jvm.internal.o.g(feedObject, "feedObject");
        this.f355562g = oh5.h.a(q1.f355532d);
        this.f355563h = new ArrayList();
    }

    @Override // com.tencent.mm.plugin.finder.model.BaseFinderFeed
    public void I0() {
        super.I0();
        this.f355561f = false;
    }

    public final boolean K1() {
        dd2 dd2Var;
        if (!(O1() && j42.i0.f(getFeedObject().getFeedObject()))) {
            return false;
        }
        if (getFeedObject().isLongVideo()) {
            return true;
        }
        zd2 object_extend = getFeedObject().getFeedObject().getObject_extend();
        return (object_extend == null || (dd2Var = (dd2) object_extend.getCustom(54)) == null || !dd2Var.getBoolean(0)) ? false : true;
    }

    public final boolean L1() {
        if (!(O1() && j42.i0.f(getFeedObject().getFeedObject()))) {
            return false;
        }
        if (getFeedObject().isLongVideo()) {
            return true;
        }
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        return ((Number) a20.f119093k4.p()).intValue() == 1;
    }

    public final boolean M1(boolean z16) {
        if (L1()) {
            return z16 || rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_FINDER_BULLET_SWITCH_BOOLEAN, true);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean N1() {
        /*
            r4 = this;
            boolean r0 = r4.O1()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L26
            com.tencent.mm.plugin.finder.storage.FinderItem r0 = r4.getFeedObject()
            com.tencent.mm.protocal.protobuf.FinderObject r0 = r0.getFeedObject()
            oh5.g r3 = j42.i0.f276623a
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.o.g(r0, r3)
            int r0 = r0.getPermissionFlag()
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 != 0) goto L21
            r0 = r2
            goto L22
        L21:
            r0 = r1
        L22:
            if (r0 == 0) goto L26
            r0 = r2
            goto L27
        L26:
            r0 = r1
        L27:
            if (r0 != 0) goto L2a
            return r1
        L2a:
            com.tencent.mm.plugin.finder.storage.FinderItem r0 = r4.getFeedObject()
            boolean r0 = r0.isLongVideo()
            if (r0 == 0) goto L35
            return r2
        L35:
            java.lang.Class<ap.i> r0 = ap.i.class
            bv4.m r0 = bv4.n0.c(r0)
            java.lang.String r3 = "getService(...)"
            kotlin.jvm.internal.o.f(r0, r3)
            ap.i r0 = (ap.i) r0
            com.tencent.mm.plugin.finder.storage.a20 r0 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            o32.g r0 = com.tencent.mm.plugin.finder.storage.a20.f119093k4
            java.lang.Object r0 = r0.p()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 != r2) goto L53
            r1 = r2
        L53:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: sf2.r1.N1():boolean");
    }

    public final boolean O1() {
        boolean z16;
        boolean z17;
        if (!getFeedObject().isPostFinish()) {
            return false;
        }
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f119230t6).getValue()).p()).intValue() != 1) {
            if (((Boolean) a20Var.G().p()).booleanValue()) {
                z16 = true;
            } else {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                z16 = false;
            }
            if (z16 || vs4.c.a()) {
                z17 = true;
            } else {
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                z17 = false;
            }
            if (!z17) {
                return false;
            }
        }
        return !((ad0) ((ia) bv4.n0.c(ia.class))).isTeenMode();
    }

    public final List P1(List data) {
        kotlin.jvm.internal.o.g(data, "data");
        ArrayList arrayList = new ArrayList();
        Iterator it = data.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            List list = this.f355563h;
            if (!zHasNext) {
                ArrayList arrayList2 = (ArrayList) list;
                arrayList2.addAll(arrayList);
                com.tencent.mm.sdk.platformtools.m2.j("FinderFeedVideo", "mergeBulletList: bullet list size = " + arrayList2.size() + ", increase size = " + arrayList.size(), null);
                return arrayList;
            }
            e32.c cVar = (e32.c) it.next();
            Iterator it5 = ((ArrayList) list).iterator();
            int i16 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    i16 = -1;
                    break;
                }
                if (((e32.c) it5.next()).f218146a.getLong(0) == cVar.f218146a.getLong(0)) {
                    break;
                }
                i16++;
            }
            if (i16 >= 0) {
                cVar.f218146a.getLong(0);
            } else {
                arrayList.add(cVar);
            }
        }
    }
}
