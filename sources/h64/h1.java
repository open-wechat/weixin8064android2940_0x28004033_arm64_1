package h64;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.tencent.mm.feature.textstatus.StatusThirdShareFeatureService;
import e64.r0;
import e64.w;
import java.lang.ref.WeakReference;
import s44.g1;

/* loaded from: classes9.dex */
public final class h1 implements s44.t0, com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final s44.i1 f259434d;

    /* renamed from: e, reason: collision with root package name */
    public final s44.g1 f259435e;

    /* renamed from: f, reason: collision with root package name */
    public final WeakReference f259436f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f259437g;

    /* renamed from: h, reason: collision with root package name */
    public WeakReference f259438h;

    /* renamed from: i, reason: collision with root package name */
    public r54.n1 f259439i;

    /* renamed from: m, reason: collision with root package name */
    public ProgressDialog f259440m;

    public h1(Context context, s44.i1 param, s44.g1 g1Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(param, "param");
        this.f259434d = param;
        this.f259435e = g1Var;
        this.f259436f = new WeakReference(context);
    }

    public final void a(e64.b0 b0Var) {
        s44.d1 d1Var = new s44.d1();
        if (b0Var != null) {
            d1Var.f218980d = b0Var;
        }
        s44.i1 i1Var = this.f259434d;
        d1Var.f218985i = i1Var.f219009h;
        d1Var.f218996w = i1Var.f219010i;
        d1Var.f218998y = i1Var.f219013o;
        ResultReceiver resultReceiver = new ResultReceiver() { // from class: com.tencent.mm.plugin.textstatus.third.TextStatusActionTask$jumpSetStatus$setStatusCallback$1
            {
                super(null);
            }

            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i16, Bundle bundle) {
                byte[] byteArray;
                super.onReceiveResult(i16, bundle);
                int i17 = i16 == -1 ? 0 : 2;
                g1 g1Var = this.f163467d.f259435e;
                if (g1Var != null) {
                    r0 r0Var = new r0();
                    r0Var.f219322d = 2;
                    w wVar = new w();
                    if (bundle != null && (byteArray = bundle.getByteArray("select_status_info")) != null) {
                        wVar.parseFrom(byteArray);
                    }
                    r0Var.f219323e = wVar;
                    g1Var.onFinishAction(i17, "", r0Var);
                }
            }
        };
        Context context = (Context) this.f259436f.get();
        if (context != null && (!(context instanceof Activity) || !((Activity) context).isFinishing())) {
            ((StatusThirdShareFeatureService) ((ja0.g0) bv4.n0.c(ja0.g0.class))).sa(context, d1Var, resultReceiver);
        }
        ProgressDialog progressDialog = this.f259440m;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        this.f259440m = null;
    }

    @Override // s44.t0
    public void cancel() {
        com.tencent.mm.modelbase.n1 n1Var;
        this.f259437g = true;
        WeakReference weakReference = this.f259438h;
        if (weakReference != null && (n1Var = (com.tencent.mm.modelbase.n1) weakReference.get()) != null) {
            rg0.j1.d().d(n1Var);
        }
        ProgressDialog progressDialog = this.f259440m;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0125  */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r8, int r9, java.lang.String r10, com.tencent.mm.modelbase.n1 r11) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: h64.h1.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
