package com.tencent.mm.ui.base.preference;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.FinderNewSettingPrivacyPreference;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.kd;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public abstract class MMPreferenceFragment extends MMFragment {

    /* renamed from: i, reason: collision with root package name */
    public static WeakReference f186173i;

    /* renamed from: d, reason: collision with root package name */
    public h0 f186174d;

    /* renamed from: e, reason: collision with root package name */
    public ListView f186175e;

    /* renamed from: f, reason: collision with root package name */
    public SharedPreferences f186176f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f186177g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f186178h;

    public static void O() {
        WeakReference weakReference = f186173i;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null) {
            view.setSelected(false);
            f186173i = null;
        }
    }

    public abstract int P();

    public abstract boolean S(r rVar, Preference preference, n0 n0Var);

    public boolean T(r rVar, Preference preference, View view) {
        return false;
    }

    @Override // com.tencent.mm.ui.MMFragment
    public int getLayoutId() {
        return 0;
    }

    @Override // com.tencent.mm.ui.MMFragment
    public View getLayoutView() {
        return kd.f195872c.a("LayoutsForLauncherUI").a(LayoutInflater.from(getContext()), R.layout.c07, null, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iP;
        super.onActivityCreated(bundle);
        this.f186178h = false;
        this.f186176f = getSharedPreferences(getPackageName() + "_preferences", 0);
        this.f186175e = (ListView) findViewById(android.R.id.list);
        h0 h0Var = new h0(getContext(), this.f186175e, this.f186176f);
        this.f186174d = h0Var;
        h0Var.f186232x = new i0(this);
        h0Var.notifyDataSetChanged();
        if (!(!(this instanceof FinderNewSettingPrivacyPreference)) && !this.f186178h && (iP = P()) != -1) {
            this.f186174d.g(iP);
            this.f186178h = true;
        }
        this.f186175e.setAdapter((ListAdapter) this.f186174d);
        this.f186175e.setOnItemClickListener(new l0(this));
        this.f186175e.setOnItemLongClickListener(new m0(this));
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onContextItemSelected(MenuItem menuItem) {
        return super.onContextItemSelected(menuItem);
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        h0 h0Var = this.f186174d;
        if (h0Var != null) {
            h0Var.notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        O();
    }
}
