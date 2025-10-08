package s72;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.a02;
import wq4.a04;
import wq4.al2;
import wq4.an0;
import wq4.b36;
import wq4.bz3;
import wq4.i36;
import wq4.j36;
import wq4.jp1;
import wq4.jp3;
import wq4.l36;
import wq4.p36;
import wq4.q36;
import wq4.rq0;
import wq4.s36;
import wq4.u74;
import wq4.x36;
import wq4.zd2;
import wq4.zg0;
import x52.nl;

/* loaded from: classes3.dex */
public final class b2 extends u42.c implements u42.h, v42.d {

    /* renamed from: y */
    public static final int f352804y;

    /* renamed from: e */
    public final String f352805e;

    /* renamed from: f */
    public boolean f352806f;

    /* renamed from: g */
    public boolean f352807g;

    /* renamed from: h */
    public boolean f352808h;

    /* renamed from: i */
    public boolean f352809i;

    /* renamed from: m */
    public boolean f352810m;

    /* renamed from: n */
    public boolean f352811n;

    /* renamed from: o */
    public boolean f352812o;

    /* renamed from: p */
    public boolean f352813p;

    /* renamed from: q */
    public boolean f352814q;

    /* renamed from: r */
    public boolean f352815r;

    /* renamed from: s */
    public boolean f352816s;

    /* renamed from: t */
    public long f352817t;

    /* renamed from: u */
    public kotlinx.coroutines.q2 f352818u;

    /* renamed from: v */
    public kotlinx.coroutines.q2 f352819v;

    /* renamed from: w */
    public Runnable f352820w;

    /* renamed from: x */
    public byte[] f352821x;

    static {
        nl nlVar = nl.f420402a;
        f352804y = ((Number) ((o32.g) ((oh5.n) nl.K2).getValue()).p()).intValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f352805e = "Finder.LiveConvertMainController";
    }

