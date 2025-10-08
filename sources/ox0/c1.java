package ox0;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.tencent.mm.R;
import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;
import wq4.k4;
import wq4.uw;
import wq4.vw;

/* loaded from: classes7.dex */
public final class c1 implements m {

    /* renamed from: a */
    public final Activity f322836a;

    /* renamed from: b */
    public xx0.s f322837b;

    /* renamed from: c */
    public OpenIMKefuStartConversationRequest f322838c;

    /* renamed from: d */
    public mx0.u f322839d;

    /* renamed from: e */
    public int f322840e;

    /* renamed from: f */
    public final oh5.g f322841f;

    /* renamed from: g */
    public final oh5.g f322842g;

    /* renamed from: h */
    public final oh5.g f322843h;

    /* renamed from: i */
    public final oh5.g f322844i;

    /* renamed from: j */
    public final oh5.g f322845j;

    /* renamed from: k */
    public boolean f322846k;

    /* renamed from: l */
    public boolean f322847l;

    /* renamed from: m */
    public final q0 f322848m;

    /* renamed from: n */
    public r3 f322849n;

    /* renamed from: o */
    public Intent f322850o;

    /* renamed from: p */
    public final oh5.g f322851p;

    /* renamed from: q */
    public final oh5.g f322852q;

    public c1(Activity context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f322836a = context;
        this.f322840e = -1;
        this.f322841f = oh5.h.a(new s0(this));
        this.f322842g = oh5.h.a(new n0(this));
        this.f322843h = oh5.h.a(new r0(this));
        this.f322844i = oh5.h.a(new w0(this));
        this.f322845j = oh5.h.a(new v0(this));
        this.f322848m = new q0(this);
        this.f322851p = oh5.h.a(new y0(this));
        this.f322852q = oh5.h.a(new o0(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(ox0.c1 r5, kotlin.coroutines.Continuation r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof ox0.m0
            if (r0 == 0) goto L16
            r0 = r6
            ox0.m0 r0 = (ox0.m0) r0
            int r1 = r0.f322917f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f322917f = r1
            goto L1b
        L16:
            ox0.m0 r0 = new ox0.m0
            r0.<init>(r5, r6)
        L1b:
            java.lang.Object r6 = r0.f322915d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f322917f
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L33
            if (r2 != r4) goto L2b
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L72
            goto L70
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest r6 = r5.f322838c     // Catch: java.lang.Exception -> L72
            if (r6 == 0) goto L45
            android.content.Intent r6 = r6.f68102x     // Catch: java.lang.Exception -> L72
            if (r6 == 0) goto L45
            java.lang.String r2 = "key_appbrand_check_bind_info"
            java.lang.String r6 = r6.getStringExtra(r2)     // Catch: java.lang.Exception -> L72
            goto L46
        L45:
            r6 = 0
        L46:
            if (r6 == 0) goto L51
            int r2 = r6.length()     // Catch: java.lang.Exception -> L72
            if (r2 != 0) goto L4f
            goto L51
        L4f:
            r2 = r3
            goto L52
        L51:
            r2 = r4
        L52:
            if (r2 == 0) goto L62
            oh5.l r1 = new oh5.l     // Catch: java.lang.Exception -> L72
            java.lang.Integer r5 = new java.lang.Integer     // Catch: java.lang.Exception -> L72
            r6 = 5
            r5.<init>(r6)     // Catch: java.lang.Exception -> L72
            java.lang.String r6 = "request invalid"
            r1.<init>(r5, r6)     // Catch: java.lang.Exception -> L72
            goto L89
        L62:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L72
            r2.<init>(r6)     // Catch: java.lang.Exception -> L72
            r0.f322917f = r4     // Catch: java.lang.Exception -> L72
            java.lang.Object r6 = r5.m(r2, r0)     // Catch: java.lang.Exception -> L72
            if (r6 != r1) goto L70
            goto L89
        L70:
            r1 = r6
            goto L89
        L72:
            r5 = move-exception
            java.lang.Object[] r6 = new java.lang.Object[r3]
            java.lang.String r0 = "MicroMsg.OpenIMKefuConfirmController"
            java.lang.String r1 = "checkAppBrandBindState exception"
            com.tencent.mm.sdk.platformtools.m2.n(r0, r5, r1, r6)
            oh5.l r1 = new oh5.l
            java.lang.Integer r5 = new java.lang.Integer
            r6 = 6
            r5.<init>(r6)
            java.lang.String r6 = "check failed"
            r1.<init>(r5, r6)
        L89:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ox0.c1.a(ox0.c1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void b() {
        m2.j("MicroMsg.OpenIMKefuConfirmController", "cancelConfirmPage confirmPageType: %s, confirmType: %s", Integer.valueOf(j()), Integer.valueOf(this.f322840e));
        this.f322846k = true;
        ResultReceiver resultReceiverK = k();
        l();
        if (resultReceiverK != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("result_key_err_code", 3);
            bundle.putString("result_key_err_msg", "user cancel");
            bundle.putInt("result_key_action", 6);
            resultReceiverK.send(3, bundle);
        }
        xx0.s sVar = this.f322837b;
        if (sVar == null) {
            g(3, "user cancel");
        } else if (sVar != null) {
            sVar.e();
        }
    }

    public void c(int i16) {
        String str;
        k4 k4Var;
        m2.j("MicroMsg.OpenIMKefuConfirmController", "confirm confirmType: %s", Integer.valueOf(i16));
        this.f322846k = false;
        xx0.s sVar = this.f322837b;
        if (sVar != null) {
            sVar.a();
        }
        if (!((i16 & 2) != 0)) {
            this.f322847l = false;
            if (this.f322846k) {
                return;
            }
            d();
            ((rd5.t0) rd5.t0.f344539d).B(new t0(this));
            return;
        }
        r3 r3Var = this.f322849n;
        if (!(r3Var != null && r3Var.isShowing())) {
            Activity activity = this.f322836a;
            this.f322849n = tw4.e1.P(activity, "", activity.getString(R.string.zq), false, true, new k0(this));
        }
        mx0.u uVar = this.f322839d;
        String str2 = uVar != null ? ((nx0.g0) uVar).field_username : null;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        mx0.j0 j0Var = new mx0.j0(str2);
        Bundle bundle = new Bundle();
        try {
            OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest = this.f322838c;
            if ((openIMKefuStartConversationRequest != null ? openIMKefuStartConversationRequest.f68090i : null) != null) {
                if (openIMKefuStartConversationRequest != null && openIMKefuStartConversationRequest.f68100v) {
                    mx0.u uVar2 = this.f322839d;
                    String str4 = uVar2 != null ? ((nx0.g0) uVar2).field_ticket : null;
                    if (!(str4 == null || str4.length() == 0)) {
                        Object[] objArr = new Object[2];
                        OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest2 = this.f322838c;
                        objArr[0] = (openIMKefuStartConversationRequest2 == null || (k4Var = openIMKefuStartConversationRequest2.f68090i) == null) ? null : k4Var.f402869f;
                        mx0.u uVar3 = this.f322839d;
                        objArr[1] = uVar3 != null ? ((nx0.g0) uVar3).field_ticket : null;
                        m2.j("MicroMsg.OpenIMKefuConfirmController", "addKefuConversation updateTicket old: %s, new: %s", objArr);
                        OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest3 = this.f322838c;
                        k4 k4Var2 = openIMKefuStartConversationRequest3 != null ? openIMKefuStartConversationRequest3.f68090i : null;
                        if (k4Var2 != null) {
                            mx0.u uVar4 = this.f322839d;
                            if (uVar4 != null && (str = ((nx0.g0) uVar4).field_ticket) != null) {
                                str3 = str;
                            }
                            k4Var2.f402869f = str3;
                        }
                    }
                    OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest4 = this.f322838c;
                    kotlin.jvm.internal.o.d(openIMKefuStartConversationRequest4);
                    k4 k4Var3 = openIMKefuStartConversationRequest4.f68090i;
                    kotlin.jvm.internal.o.d(k4Var3);
                    bundle.putByteArray("key_add_contact_context", k4Var3.toByteArray());
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.OpenIMKefuConfirmController", e16, "addKefuConversation exception", new Object[0]);
        }
        j0Var.f307458c = bundle;
        j0Var.f307459d = new l0(this);
        Intent intent = this.f322850o;
        j0Var.f307460e = intent != null ? intent.getByteArrayExtra("key_spam_context") : null;
        this.f322847l = true;
        OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest5 = this.f322838c;
        j0Var.f307461f = openIMKefuStartConversationRequest5 != null ? openIMKefuStartConversationRequest5.f68103y : null;
        ((t1) ((mx0.y) bv4.n0.c(mx0.y.class))).getClass();
        nx0.g1 g1Var = nx0.g1.f315038d;
        j0Var.f307457b = 1;
        nx0.g1.f315038d.e(j0Var);
    }

    public final void d() {
        r3 r3Var;
        r3 r3Var2 = this.f322849n;
        boolean z16 = false;
        if (r3Var2 != null && r3Var2.isShowing()) {
            z16 = true;
        }
        if (!z16 || (r3Var = this.f322849n) == null) {
            return;
        }
        r3Var.dismiss();
    }

    public final void e(OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest) {
        int i16 = openIMKefuStartConversationRequest.f68087f;
        k4 k4Var = openIMKefuStartConversationRequest.f68090i;
        String str = k4Var != null ? k4Var.f402871h : null;
        if (str == null) {
            str = "";
        }
        String str2 = k4Var != null ? k4Var.f402867d : null;
        mx0.h0 h0Var = new mx0.h0(i16, str, str2 != null ? str2 : "");
        h0Var.f307445e = true;
        Intent intent = this.f322850o;
        h0Var.f307446f = intent != null ? intent.getByteArrayExtra("key_spam_context") : null;
        h0Var.f307447g = openIMKefuStartConversationRequest.f68103y;
        mx0.y yVar = (mx0.y) bv4.n0.c(mx0.y.class);
        p0 p0Var = new p0(this);
        ((t1) yVar).getClass();
        nx0.g1.b(h0Var, new r1(h0Var, p0Var));
    }

    public void f(int i16, int i17, Intent intent) {
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Boolean.valueOf(intent == null);
        m2.j("MicroMsg.OpenIMKefuConfirmController", "finishUI resultCode: %d, data == null: %b", objArr);
        if (i17 != 0 && i17 != 3 && i17 != 7) {
            n();
        }
        Activity activity = this.f322836a;
        activity.setResult(i16, intent);
        activity.finish();
        d();
        xx0.s sVar = this.f322837b;
        if (sVar != null) {
            sVar.release();
        }
        this.f322837b = null;
    }

    public final void g(int i16, String str) {
        m2.e("MicroMsg.OpenIMKefuConfirmController", "finishUI errCode: %s, errMsg: %s", Integer.valueOf(i16), str);
        Intent intent = new Intent();
        intent.putExtra("key_result_err_code", i16);
        intent.putExtra("key_result_err_msg", str);
        f(-1, i16, intent);
    }

    public boolean h() {
        boolean z16 = mx0.g0.a(this.f322840e) && this.f322847l;
        m2.j("MicroMsg.OpenIMKefuConfirmController", "finishWhenCancel: %s", Boolean.valueOf(z16));
        return !z16;
    }

    public boolean i() {
        OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest = this.f322838c;
        if (!(openIMKefuStartConversationRequest != null && openIMKefuStartConversationRequest.f68087f == 1)) {
            if (!(openIMKefuStartConversationRequest != null && openIMKefuStartConversationRequest.f68087f == 2)) {
                return true;
            }
        }
        return false;
    }

    public final int j() {
        return ((Number) ((oh5.n) this.f322842g).getValue()).intValue();
    }

    public final ResultReceiver k() {
        return (ResultReceiver) ((oh5.n) this.f322845j).getValue();
    }

    public final long l() {
        return ((Number) ((oh5.n) this.f322844i).getValue()).longValue();
    }

    public final Object m(JSONObject jSONObject, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        m2.j("MicroMsg.OpenIMKefuConfirmController", "checkAppBrandBindState data: " + jSONObject, null);
        JSONObject jSONObject2 = new JSONObject(jSONObject.optString("extInfo"));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 6803;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxabusiness/checkappcustomerservicebind";
        uw uwVar = new uw();
        uwVar.f412026f = jSONObject2.optString("url");
        uwVar.f412024d = jSONObject.optString("appId");
        uwVar.f412025e = jSONObject.optString("corpId");
        lVar.f66574a = uwVar;
        lVar.f66575b = new vw();
        com.tencent.mm.ipcinvoker.wx_extension.h0.a(lVar.a(), new u0(nVar));
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public final void n() {
        if (((Boolean) ((oh5.n) this.f322851p).getValue()).booleanValue()) {
            ((rd5.t0) rd5.t0.f344539d).B(new z0(this));
        }
    }
}
