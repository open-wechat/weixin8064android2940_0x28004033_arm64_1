package nh1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.e2;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.g0;

/* loaded from: classes.dex */
public final class a implements e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f311447a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f0 f311448b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g0 f311449c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f311450d;

    public a(int i16, f0 f0Var, g0 g0Var, di5.l lVar) {
        this.f311447a = i16;
        this.f311448b = f0Var;
        this.f311449c = g0Var;
        this.f311450d = lVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.e2
    public final void onDismiss() {
        StringBuilder sb6 = new StringBuilder("OnDismiss, originOption=");
        sb6.append(this.f311447a);
        sb6.append(" option=");
        f0 f0Var = this.f311448b;
        sb6.append(f0Var.f292775d);
        sb6.append(", restartTime=");
        sb6.append(this.f311449c.f292780d);
        m2.j("BackupUIUtils", sb6.toString(), null);
        this.f311450d.invoke(Integer.valueOf(f0Var.f292775d));
    }
}
