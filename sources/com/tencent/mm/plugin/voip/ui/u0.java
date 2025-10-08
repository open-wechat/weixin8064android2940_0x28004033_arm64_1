package com.tencent.mm.plugin.voip.ui;

import android.content.Intent;
import com.tencent.mm.pluginsdk.permission.AbsRequestFloatWindowPermissionDialog;

/* loaded from: classes13.dex */
public class u0 implements pp4.a {

    /* renamed from: a */
    public final /* synthetic */ e f166953a;

    /* renamed from: b */
    public final /* synthetic */ Intent f166954b;

    /* renamed from: c */
    public final /* synthetic */ boolean f166955c;

    /* renamed from: d */
    public final /* synthetic */ boolean f166956d;

    /* renamed from: e */
    public final /* synthetic */ t0 f166957e;

    public u0(t0 t0Var, e eVar, Intent intent, boolean z16, boolean z17) {
        this.f166957e = t0Var;
        this.f166953a = eVar;
        this.f166954b = intent;
        this.f166955c = z16;
        this.f166956d = z17;
    }

    @Override // pp4.a
    public void a(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        e eVar = this.f166953a;
        eVar.d();
        if (eVar.a()) {
            this.f166957e.b(this.f166954b, this.f166955c, this.f166956d);
        }
    }

    @Override // pp4.a
    public void b(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        this.f166953a.b();
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
    }

    @Override // pp4.a
    public void c(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        this.f166953a.b();
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
    }
}