    /* JADX WARN: Path cross not found for [B:213:0x01df, B:216:0x01e6], limit reached: 143 */
    /* JADX WARN: Removed duplicated region for block: B:157:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:299:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:282:0x043f -> B:283:0x0443). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:284:0x0451 -> B:285:0x045d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object M3(s72.b2 r32, kotlinx.coroutines.x0 r33, wq4.v61 r34, android.content.Context r35, com.tencent.mm.protocal.protobuf.FinderObject r36, wq4.al2 r37, wq4.jp1 r38, wq4.an0 r39, kotlin.coroutines.Continuation r40) {
        /*
            Method dump skipped, instructions count: 1167
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.b2.M3(s72.b2, kotlinx.coroutines.x0, wq4.v61, android.content.Context, com.tencent.mm.protocal.protobuf.FinderObject, wq4.al2, wq4.jp1, wq4.an0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // u42.c
    public void C3() {
        jp3 jp3Var;
        jp3 jp3Var2;
        jp3 jp3Var3;
        LinkedList list;
        Object next;
        LinkedList list2;
        Object next2;
        LinkedList list3;
        Object next3;
        FinderItem feedObject;
        BaseFinderFeed baseFinderFeed = this.f369882d.f369889h;
        FinderObject finderObject = (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null) ? null : feedObject.getFinderObject();
        an0 an0VarD = finderObject != null ? FinderItem.Companion.d(finderObject) : null;
        boolean z16 = finderObject != null && FinderItem.Companion.f(finderObject);
        this.f352806f = z16;
        String str = this.f352805e;
        if (z16) {
            Integer numValueOf = an0VarD != null ? Integer.valueOf(an0VarD.getInteger(0)) : null;
            if (numValueOf != null && numValueOf.intValue() == 1) {
                this.f352807g = ((i36) an0VarD.getCustom(1)) != null;
            } else if (numValueOf != null && numValueOf.intValue() == 2) {
                this.f352808h = ((x36) an0VarD.getCustom(2)) != null;
            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                this.f352809i = ((p36) an0VarD.getCustom(3)) != null;
            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                this.f352810m = ((b36) an0VarD.getCustom(5)) != null;
            } else if (numValueOf != null && numValueOf.intValue() == 10) {
            } else if (numValueOf != null && numValueOf.intValue() == 11) {
            } else if (numValueOf != null && numValueOf.intValue() == 12) {
                this.f352813p = ((q36) an0VarD.getCustom(8)) != null;
            } else if (numValueOf != null && numValueOf.intValue() == 17) {
                this.f352814q = true;
            } else {
                com.tencent.mm.sdk.platformtools.m2.e(str, "invalid style type", null);
            }
            this.f352816s = ah0.v.z(an0VarD != null ? an0VarD.getLong(11) : 0L, 1L);
            if (an0VarD == null || (list3 = an0VarD.getList(12)) == null) {
                jp3Var = null;
            } else {
                Iterator it = list3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it.next();
                    jp3 jp3Var4 = (jp3) next3;
                    if (jp3Var4.getInteger(0) == 6 && ((l36) jp3Var4.getCustom(1)) != null) {
                        break;
                    }
                }
                jp3Var = (jp3) next3;
            }
            this.f352811n = jp3Var != null;
            if (an0VarD == null || (list2 = an0VarD.getList(12)) == null) {
                jp3Var2 = null;
            } else {
                Iterator it5 = list2.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it5.next();
                    jp3 jp3Var5 = (jp3) next2;
                    if (jp3Var5.getInteger(0) == 7 && ((j36) jp3Var5.getCustom(2)) != null) {
                        break;
                    }
                }
                jp3Var2 = (jp3) next2;
            }
            this.f352812o = jp3Var2 != null;
            if (an0VarD == null || (list = an0VarD.getList(12)) == null) {
                jp3Var3 = null;
            } else {
                Iterator it6 = list.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it6.next();
                    jp3 jp3Var6 = (jp3) next;
                    if (jp3Var6.getInteger(0) == 25 && ((s36) jp3Var6.getCustom(16)) != null) {
                        break;
                    }
                }
                jp3Var3 = (jp3) next;
            }
            this.f352815r = jp3Var3 != null;
            nl nlVar = nl.f420402a;
            if (((Number) ((o32.g) ((oh5.n) nl.f420517o2).getValue()).p()).intValue() == 1) {
                this.f352816s = true;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "isExptOn:" + this.f352806f + ", hitStyleOne:" + this.f352807g + ", hitStyleTwo:" + this.f352808h + ", hitStyleThree:" + this.f352809i + ", hitStyleFive:" + this.f352810m + ", hitStyleSix:" + this.f352811n + ", hitStyleSeven:" + this.f352812o + ", forbidenPk: " + this.f352816s, null);
    }

    @Override // u42.c
    public void D3() {
        kotlinx.coroutines.x0 x0Var;
        FinderItem feedObject;
        FinderObject finderObject;
        zd2 object_extend;
        bz3 bz3Var;
        FinderItem feedObject2;
        FinderItem feedObject3;
        u42.g gVar = this.f369882d;
        BaseFinderFeed baseFinderFeed = gVar.f369889h;
        kotlinx.coroutines.q2 q2VarD = null;
        FinderObject finderObject2 = (baseFinderFeed == null || (feedObject3 = baseFinderFeed.getFeedObject()) == null) ? null : feedObject3.getFinderObject();
        an0 an0VarD = finderObject2 != null ? FinderItem.Companion.d(finderObject2) : null;
        BaseFinderFeed baseFinderFeed2 = gVar.f369889h;
        jp1 liveInfo = (baseFinderFeed2 == null || (feedObject2 = baseFinderFeed2.getFeedObject()) == null) ? null : feedObject2.getLiveInfo();
        c75.s0 s0Var = gVar.f369890i;
        Context context = s0Var != null ? s0Var.f20431e : null;
        BaseFinderFeed baseFinderFeed3 = gVar.f369889h;
        boolean z16 = false;
        if (baseFinderFeed3 != null && (feedObject = baseFinderFeed3.getFeedObject()) != null && (finderObject = feedObject.getFinderObject()) != null && (object_extend = finderObject.getObject_extend()) != null && (bz3Var = (bz3) object_extend.getCustom(44)) != null && bz3Var.getBoolean(0)) {
            z16 = true;
        }
        String str = this.f352805e;
        if (context != null && finderObject2 != null && liveInfo != null && ((an0VarD != null || z16) && this.f352806f)) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "start live job", null);
            this.f352821x = null;
            kotlinx.coroutines.q2 q2Var = this.f352818u;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            c75.s0 s0Var2 = gVar.f369890i;
            if (s0Var2 != null && (x0Var = s0Var2.f20430d) != null) {
                q2VarD = kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.p1.f293216c, null, new z1(this, liveInfo, context, finderObject2, an0VarD, null), 2, null);
            }
            this.f352818u = q2VarD;
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "onFocusFeedCenter params invalid, isExptOn:" + this.f352806f + ", styleInfo:" + an0VarD + ", context:" + context + ", finderObject:" + finderObject2 + ", liveInfo:" + liveInfo, null);
    }

    @Override // u42.c
    public void I3() {
        if (this.f352806f) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f352805e, "onUnFocusFeedCenter offlineJob:" + this.f352820w, null);
            P3();
        }
    }

    public final com.tencent.mm.modelbase.i N3(Context context, FinderObject finderObject, al2 al2Var, boolean z16, byte[] bArr) {
        a02 a02VarU;
        Context context2;
        long j16;
        al2 al2Var2 = al2Var;
        boolean zE = md2.j4.f304079a.E();
        String str = this.f352805e;
        if (zE) {
            StringBuilder sb6 = new StringBuilder("traceLiveCookies ");
            sb6.append(bArr == null ? "null" : Base64.encodeToString(bArr, 2));
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        }
        bv4.m mVarC = bv4.n0.c(zb5.k0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        zb5.k0 k0Var = (zb5.k0) mVarC;
        rq0 rq0VarB = g32.i4.f235504a.b(3976, al2Var2);
        String strE = np2.c.e(context);
        jp1 liveInfo = finderObject.getLiveInfo();
        long j17 = liveInfo != null ? liveInfo.getLong(0) : -1L;
        long id6 = finderObject.getId();
        String objectNonceId = finderObject.getObjectNonceId();
        if (objectNonceId == null) {
            objectNonceId = "";
        }
        String str2 = objectNonceId;
        yc2.t3 t3Var = yc2.t3.f434550e;
        if (al2Var2 == null) {
            al2Var2 = new al2();
        }
        al2 al2Var3 = al2Var2;
        StringBuilder sb7 = new StringBuilder();
        jp1 liveInfo2 = finderObject.getLiveInfo();
        sb7.append(liveInfo2 != null ? liveInfo2.getLong(0) : -1L);
        sb7.append('_');
        sb7.append(System.currentTimeMillis());
        String string = sb7.toString();
        s1 s1Var = new s1();
        if (z16) {
            md2.k4 k4Var = md2.k4.f304092a;
            jp1 liveInfo3 = finderObject.getLiveInfo();
            if (liveInfo3 != null) {
                j16 = liveInfo3.getLong(0);
                context2 = context;
            } else {
                context2 = context;
                j16 = -1;
            }
            a02VarU = k4Var.U(context2, j16, str);
        } else {
            a02VarU = null;
        }
        com.tencent.mm.modelbase.i iVarY3 = zb5.k0.y3(k0Var, rq0VarB, strE, bArr, j17, id6, str2, 9, z16, 4, null, 2, al2Var3, string, s1Var, "", null, a02VarU, true, null, null, 0L, null, 2884096, null);
        ((i62.c) iVarY3).f267309z = false;
        return iVarY3;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object O3(boolean r43, wq4.jp1 r44, android.content.Context r45, com.tencent.mm.protocal.protobuf.FinderObject r46, wq4.al2 r47, wq4.an0 r48, int r49, kotlin.coroutines.Continuation r50) {
        /*
            Method dump skipped, instructions count: 553
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.b2.O3(boolean, wq4.jp1, android.content.Context, com.tencent.mm.protocal.protobuf.FinderObject, wq4.al2, wq4.an0, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void P3() {
        kotlinx.coroutines.q2 q2Var = this.f352818u;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f352818u = null;
        kotlinx.coroutines.q2 q2Var2 = this.f352819v;
        if (q2Var2 != null) {
            kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
        }
        this.f352819v = null;
        Runnable runnable = this.f352820w;
        if (runnable != null) {
            runnable.run();
        }
        this.f352820w = null;
        this.f352821x = null;
    }

    @Override // u42.h
    public void e2(Intent intent, zg0 enterLiveParams) {
        FinderItem feedObject;
        FinderItem feedObject2;
        jp1 liveInfo;
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(enterLiveParams, "enterLiveParams");
        super.e2(intent, enterLiveParams);
        if (this.f352806f) {
            u42.g gVar = this.f369882d;
            BaseFinderFeed baseFinderFeed = gVar.f369889h;
            long j16 = (baseFinderFeed == null || (feedObject2 = baseFinderFeed.getFeedObject()) == null || (liveInfo = feedObject2.getLiveInfo()) == null) ? 0L : liveInfo.getLong(0);
            BaseFinderFeed baseFinderFeed2 = gVar.f369889h;
            an0 styleInfo = (baseFinderFeed2 == null || (feedObject = baseFinderFeed2.getFeedObject()) == null) ? null : feedObject.getStyleInfo();
            a04 a04Var = (a04) enterLiveParams.getCustom(7);
            if (a04Var == null) {
                a04Var = new a04();
            }
            a04Var.set(17, Long.valueOf(j16));
            u74 u74Var = new u74();
            u74Var.set(0, styleInfo != null ? j42.b.a(styleInfo) : null);
            byte[] bArr = this.f352821x;
            u74Var.set(1, bArr != null ? ah0.b0.h(bArr) : null);
            a04Var.set(18, u74Var);
        }
    }
}
