package com.tencent.mm.ui.vas;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.b;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.i2;
import androidx.lifecycle.m1;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import j45.a0;
import j45.o0;
import j45.x;
import j45.y;
import j45.z;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import p55.d;
import qo4.l1;
import tw4.a;

@a(32)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/ui/vas/VASCommonActivity;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes12.dex */
public class VASCommonActivity extends MMActivity {

    /* renamed from: e */
    public final String f197735e = "MicroMsg.VAS.VASCommonActivity@" + hashCode();

    /* renamed from: f */
    public final g f197736f;

    /* renamed from: g */
    public final g f197737g;

    public VASCommonActivity() {
        h.a(new z(this));
        this.f197736f = h.a(new y(this));
        this.f197737g = h.a(new x(this));
    }

    public int K6() {
        return R.id.hys;
    }

    public final VASCommonFragment L6() {
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        o.f(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            if (fragment instanceof VASCommonFragment) {
                return (VASCommonFragment) fragment;
            }
        }
        return null;
    }

    public final View M6() {
        Object value = ((n) this.f197736f).getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    public final void N6() {
        ViewGroup viewGroup = this.mWrappingFrame;
        if (viewGroup == null || !(viewGroup instanceof s35.h)) {
            return;
        }
        ((s35.h) viewGroup).C(true);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        VASActivity vASActivity;
        VASActivity vASActivity2;
        VASCommonFragment vASCommonFragmentL6 = L6();
        if (!((vASCommonFragmentL6 == null || (vASActivity2 = vASCommonFragmentL6.f197740p) == null) ? true : vASActivity2.get_isFinishing())) {
            VASCommonFragment vASCommonFragmentL62 = L6();
            if (vASCommonFragmentL62 == null || (vASActivity = vASCommonFragmentL62.f197740p) == null) {
                return;
            }
            vASActivity.finishWithNoAnim();
            return;
        }
        oh5.o oVar = null;
        if (t45.a.f361449d) {
            oh5.o oVar2 = new oh5.o(Integer.valueOf(t45.a.f361446a), t45.a.f361447b, Integer.valueOf(t45.a.f361448c));
            t45.a.f361446a = 0;
            t45.a.f361447b = null;
            t45.a.f361448c = -1;
            t45.a.f361449d = false;
            oVar = oVar2;
        }
        if (oVar != null) {
            setResult(((Number) oVar.f319915d).intValue(), (Intent) oVar.f319916e);
        }
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bt;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean isCallSuperOnSaveInstanceState() {
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public boolean isForceFixStatusBar() {
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        Objects.toString(intent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        boolean z16;
        VASCommonFragment vASCommonFragmentL6 = L6();
        boolean z17 = false;
        if (vASCommonFragmentL6 != null) {
            VASActivity vASActivity = vASCommonFragmentL6.f197740p;
            if (vASActivity != null) {
                vASActivity.onBackPressed();
                z16 = true;
            } else {
                z16 = false;
            }
            if (z16) {
                z17 = true;
            }
        }
        if (z17) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Bundle bundle2;
        Set<String> setKeySet;
        Objects.toString(bundle);
        try {
            int i16 = Build.VERSION.SDK_INT;
            if (i16 == 29 || i16 == 28) {
                if (bundle != null) {
                    bundle.setClassLoader(getClass().getClassLoader());
                }
                if (bundle != null && (bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key")) != null && (setKeySet = bundle2.keySet()) != null) {
                    Iterator<T> it = setKeySet.iterator();
                    while (it.hasNext()) {
                        Object obj = bundle2.get((String) it.next());
                        Bundle bundle3 = obj instanceof Bundle ? (Bundle) obj : null;
                        if (bundle3 != null) {
                            bundle3.setClassLoader(getClass().getClassLoader());
                        }
                    }
                }
            }
        } catch (Throwable th6) {
            m2.n(this.f197735e, th6, "protectSysBundleCrash err", new Object[0]);
        }
        l1.f(this);
        super.onCreate(bundle);
        setActionbarColor(0);
        getWindow().getDecorView().setSystemUiVisibility(1792);
        s35.n.e(getWindow());
        setNavigationbarColor(getResources().getColor(R.color.a9e));
        hideActionbarLine();
        hideActionBarOperationArea();
        b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        boolean z16 = this.mWrappingFrame instanceof s35.h;
        if (bundle == null) {
            a0 a0Var = VASCommonFragment.Q;
            Intent intent = getIntent();
            o.f(intent, "getIntent(...)");
            VASCommonFragment vASCommonFragmentA = a0Var.a(intent, VASCommonFragmentForCommonActivity.class);
            i2 i2VarBeginTransaction = getSupportFragmentManager().beginTransaction();
            i2VarBeginTransaction.h(K6(), vASCommonFragmentA, null, 1);
            i2VarBeginTransaction.d();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        if (fragments.size() > 0) {
            m1 m1Var = (Fragment) fragments.get(fragments.size() - 1);
            if (m1Var instanceof j45.b) {
                VASCommonFragment vASCommonFragment = (VASCommonFragment) ((j45.b) m1Var);
                if (!z16) {
                    vASCommonFragment.getClass();
                    return;
                }
                if (!(vASCommonFragment.getActivity() instanceof VASCommonActivity)) {
                    VASActivity vASActivity = vASCommonFragment.f197740p;
                    if (!((vASActivity == null || vASActivity.getDisableCommonAreaControl()) ? false : true)) {
                        return;
                    }
                }
                vASCommonFragment.d0();
            }
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) throws ClassNotFoundException {
        String className;
        ComponentName component;
        if (!MMFragmentActivity.isVASActivity(intent)) {
            super.startActivity(intent);
            return;
        }
        VASCommonFragment vASCommonFragmentL6 = L6();
        if (vASCommonFragmentL6 != null) {
            if (intent == null || (component = intent.getComponent()) == null || (className = component.getClassName()) == null) {
                className = "";
            }
            Class<?> cls = Class.forName(className);
            VASActivity vASActivity = vASCommonFragmentL6.f197740p;
            if (vASActivity != null) {
                o0.f(vASActivity, cls, intent, null, -1);
            }
        }
    }
}
