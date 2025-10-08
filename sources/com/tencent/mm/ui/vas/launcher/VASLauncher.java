package com.tencent.mm.ui.vas.launcher;

import android.content.ComponentName;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.i2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.component.UIComponentActivity;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.vas.VASCommonFragment;
import ie0.a;
import j45.o0;
import j45.t;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s35.m;
import v45.b;
import y45.p2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/ui/vas/launcher/VASLauncher;", "Lcom/tencent/mm/ui/MMFragmentActivity;", "<init>", "()V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class VASLauncher extends MMFragmentActivity {

    /* renamed from: g */
    public static final /* synthetic */ int f197764g = 0;

    /* renamed from: e */
    public b f197765e = new b(0, 0, 0, 0, null, false, false, null, null, null, 1023, null);

    /* renamed from: f */
    public boolean f197766f;

    public final VASCommonFragment J6() {
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        o.f(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            if (fragment instanceof VASCommonFragment) {
                VASCommonFragment vASCommonFragment = (VASCommonFragment) fragment;
                if (!t.c(vASCommonFragment.A)) {
                    return vASCommonFragment;
                }
            }
        }
        return null;
    }

    public final View K6() {
        try {
            return findViewById(R.id.hyv);
        } catch (Throwable th6) {
            m2.n("MicroMsg.VAS.VASLauncher", th6, "find view err", new Object[0]);
            return null;
        }
    }

    public final boolean L6() {
        View viewK6 = K6();
        return viewK6 != null && viewK6.getVisibility() == 0;
    }

    public final boolean M6() {
        View viewK6 = K6();
        boolean z16 = false;
        if (viewK6 != null && viewK6.getVisibility() == 0) {
            z16 = true;
        }
        if (z16) {
            return true;
        }
        return N6();
    }

    public boolean N6() {
        return false;
    }

    public void O6() {
        m mVarC = m.c(this);
        if (mVarC != null) {
            mVarC.a();
        }
        if (mVarC != null) {
            mVarC.e();
        }
    }

    public void P6() {
    }

    public void Q6() {
    }

    public void R6() {
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        boolean z16;
        if (!M6()) {
            super.onBackPressed();
            return;
        }
        VASCommonFragment vASCommonFragmentJ6 = J6();
        boolean z17 = false;
        if (vASCommonFragmentJ6 != null) {
            VASActivity vASActivity = vASCommonFragmentJ6.f197740p;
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

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        VASCommonFragment vASCommonFragmentJ6 = J6();
        VASActivity vASActivity = vASCommonFragmentJ6 != null ? vASCommonFragmentJ6.f197740p : null;
        if (vASActivity != null) {
            vASActivity.onConfigurationChanged(newConfig);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent event) {
        o.g(event, "event");
        if (!M6()) {
            return super.onKeyDown(i16, event);
        }
        VASCommonFragment vASCommonFragmentJ6 = J6();
        boolean z16 = false;
        if (vASCommonFragmentJ6 != null) {
            VASActivity vASActivity = vASCommonFragmentJ6.f197740p;
            if (vASActivity != null && vASActivity.onKeyDown(i16, event)) {
                z16 = true;
            }
        }
        if (z16) {
            return true;
        }
        return super.onKeyDown(i16, event);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        if (intent != null) {
            intent.getFlags();
        }
        if (M6()) {
            int flags = intent != null ? intent.getFlags() : 0;
            if (!(intent != null ? intent.getBooleanExtra("KEY_IGNORE_CLEAR_TOP_IN_VAS", false) : false) && (flags & 67108864) != 0) {
                Objects.toString(intent);
                try {
                    if (L6()) {
                        while (getSupportFragmentManager().getBackStackEntryCount() > 0) {
                            getSupportFragmentManager().popBackStackImmediate();
                        }
                    }
                } catch (Throwable th6) {
                    m2.n("MicroMsg.VAS.VASLauncher", th6, "handleVASOnNewIntent err", new Object[0]);
                }
            }
        }
        super.onNewIntent(intent);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i16, Bundle bundle) {
        String className;
        ComponentName component;
        if (!M6()) {
            super.startActivityForResult(intent, i16, bundle);
            return;
        }
        View viewK6 = K6();
        if (viewK6 == null) {
            super.startActivityForResult(intent, i16, bundle);
            return;
        }
        if (!(intent != null && t.d(intent, 2))) {
            super.startActivityForResult(intent, i16, bundle);
            return;
        }
        MMFragmentActivity.aReporter.b(intent, this, true);
        Iterator it = UIComponentActivity.activeUIComponents$default(this, false, 1, null).iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onStartActivityForResult(intent, i16, bundle);
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(viewK6, arrayList.toArray(), "com/tencent/mm/ui/vas/launcher/VASLauncher", "startActivityForResult", "(Landroid/content/Intent;ILandroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewK6.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(viewK6, "com/tencent/mm/ui/vas/launcher/VASLauncher", "startActivityForResult", "(Landroid/content/Intent;ILandroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewK6.setOnClickListener(o45.b.f316528d);
        if (intent == null || (component = intent.getComponent()) == null || (className = component.getClassName()) == null) {
            className = "";
        }
        Class<?> cls = Class.forName(className);
        VASCommonFragment vASCommonFragmentA = o0.a(cls, intent, false, true, true, null, 32, null);
        vASCommonFragmentA.setTargetFragment(null, i16);
        Window window = getWindow();
        o.f(window, "getWindow(...)");
        this.f197765e = v45.c.b(window, false);
        m2.j("MicroMsg.VAS.VASLauncher", "startActivityForResult lastWindowStyle:" + this.f197765e, null);
        i2 i2VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        i2VarBeginTransaction.l(R.anim.f7, R.anim.f8, R.anim.f9, R.anim.f_);
        i2VarBeginTransaction.h(R.id.hys, vASCommonFragmentA, null, 1);
        i2VarBeginTransaction.c(cls.getName());
        i2VarBeginTransaction.f7035p = true;
        i2VarBeginTransaction.e();
        p2.d(this);
        new WeakReference(vASCommonFragmentA);
        p45.b bVar = p45.b.f324399d;
        bVar.N2(this, intent);
        bVar.x(this);
        Q6();
        this.f197766f = true;
    }
}
