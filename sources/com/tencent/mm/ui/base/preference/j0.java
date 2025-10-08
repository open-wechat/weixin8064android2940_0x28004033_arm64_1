package com.tencent.mm.ui.base.preference;

import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public class j0 implements k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DialogPreference f186243a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Preference f186244b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0 f186245c;

    public j0(l0 l0Var, DialogPreference dialogPreference, Preference preference) {
        this.f186245c = l0Var;
        this.f186243a = dialogPreference;
        this.f186244b = preference;
    }

    @Override // com.tencent.mm.ui.base.preference.k
    public void a(boolean z16) {
        if (z16) {
            l0 l0Var = this.f186245c;
            MMPreferenceFragment mMPreferenceFragment = l0Var.f186250d;
            WeakReference weakReference = MMPreferenceFragment.f186173i;
            mMPreferenceFragment.getClass();
            DialogPreference dialogPreference = this.f186243a;
            if (dialogPreference.f186195v) {
                l0Var.f186250d.f186176f.edit().putString(this.f186244b.f186190q, dialogPreference.K.f186239h).commit();
            }
            l0Var.f186250d.f186174d.notifyDataSetChanged();
        }
    }
}
