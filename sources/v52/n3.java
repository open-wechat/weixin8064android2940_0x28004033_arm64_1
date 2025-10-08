package v52;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.x8;
import pp2.qa;
import tw4.u7;
import wq4.a04;
import wq4.bj1;
import wq4.ix3;
import wq4.jp1;
import wq4.wz0;
import wq4.zg0;

/* loaded from: classes2.dex */
public final class n3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f378579a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f378580b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f378581c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f378582d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f378583e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f378584f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f378585g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f378586h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f378587i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f378588j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ b5 f378589k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ b5 f378590l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f378591m;

    public n3(long j16, String str, String str2, Intent intent, kotlin.jvm.internal.h0 h0Var, String str3, kotlin.jvm.internal.c0 c0Var, boolean z16, kotlin.jvm.internal.g0 g0Var, String str4, b5 b5Var, b5 b5Var2, kotlin.jvm.internal.h0 h0Var2) {
        this.f378579a = j16;
        this.f378580b = str;
        this.f378581c = str2;
        this.f378582d = intent;
        this.f378583e = h0Var;
        this.f378584f = str3;
        this.f378585g = c0Var;
        this.f378586h = z16;
        this.f378587i = g0Var;
        this.f378588j = str4;
        this.f378589k = b5Var;
        this.f378590l = b5Var2;
        this.f378591m = h0Var2;
    }

    @Override // a65.a
    public Object call(Object obj) {
        long j16;
        int i16;
        com.tencent.mm.protobuf.g byteString;
        boolean z16;
        b5 b5Var;
        bj1 bj1Var;
        long j17;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        FinderObject finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
        if (fVar.f66520a == 0 && fVar.f66521b == 0 && finderObject != null) {
            p3 p3Var = p3.f378610a;
            StringBuilder sb6 = new StringBuilder("jumpLiveUI liveId: ");
            jp1 liveInfo = finderObject.getLiveInfo();
            long j18 = this.f378579a;
            sb6.append(liveInfo != null ? liveInfo.getLong(0) : j18);
            sb6.append(", username:");
            String username = finderObject.getUsername();
            String str = this.f378580b;
            if (username == null) {
                username = str == null ? "" : str;
            }
            sb6.append(username);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderUtilApi", sb6.toString(), null);
            String str2 = this.f378581c;
            boolean z17 = str2 == null || str2.length() == 0;
            Intent intent = this.f378582d;
            if (z17) {
                j16 = j18;
            } else {
                s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
                jp1 liveInfo2 = finderObject.getLiveInfo();
                if (liveInfo2 != null) {
                    j17 = liveInfo2.getLong(0);
                    j16 = j18;
                } else {
                    j16 = j18;
                    j17 = 0;
                }
                ((com.tencent.mm.feature.finder.live.v4) x0Var).Xe(intent, str2, j17);
            }
            nz.q qVar = (nz.q) bv4.n0.c(nz.q.class);
            kotlin.jvm.internal.h0 h0Var = this.f378583e;
            String str3 = (String) h0Var.f292782d;
            ((mz.m) qVar).getClass();
            ex1.a.f(str3);
            Object obj2 = h0Var.f292782d;
            yc2.m1 m1Var = yc2.m1.f434097d;
            if (!kotlin.jvm.internal.o.b(obj2, "temp_37")) {
                ((yc2.h0) ((qa) bv4.n0.c(qa.class))).getClass();
                yc2.h4 h4Var = yc2.h0.f433913i;
                String str4 = (String) h0Var.f292782d;
                h4Var.getClass();
                kotlin.jvm.internal.o.g(str4, "<set-?>");
                h4Var.f433939a = str4;
            }
            Intent intent2 = intent == null ? new Intent() : intent;
            String str5 = this.f378584f;
            intent2.putExtra("key_extra_info", str5);
            jp1 liveInfo3 = finderObject.getLiveInfo();
            intent2.putExtra("KEY_ENTER_LIVE_PARAM_VR_LIVE_TYPE", liveInfo3 != null ? Integer.valueOf(liveInfo3.getInteger(42)) : null);
            if (this.f378585g.f292771d) {
                intent2.putExtra("KEY_PARAMS_DO_ACTION", 8);
            } else if (this.f378586h) {
                intent2.putExtra("KEY_PARAMS_DO_ACTION", 6);
            }
            long j19 = this.f378587i.f292780d;
            if (j19 > 0) {
                intent2.putExtra("KEY_PRODUCT_ID", j19);
            }
            jp1 liveInfo4 = finderObject.getLiveInfo();
            if (liveInfo4 != null && (bj1Var = (bj1) liveInfo4.getCustom(45)) != null) {
                intent2.putExtra("KEY_ENTER_LIVE_PARAM_LIVE_EVENT_INFO", bj1Var.toByteArray());
            }
            int i17 = intent != null && intent.hasExtra("KEY_MINI_APP_AD_FLOW_INFO") ? -1 : 1;
            String str6 = str5.length() > 0 ? str5 : null;
            if (str6 != null) {
                String username2 = finderObject.getUsername();
                if (username2 != null) {
                    str = username2;
                } else if (str == null) {
                    str = "";
                }
                ux1.o.f376758a.f(str6, str);
            }
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            boolean zD0 = x8.D0(np2.c.e(context), finderObject.getUsername());
            String str7 = this.f378588j;
            if (zD0) {
                if (intent != null && intent.hasExtra("KEY_MINI_APP_AD_FLOW_INFO")) {
                    Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    u7.makeText(context2, context2.getResources().getString(R.string.d2a), 0).show();
                    intent.removeExtra("KEY_MINI_APP_AD_FLOW_INFO");
                } else {
                    s00.x0 x0Var2 = (s00.x0) bv4.n0.c(s00.x0.class);
                    Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    long id6 = finderObject.getId();
                    jp1 liveInfo5 = finderObject.getLiveInfo();
                    if (liveInfo5 != null) {
                        j16 = liveInfo5.getLong(0);
                    }
                    Long lValueOf = Long.valueOf(j16);
                    String objectNonceId = finderObject.getObjectNonceId();
                    ((com.tencent.mm.feature.finder.live.v4) x0Var2).Ta(intent2, context3, id6, lValueOf, objectNonceId == null ? "" : objectNonceId, "", this.f378588j, finderObject.getSessionBuffer(), "");
                }
            } else {
                zg0 zg0Var = new zg0();
                zg0Var.set(0, str7);
                zg0Var.set(1, "");
                zg0Var.set(2, Boolean.FALSE);
                zg0Var.set(3, -1);
                zg0Var.set(4, -1);
                zg0Var.set(5, Integer.valueOf(i17));
                a04 a04Var = new a04();
                byte[] bytes = ((String) this.f378591m.f292782d).getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                a04Var.set(1, new com.tencent.mm.protobuf.g(bytes, 0, bytes.length));
                zg0Var.set(7, a04Var);
                ix3 ix3Var = new ix3();
                a04 a04Var2 = (a04) zg0Var.getCustom(7);
                if (a04Var2 != null) {
                    byteString = a04Var2.getByteString(1);
                    i16 = 0;
                } else {
                    i16 = 0;
                    byteString = null;
                }
                ix3Var.set(i16, byteString);
                zg0Var.set(8, ix3Var);
                zb5.e0 e0Var = (zb5.e0) bv4.n0.c(zb5.e0.class);
                Context context4 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                kotlin.jvm.internal.o.f(context4, "getContext(...)");
                ((f1) e0Var).ma(context4, intent2, ph5.b0.c(finderObject), 0, zg0Var, null);
            }
            if (x8.K0(str5)) {
                z16 = false;
            } else {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                Object[] objArr = new Object[4];
                if (str7 == null) {
                    str7 = "";
                }
                z16 = false;
                objArr[0] = str7;
                objArr[1] = str5;
                objArr[2] = Long.valueOf(finderObject.getId());
                objArr[3] = "";
                g0Var.c(21140, objArr);
            }
            if (!((intent == null || !intent.hasExtra("KEY_MINI_APP_AD_FLOW_INFO")) ? z16 : true) && (b5Var = this.f378589k) != null) {
                b5Var.a(null);
            }
        } else {
            b5 b5Var2 = this.f378590l;
            if (b5Var2 != null) {
                b5Var2.a(Integer.valueOf(fVar.f66521b));
            }
        }
        return oh5.f0.f319900a;
    }
}
