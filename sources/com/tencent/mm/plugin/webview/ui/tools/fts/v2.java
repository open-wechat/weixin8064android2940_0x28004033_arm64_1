package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.view.MenuItem;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class v2 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mh4.w1 f174639d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f174640e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x2 f174641f;

    public v2(x2 x2Var, mh4.w1 w1Var, int i16) {
        this.f174641f = x2Var;
        this.f174639d = w1Var;
        this.f174640e = i16;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int i17 = this.f174640e;
        mh4.w1 w1Var = this.f174639d;
        if (w1Var != null) {
            ((i0) w1Var).a(i16, i17);
        }
        ((HashMap) this.f174641f.f174661a).remove(Integer.valueOf(i17));
    }
}
