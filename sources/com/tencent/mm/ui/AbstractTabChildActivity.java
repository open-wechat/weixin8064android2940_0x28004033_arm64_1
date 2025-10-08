package com.tencent.mm.ui;

import android.os.Bundle;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes9.dex */
public abstract class AbstractTabChildActivity extends AppCompatActivity {

    public static abstract class AbStractTabFragment extends MMFragment implements p7 {

        /* renamed from: d, reason: collision with root package name */
        public boolean f184944d;

        /* renamed from: e, reason: collision with root package name */
        public Bundle f184945e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f184946f;

        /* renamed from: g, reason: collision with root package name */
        public boolean f184947g;

        /* renamed from: h, reason: collision with root package name */
        public boolean f184948h = false;

        /* renamed from: i, reason: collision with root package name */
        public boolean f184949i = false;

        /* renamed from: m, reason: collision with root package name */
        public boolean f184950m = false;

        @Override // com.tencent.mm.ui.p7
        public void F() {
        }

        @Override // com.tencent.mm.ui.p7
        public void G() {
            this.f184949i = true;
        }

        public abstract void O(Bundle bundle);

        public abstract void P();

        public abstract void S();

        public abstract void T();

        public abstract void U();

        public abstract void V();

        public abstract void W();

        @Override // com.tencent.mm.ui.MMFragment
        public int getLayoutId() {
            return 0;
        }

        @Override // com.tencent.mm.ui.p7
        public void n() {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.INIT", "deliverOnTabResume %s", Boolean.valueOf(this.f184948h));
            if (this.f184948h) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.INIT", "checkNeedRecreate", null);
                if (this.f184944d) {
                    O(this.f184945e);
                    this.f184944d = false;
                }
                this.f184950m = true;
                System.currentTimeMillis();
                if (this.f184946f) {
                    this.f184946f = false;
                    H();
                }
                T();
                toString();
                System.currentTimeMillis();
                this.f184947g = true;
                this.f184948h = false;
            }
        }

        @Override // androidx.fragment.app.Fragment
        public void onActivityCreated(Bundle bundle) {
            super.onActivityCreated(bundle);
            this.f184944d = true;
            this.f184945e = bundle;
        }

        @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
        public void onDestroy() {
            if (this.f184950m) {
                P();
            }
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
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.INIT", "onPause", null);
            if (this.f184947g) {
                System.currentTimeMillis();
                S();
                toString();
                System.currentTimeMillis();
                this.f184947g = false;
            }
        }

        @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
        public void onResume() {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.INIT", "onResume", null);
            super.onResume();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.INIT", "resumeWithVerify %s", Boolean.valueOf(this.f184948h));
            LauncherUI launcherUI = LauncherUI.getInstance();
            if (launcherUI == null || !launcherUI.f185239q) {
                return;
            }
            this.f184948h = true;
            if (this.f184949i) {
                n();
                this.f184949i = false;
            }
        }

        @Override // com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
        public void onStart() {
            super.onStart();
            LauncherUI launcherUI = LauncherUI.getInstance();
            if (launcherUI == null || !launcherUI.f185239q) {
                return;
            }
            U();
        }

        @Override // com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
        public void onStop() {
            super.onStop();
            V();
        }

        @Override // com.tencent.mm.ui.MMFragment
        public boolean supportNavigationSwipeBack() {
            return false;
        }

        @Override // com.tencent.mm.ui.p7
        public void w() {
            K();
            this.f184946f = true;
        }
    }
}
