package com.tencent.mm.plugin.finder.assist;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes.dex */
public final class e8 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f96658d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f96659e;

    public e8(AppCompatActivity appCompatActivity, String str) {
        this.f96658d = appCompatActivity;
        this.f96659e = str;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[4];
        AppCompatActivity context = this.f96658d;
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        objArr[0] = jzVar != null ? jzVar.f126832o : null;
        objArr[1] = this.f96659e;
        objArr[2] = 0;
        objArr[3] = ((q90.b5) ((r90.t4) bv4.n0.c(r90.t4.class))).aa();
        g0Var.c(21180, objArr);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderUIUtil", "[checkShowShareSnsLayout] click cancel", null);
    }
}
