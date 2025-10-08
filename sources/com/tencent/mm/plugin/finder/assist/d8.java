package com.tencent.mm.plugin.finder.assist;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes.dex */
public final class d8 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f96617d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f96618e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f96619f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f96620g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f96621h;

    public d8(AppCompatActivity appCompatActivity, String str, boolean z16, BaseFinderFeed baseFinderFeed, int i16) {
        this.f96617d = appCompatActivity;
        this.f96618e = str;
        this.f96619f = z16;
        this.f96620g = baseFinderFeed;
        this.f96621h = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[4];
        AppCompatActivity context = this.f96617d;
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        objArr[0] = jzVar != null ? jzVar.f126832o : null;
        objArr[1] = this.f96618e;
        objArr[2] = 1;
        objArr[3] = ((q90.b5) ((r90.t4) bv4.n0.c(r90.t4.class))).aa();
        g0Var.c(21180, objArr);
        Bundle bundle = new Bundle();
        bundle.putBoolean("key_finder_sns_post_within_30s", this.f96619f);
        r7.f97042a.F(this.f96617d, this.f96620g, bundle, 5, this.f96621h);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderUIUtil", "[checkShowShareSnsLayout] click share to sns", null);
    }
}
