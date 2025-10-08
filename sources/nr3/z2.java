package nr3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class z2 {

    /* renamed from: a */
    public static final z2 f313937a = new z2();

    /* renamed from: b */
    public static final kotlinx.coroutines.flow.h2 f313938b;

    /* renamed from: c */
    public static final kotlinx.coroutines.flow.h2 f313939c;

    /* renamed from: d */
    public static final kotlinx.coroutines.flow.h2 f313940d;

    /* renamed from: e */
    public static final kotlinx.coroutines.flow.h2 f313941e;

    /* renamed from: f */
    public static final kotlinx.coroutines.flow.h2 f313942f;

    /* renamed from: g */
    public static final kotlinx.coroutines.flow.h2 f313943g;

    /* renamed from: h */
    public static final kotlinx.coroutines.flow.h2 f313944h;

    /* renamed from: i */
    public static final kotlinx.coroutines.flow.h2 f313945i;

    /* renamed from: j */
    public static final kotlinx.coroutines.flow.h2 f313946j;

    /* renamed from: k */
    public static final kotlinx.coroutines.flow.h2 f313947k;

    /* renamed from: l */
    public static final kotlinx.coroutines.flow.h2 f313948l;

    /* renamed from: m */
    public static final kotlinx.coroutines.flow.h2 f313949m;

    static {
        zk5.u uVar = zk5.u.DROP_OLDEST;
        f313938b = kotlinx.coroutines.flow.q2.b(0, 1, uVar, 1, null);
        f313939c = kotlinx.coroutines.flow.q2.b(0, 1, uVar, 1, null);
        f313940d = kotlinx.coroutines.flow.q2.b(0, 1, uVar, 1, null);
        f313941e = kotlinx.coroutines.flow.q2.b(0, 1, uVar, 1, null);
        f313942f = kotlinx.coroutines.flow.q2.b(0, 1, uVar, 1, null);
        f313943g = kotlinx.coroutines.flow.q2.b(0, 1, uVar, 1, null);
        f313944h = kotlinx.coroutines.flow.q2.b(0, 1, uVar, 1, null);
        f313945i = kotlinx.coroutines.flow.q2.b(0, 1, uVar, 1, null);
        f313946j = kotlinx.coroutines.flow.q2.b(0, 1, uVar, 1, null);
        f313947k = kotlinx.coroutines.flow.q2.b(0, 1, uVar, 1, null);
        f313948l = kotlinx.coroutines.flow.q2.b(0, 1, uVar, 1, null);
        f313949m = kotlinx.coroutines.flow.q2.b(0, 1, uVar, 1, null);
    }

    public final kotlinx.coroutines.flow.j a(String str) {
        SnsMethodCalculate.markStartTimeMs("getAdLikeFlow", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        q0 q0Var = new q0(f313939c, str);
        SnsMethodCalculate.markEndTimeMs("getAdLikeFlow", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        return q0Var;
    }

    public final kotlinx.coroutines.flow.j b(String str) {
        SnsMethodCalculate.markStartTimeMs("getAdUnlikeFlow", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        l1 l1Var = new l1(f313940d, str);
        SnsMethodCalculate.markEndTimeMs("getAdUnlikeFlow", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        return l1Var;
    }

    public final kotlinx.coroutines.flow.j c(String str) {
        SnsMethodCalculate.markStartTimeMs("getInteractFlow", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        SnsMethodCalculate.markStartTimeMs("getAdLikeResponseFlow", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        t0 t0Var = new t0(f313948l, str);
        SnsMethodCalculate.markEndTimeMs("getAdLikeResponseFlow", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        SnsMethodCalculate.markStartTimeMs("getAdCommentFlow", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        k0 k0Var = new k0(f313938b, str);
        SnsMethodCalculate.markEndTimeMs("getAdCommentFlow", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        SnsMethodCalculate.markStartTimeMs("getAdLikeAnimEndFlow", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        n0 n0Var = new n0(f313941e, str);
        SnsMethodCalculate.markEndTimeMs("getAdLikeAnimEndFlow", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        SnsMethodCalculate.markStartTimeMs("getAdUnLikeStateSingleTapFlow", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        i1 i1Var = new i1(f313942f, str);
        SnsMethodCalculate.markEndTimeMs("getAdUnLikeStateSingleTapFlow", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        SnsMethodCalculate.markStartTimeMs("getAdLikedStateSingleTapFlow", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        z0 z0Var = new z0(f313943g, str);
        SnsMethodCalculate.markEndTimeMs("getAdLikedStateSingleTapFlow", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        SnsMethodCalculate.markStartTimeMs("getAdUnLikeStateDoubleTapFlow", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        f1 f1Var = new f1(f313944h, str);
        SnsMethodCalculate.markEndTimeMs("getAdUnLikeStateDoubleTapFlow", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        SnsMethodCalculate.markStartTimeMs("getAdLikedStateDoubleTapFlow", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        w0 w0Var = new w0(f313945i, str);
        SnsMethodCalculate.markEndTimeMs("getAdLikedStateDoubleTapFlow", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        SnsMethodCalculate.markStartTimeMs("getAdNotifyPlayFlow", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        c1 c1Var = new c1(f313946j, str);
        SnsMethodCalculate.markEndTimeMs("getAdNotifyPlayFlow", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        kotlinx.coroutines.flow.j[] jVarArr = {new t1(t0Var), new w1(a(str)), new z1(b(str)), new c2(k0Var), new f2(n0Var), new i2(i1Var), new l2(z0Var), new o2(f1Var), new r2(w0Var), new s1(c1Var)};
        int i16 = kotlinx.coroutines.flow.j1.f292947a;
        al5.v vVar = new al5.v(ph5.z.A(jVarArr), th5.m.f364638d, -2, zk5.u.SUSPEND);
        SnsMethodCalculate.markEndTimeMs("getInteractFlow", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        return vVar;
    }

    public final void d(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("onAdComment", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        com.tencent.mm.sdk.platformtools.m2.j("AdInteractHelper", "onAdComment() called with: snsInfo = " + snsInfo, null);
        ((kotlinx.coroutines.flow.p2) f313938b).e(snsInfo);
        SnsMethodCalculate.markEndTimeMs("onAdComment", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
    }

    public final void e(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("onAdLike", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        StringBuilder sb6 = new StringBuilder("onAdLike() called with: snsInfo = ");
        sb6.append(snsInfo);
        sb6.append(", model snsId is ");
        sb6.append(snsInfo != null ? snsInfo.getSnsId() : null);
        sb6.append(", snsIdStr is ");
        sb6.append(pw3.x0.t0(snsInfo != null ? snsInfo.field_snsId : 0L));
        com.tencent.mm.sdk.platformtools.m2.j("AdInteractHelper", sb6.toString(), null);
        ((kotlinx.coroutines.flow.p2) f313939c).e(snsInfo);
        SnsMethodCalculate.markEndTimeMs("onAdLike", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
    }

    public final void f(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("onAdLikeAnimEnd", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        com.tencent.mm.sdk.platformtools.m2.j("AdInteractHelper", "onAdLikeAnimEnd() called with: snsInfo = " + snsInfo, null);
        ((kotlinx.coroutines.flow.p2) f313941e).e(snsInfo);
        SnsMethodCalculate.markEndTimeMs("onAdLikeAnimEnd", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
    }

    public final void g(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("onAdLikedStateSingleTap", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        StringBuilder sb6 = new StringBuilder("onAdLikedStateSingleTap() called with: snsInfo = ");
        sb6.append(snsInfo);
        sb6.append(", model snsId is ");
        sb6.append(snsInfo != null ? snsInfo.getSnsId() : null);
        sb6.append(", snsIdStr is ");
        sb6.append(pw3.x0.t0(snsInfo != null ? snsInfo.field_snsId : 0L));
        com.tencent.mm.sdk.platformtools.m2.j("AdInteractHelper", sb6.toString(), null);
        ((kotlinx.coroutines.flow.p2) f313943g).e(snsInfo);
        SnsMethodCalculate.markEndTimeMs("onAdLikedStateSingleTap", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
    }

    public final void h(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("onAdNotifyPlay", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        StringBuilder sb6 = new StringBuilder("onAdNotifyPlay() called with: snsInfo = ");
        sb6.append(snsInfo);
        sb6.append(", model snsId is ");
        sb6.append(snsInfo != null ? snsInfo.getSnsId() : null);
        sb6.append(", snsIdStr is ");
        sb6.append(pw3.x0.t0(snsInfo != null ? snsInfo.field_snsId : 0L));
        com.tencent.mm.sdk.platformtools.m2.j("AdInteractHelper", sb6.toString(), null);
        ((kotlinx.coroutines.flow.p2) f313946j).e(snsInfo);
        SnsMethodCalculate.markEndTimeMs("onAdNotifyPlay", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
    }

    public final void i(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("onAdUnLikeStateDoubleTap", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        StringBuilder sb6 = new StringBuilder("onAdUnLikeStateDoubleTap() called with: snsInfo = ");
        sb6.append(snsInfo);
        sb6.append(", model snsId is ");
        sb6.append(snsInfo != null ? snsInfo.getSnsId() : null);
        sb6.append(", snsIdStr is ");
        sb6.append(pw3.x0.t0(snsInfo != null ? snsInfo.field_snsId : 0L));
        com.tencent.mm.sdk.platformtools.m2.j("AdInteractHelper", sb6.toString(), null);
        ((kotlinx.coroutines.flow.p2) f313944h).e(snsInfo);
        SnsMethodCalculate.markEndTimeMs("onAdUnLikeStateDoubleTap", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
    }

    public final void j(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("onAdUnLikeStateSingleTap", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        StringBuilder sb6 = new StringBuilder("onAdUnLikeStateSingleTap() called with: snsInfo = ");
        sb6.append(snsInfo);
        sb6.append(", model snsId is ");
        sb6.append(snsInfo != null ? snsInfo.getSnsId() : null);
        sb6.append(", snsIdStr is ");
        sb6.append(pw3.x0.t0(snsInfo != null ? snsInfo.field_snsId : 0L));
        com.tencent.mm.sdk.platformtools.m2.j("AdInteractHelper", sb6.toString(), null);
        ((kotlinx.coroutines.flow.p2) f313942f).e(snsInfo);
        SnsMethodCalculate.markEndTimeMs("onAdUnLikeStateSingleTap", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
    }

    public final void k(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("onAdUnlike", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        StringBuilder sb6 = new StringBuilder("onAdUnlike() called with: snsInfo = ");
        sb6.append(snsInfo);
        sb6.append(", model snsId is ");
        sb6.append(snsInfo != null ? snsInfo.getSnsId() : null);
        sb6.append(", snsIdStr is ");
        sb6.append(pw3.x0.t0(snsInfo != null ? snsInfo.field_snsId : 0L));
        com.tencent.mm.sdk.platformtools.m2.j("AdInteractHelper", sb6.toString(), null);
        ((kotlinx.coroutines.flow.p2) f313940d).e(snsInfo);
        SnsMethodCalculate.markEndTimeMs("onAdUnlike", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
    }
}
