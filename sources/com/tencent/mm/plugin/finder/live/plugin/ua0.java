package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import com.tencent.mm.view.MMPAGView;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class ua0 implements s65.v1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ za0 f108513d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f108514e;

    public ua0(za0 za0Var, boolean z16) {
        this.f108513d = za0Var;
        this.f108514e = z16;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveTitlePlugin", "[showOrDismissAnimView] onAnimationCancel", null);
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        za0 za0Var = this.f108513d;
        za0Var.f109255z.setVisibility(4);
        za0Var.A.setVisibility(4);
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) throws JSONException, Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveTitlePlugin", "[showOrDismissAnimView] onAnimationEnd", null);
        Boolean bool = Boolean.FALSE;
        this.f108513d.F1(this.f108514e, "#5", bool, bool);
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
    }
}
