package com.tencent.mm.ui;

import android.os.Bundle;
import android.view.KeyEvent;
import com.tencent.mm.ui.base.preference.MMPreferenceFragment;

/* loaded from: classes9.dex */
public abstract class AbstractTabChildPreference extends MMPreferenceFragment implements p7 {

    /* renamed from: m, reason: collision with root package name */
    public boolean f184951m;

    /* renamed from: n, reason: collision with root package name */
    public Bundle f184952n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f184953o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f184954p = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f184955q = false;

    /* renamed from: r, reason: collision with root package name */
    public boolean f184956r;

    @Override // com.tencent.mm.ui.p7
    public void G() {
        this.f184955q = true;
    }

    public abstract void U(Bundle bundle);

    public abstract void V();

    public abstract void W();

    public abstract void X();

    public abstract void Y();

    public abstract void Z();

    @Override // com.tencent.mm.ui.p7
    public void n() {
        int iP;
        if (this.f184954p) {
            if (this.f184951m) {
                U(this.f184952n);
                this.f184951m = false;
            }
            System.currentTimeMillis();
            if (this.f184953o) {
                H();
                this.f184953o = false;
            }
            if (!this.f186178h && (iP = P()) != -1) {
                this.f186174d.g(iP);
                this.f186178h = true;
            }
            X();
            toString();
            System.currentTimeMillis();
            this.f184956r = true;
            this.f184954p = false;
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreferenceFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f184952n = bundle;
        this.f184951m = true;
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        V();
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMFragment
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 == 4 && keyEvent.getAction() == 0) {
            return false;
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (this.f184956r) {
            System.currentTimeMillis();
            W();
            toString();
            System.currentTimeMillis();
            this.f184956r = false;
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreferenceFragment, com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        F();
        LauncherUI launcherUI = LauncherUI.getInstance();
        if (launcherUI == null || !launcherUI.f185239q) {
            return;
        }
        this.f184954p = true;
        if (this.f184955q) {
            n();
            this.f184955q = false;
        }
    }

    @Override // com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        LauncherUI launcherUI = LauncherUI.getInstance();
        if (launcherUI == null || !launcherUI.f185239q) {
            return;
        }
        Y();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreferenceFragment, com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        Z();
    }

    @Override // com.tencent.mm.ui.p7
    public void w() {
        K();
        this.f184953o = true;
    }
}
