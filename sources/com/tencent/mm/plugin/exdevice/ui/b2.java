package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes10.dex */
public class b2 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f93862d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c2 f93863e;

    public b2(c2 c2Var, com.tencent.mm.ui.widget.dialog.r3 r3Var) {
        this.f93863e = c2Var;
        this.f93862d = r3Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        this.f93863e.f93871d.runOnUiThread(new a2(this));
        return true;
    }
}
