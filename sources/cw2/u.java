package cw2;

import android.app.ProgressDialog;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class u implements dw2.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zc1.e0 f206567a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zc1.e0 f206568b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f206569c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f206570d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f206571e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f206572f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f206573g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j f206574h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ dw2.c0 f206575i;

    public u(zc1.e0 e0Var, zc1.e0 e0Var2, String str, ProgressDialog progressDialog, m0 m0Var, Context context, int i16, j jVar, dw2.c0 c0Var) {
        this.f206567a = e0Var;
        this.f206568b = e0Var2;
        this.f206569c = str;
        this.f206570d = progressDialog;
        this.f206571e = m0Var;
        this.f206572f = context;
        this.f206573g = i16;
        this.f206574h = jVar;
        this.f206575i = c0Var;
    }

    @Override // dw2.v
    public void a(boolean z16, boolean z17) {
        this.f206567a.f443487a = Boolean.valueOf(z17);
        this.f206568b.f443487a = Boolean.valueOf(z16);
        m2.j("GameLife.PluginGameLife", "isBlackListAssociateWithWAGame userName:%s,isAssociate:%b,isOwnBlack:%b", this.f206569c, Boolean.valueOf(z16), Boolean.valueOf(z17));
        ProgressDialog progressDialog = this.f206570d;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.f206570d.dismiss();
        m0 m0Var = this.f206571e;
        Context context = this.f206572f;
        String userName = this.f206569c;
        kotlin.jvm.internal.o.f(userName, "$userName");
        int i16 = this.f206573g;
        zc1.e0 e0Var = this.f206567a;
        zc1.e0 e0Var2 = this.f206568b;
        j jVar = this.f206574h;
        dw2.c0 sessionInfo = this.f206575i;
        kotlin.jvm.internal.o.f(sessionInfo, "$sessionInfo");
        m0Var.Na(context, userName, i16, e0Var, e0Var2, jVar, sessionInfo);
    }
}
