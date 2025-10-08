package com.tencent.mm.ui.base.preference;

import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public class k0 implements o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EditPreference f186246a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Preference f186247b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0 f186248c;

    public k0(l0 l0Var, EditPreference editPreference, Preference preference) {
        this.f186248c = l0Var;
        this.f186246a = editPreference;
        this.f186247b = preference;
    }

    @Override // com.tencent.mm.ui.base.preference.o
    public void a(boolean z16) {
        if (z16) {
            l0 l0Var = this.f186248c;
            MMPreferenceFragment mMPreferenceFragment = l0Var.f186250d;
            WeakReference weakReference = MMPreferenceFragment.f186173i;
            mMPreferenceFragment.getClass();
            EditPreference editPreference = this.f186246a;
            if (editPreference.f186195v) {
                l0Var.f186250d.f186176f.edit().putString(this.f186247b.f186190q, editPreference.N).commit();
            }
            l0Var.f186250d.f186174d.notifyDataSetChanged();
        }
    }
}
