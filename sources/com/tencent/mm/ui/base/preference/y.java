package com.tencent.mm.ui.base.preference;

/* loaded from: classes9.dex */
public class y implements k {

    /* renamed from: a */
    public final /* synthetic */ DialogPreference f186267a;

    /* renamed from: b */
    public final /* synthetic */ Preference f186268b;

    /* renamed from: c */
    public final /* synthetic */ a0 f186269c;

    public y(a0 a0Var, DialogPreference dialogPreference, Preference preference) {
        this.f186269c = a0Var;
        this.f186267a = dialogPreference;
        this.f186268b = preference;
    }

    @Override // com.tencent.mm.ui.base.preference.k
    public void a(boolean z16) {
        if (z16) {
            a0 a0Var = this.f186269c;
            a0Var.f186201d.dirty = true;
            DialogPreference dialogPreference = this.f186267a;
            if (dialogPreference.f186195v) {
                a0Var.f186201d.f186172sp.edit().putString(this.f186268b.f186190q, dialogPreference.K.f186239h).commit();
            }
            a0Var.f186201d.adapter.notifyDataSetChanged();
        }
    }
}
