package com.tencent.wechat.iam.biz;

import android.content.SharedPreferences;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.mm.biz.b3;
import com.tencent.wechat.mm.biz.y2;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import rj1.z0;

/* loaded from: classes9.dex */
class ZIDL_idvlmtlKK {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f202991a = new ConcurrentHashMap();

    static {
        new AtomicLong(0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ZIDL_AX(java.lang.Object r9, byte[] r10) {
        /*
            r8 = this;
            com.tencent.wechat.iam.biz.i r9 = (com.tencent.wechat.iam.biz.i) r9
            com.tencent.wechat.mm.biz.y3 r0 = com.tencent.wechat.mm.biz.y3.f203661p
            java.util.Optional r10 = com.tencent.wechat.zidl2.ZidlUtil.mmpbMessageJniToJavaOptional(r0, r10)
            uj1.e r9 = (uj1.e) r9
            uj1.r r0 = r9.f373399a
            r1 = 0
            r2 = 0
            if (r10 == 0) goto Lbe
            boolean r3 = r10.isPresent()
            r4 = 1
            if (r3 == 0) goto L25
            java.lang.Object r3 = r10.get()
            com.tencent.wechat.mm.biz.y3 r3 = (com.tencent.wechat.mm.biz.y3) r3
            com.tencent.wechat.iam.biz.g r3 = r3.f203662d
            int r3 = r3.f203013d
            if (r3 != 0) goto L25
            r3 = r4
            goto L26
        L25:
            r3 = r1
        L26:
            if (r3 == 0) goto L29
            goto L2a
        L29:
            r10 = r2
        L2a:
            if (r10 == 0) goto Lbe
            xj1.a r3 = new xj1.a
            r3.<init>()
            xj1.a r5 = r9.f373400b
            com.tencent.pigeon.biz.BizInteractiveUserInfo r6 = r9.f373401c
            if (r5 == 0) goto L3b
            java.lang.String r7 = r5.field_openid
            if (r7 != 0) goto L46
        L3b:
            java.lang.String r7 = r6.getIdentityName()
            kotlin.jvm.internal.o.d(r7)
            java.lang.String r7 = zj1.l.a(r7)
        L46:
            r3.field_openid = r7
            java.lang.String r7 = r6.getNickname()
            if (r7 != 0) goto L54
            if (r5 == 0) goto L53
            java.lang.String r7 = r5.field_nickname
            goto L54
        L53:
            r7 = r2
        L54:
            r3.field_nickname = r7
            java.lang.String r7 = r6.getHeadImgUrl()
            if (r7 != 0) goto L62
            if (r5 == 0) goto L61
            java.lang.String r7 = r5.field_headImgUrl
            goto L62
        L61:
            r7 = r2
        L62:
            r3.field_headImgUrl = r7
            kotlin.jvm.internal.h0 r5 = r9.f373402d
            java.lang.Object r5 = r5.f292782d
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            r3.field_identityType = r5
            java.lang.String r5 = r6.getIdentityName()
            r3.field_identityName = r5
            kotlin.jvm.internal.f0 r9 = r9.f373403e
            int r9 = r9.f292775d
            r3.field_headType = r9
            java.lang.Object r9 = r10.get()
            com.tencent.wechat.mm.biz.y3 r9 = (com.tencent.wechat.mm.biz.y3) r9
            java.lang.String r10 = r9.f203664f
            r3.field_province = r10
            java.lang.String r10 = r9.f203665g
            r3.field_city = r10
            int r10 = r9.f203666h
            r3.field_sex = r10
            java.lang.String r10 = r9.f203667i
            r3.field_signature = r10
            java.lang.String r10 = r9.f203663e
            r3.field_country = r10
            boolean r10 = r9.f203669n
            r3.field_inBlacklist = r10
            java.lang.String r10 = r9.f203668m
            r3.field_renderMpAppUrl = r10
            com.tencent.wechat.mm.biz.z3 r9 = r9.f203670o
            byte[] r9 = r9.toByteArray()
            r3.field_InteractiveInfo = r9
            long r9 = com.tencent.mm.sdk.platformtools.x8.i1()
            r3.field_createTime = r9
            xj1.c r9 = rj1.z0.da()
            r9.G0(r3)
            r0.a(r4, r3)
            uj1.k r9 = uj1.k.f373408a
            r9.d(r3)
            oh5.f0 r9 = oh5.f0.f319900a
            goto Lbf
        Lbe:
            r9 = r2
        Lbf:
            if (r9 != 0) goto Lc5
            r9 = 2
            uj1.r.b(r0, r1, r2, r9, r2)
        Lc5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.wechat.iam.biz.ZIDL_idvlmtlKK.ZIDL_AX(java.lang.Object, byte[]):void");
    }

    private void ZIDL_BX(Object obj, boolean z16) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_CX(Object obj, byte[] bArr) {
        SharedPreferences.Editor editorPutBoolean;
        Optional optionalMmpbMessageJniToJavaOptional = ZidlUtil.mmpbMessageJniToJavaOptional(b3.f203077g, bArr);
        sv.c cVar = (sv.c) ((j) obj);
        cVar.getClass();
        b3 b3Var = (b3) optionalMmpbMessageJniToJavaOptional.orElse(null);
        if (b3Var != null) {
            m2.j("MicroMsg.BizPublishApiFeatureService", "checkMeTabStrategyRemoteSwitch, open=" + b3Var.f203079e, null);
            boolean z16 = b3Var.f203079e == 1;
            sv.h hVar = cVar.f359266a;
            hVar.f359281e = z16;
            editorPutBoolean = hVar.f359280d.putBoolean("meStrategySwitch", z16);
        } else {
            editorPutBoolean = null;
        }
        if (editorPutBoolean == null) {
            m2.s("MicroMsg.BizPublishApiFeatureService", "checkMeTabStrategyRemoteSwitch, resp is empty", null);
        }
    }

    private void ZIDL_DI(String str, String str2, int i16) {
        ConcurrentHashMap concurrentHashMap = this.f202991a;
        concurrentHashMap.size();
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            ((zj1.j) ((l) entry.getValue())).getClass();
            m2.j("BizFans.BizFansUtil", "subscribeNotificationDigestUpdated biz: " + str + ", digest: " + str2 + ", timestamp: " + i16, null);
            u uVar = u.f203017b;
            String strC = uVar.c();
            kotlin.jvm.internal.o.f(strC, "getPersonalCenterBizSync(...)");
            if (kotlin.jvm.internal.o.b(strC, str)) {
                y.f203019b.a(y2.IAM_BIZ_PERSONAL_CENTER_RED_DOT_SCENE_NOTIFY, new zj1.i(z0.fa(), str2, i16));
            } else {
                StringBuilder sb6 = new StringBuilder("subscribeNotificationDigestUpdated, biz not match, biz: ");
                sb6.append(str);
                sb6.append(", curBiz: ");
                String strC2 = uVar.c();
                kotlin.jvm.internal.o.f(strC2, "getPersonalCenterBizSync(...)");
                sb6.append(strC2);
                m2.j("BizFans.BizFansUtil", sb6.toString(), null);
            }
        }
    }

    private void ZIDL_EX(Object obj, String str, int i16) {
        zj1.b bVar = (zj1.b) ((k) obj);
        bVar.getClass();
        y.f203019b.a(y2.IAM_BIZ_PERSONAL_CENTER_RED_DOT_SCENE_NOTIFY, new zj1.a(bVar.f445207a, bVar.f445208b, str, i16));
    }

    private void ZIDL_FX(Object obj, boolean z16) {
        ((zj1.c) ((h) obj)).getClass();
        m2.j("BizFans.BizFansUtil", "clearSvrNotificationRedDot " + z16, null);
    }

    private void ZIDL_GX(Object obj, boolean z16) {
        ((zj1.h) ((m) obj)).getClass();
        m2.j("BizFans.BizFansUtil", "reportBizFansOp " + z16, null);
    }

    private void ZIDL_HX(Object obj, boolean z16) {
        ((n) obj).complete(z16);
    }

    public native void ZIDL_AV(long j16, Object obj, int i16, String str);

    public native void ZIDL_BV(long j16, Object obj);

    public native void ZIDL_CV(long j16, Object obj);

    public native void ZIDL_EV(long j16, Object obj, String str);

    public native void ZIDL_FV(long j16, Object obj, String str, int i16);

    public native void ZIDL_GV(long j16, Object obj, String str, int i16, int i17, String str2);

    public native void ZIDL_HV(long j16, Object obj);

    public native void ZIDL_idvlmtlKC(Object obj, String str, String str2);
}
