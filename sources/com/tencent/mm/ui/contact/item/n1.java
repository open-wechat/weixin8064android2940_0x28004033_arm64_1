package com.tencent.mm.ui.contact.item;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes.dex */
public final class n1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f193983d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f193984e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f193985f;

    public n1(q1 q1Var, String str, int i16) {
        this.f193983d = q1Var;
        this.f193984e = str;
        this.f193985f = i16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        q1 q1Var = this.f193983d;
        String str = this.f193984e;
        int i17 = this.f193985f;
        q1.g(q1Var, str, i17);
        com.tencent.mm.ui.mvvm.uic.conversation.recent.b.d(i17, str);
        o55.r rVar = q1Var.E;
        if (rVar != null) {
            rVar.a();
        }
    }
}
