package com.tencent.mm.ui.base.preference;

/* loaded from: classes9.dex */
public class z implements o {

    /* renamed from: a */
    public final /* synthetic */ EditPreference f186270a;

    /* renamed from: b */
    public final /* synthetic */ Preference f186271b;

    /* renamed from: c */
    public final /* synthetic */ a0 f186272c;

    public z(a0 a0Var, EditPreference editPreference, Preference preference) {
        this.f186272c = a0Var;
        this.f186270a = editPreference;
        this.f186271b = preference;
    }

    @Override // com.tencent.mm.ui.base.preference.o
    public void a(boolean z16) {
        if (z16) {
            a0 a0Var = this.f186272c;
            a0Var.f186201d.dirty = true;
            EditPreference editPreference = this.f186270a;
            if (editPreference.f186195v) {
                a0Var.f186201d.f186172sp.edit().putString(this.f186271b.f186190q, editPreference.N).commit();
            }
            a0Var.f186201d.adapter.notifyDataSetChanged();
        }
    }
}
