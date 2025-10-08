package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.ComponentActivity;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* loaded from: classes12.dex */
public class FragmentActivity extends ComponentActivity implements s3.f, s3.g {
    static final String FRAGMENTS_TAG = "android:support:fragments";
    boolean mCreated;
    boolean mResumed;
    final t0 mFragments = new t0(new k0(this));
    final androidx.lifecycle.b0 mFragmentLifecycleRegistry = new androidx.lifecycle.b0(this);
    boolean mStopped = true;

    public FragmentActivity() {
        getSavedStateRegistry().b(FRAGMENTS_TAG, new i0(this));
        addOnContextAvailableListener(new j0(this));
    }

    public static boolean E6(FragmentManager fragmentManager, androidx.lifecycle.n nVar) {
        boolean zE6 = false;
        for (Fragment fragment : fragmentManager.getFragments()) {
            if (fragment != null) {
                if (fragment.getHost() != null) {
                    zE6 |= E6(fragment.getChildFragmentManager(), nVar);
                }
                c3 c3Var = fragment.mViewLifecycleOwner;
                if (c3Var != null) {
                    c3Var.b();
                    if (c3Var.f6947d.f7280c.a(androidx.lifecycle.n.STARTED)) {
                        fragment.mViewLifecycleOwner.f6947d.i(nVar);
                        zE6 = true;
                    }
                }
                if (fragment.mLifecycleRegistry.f7280c.a(androidx.lifecycle.n.STARTED)) {
                    fragment.mLifecycleRegistry.i(nVar);
                    zE6 = true;
                }
            }
        }
        return zE6;
    }

    public final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.f7151a.f7171g.getLayoutInflaterFactory().onCreateView(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.mCreated);
        printWriter.print(" mResumed=");
        printWriter.print(this.mResumed);
        printWriter.print(" mStopped=");
        printWriter.print(this.mStopped);
        if (getApplication() != null) {
            t4.b.b(this).a(str2, fileDescriptor, printWriter, strArr);
        }
        this.mFragments.f7151a.f7171g.dump(str, fileDescriptor, printWriter, strArr);
    }

    public FragmentManager getSupportFragmentManager() {
        return this.mFragments.f7151a.f7171g;
    }

    @Deprecated
    public t4.b getSupportLoaderManager() {
        return t4.b.b(this);
    }

    public void markFragmentsCreated() {
        while (E6(getSupportFragmentManager(), androidx.lifecycle.n.CREATED)) {
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        this.mFragments.a();
        super.onActivityResult(i16, i17, intent);
    }

    @Deprecated
    public void onAttachFragment(Fragment fragment) {
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mFragments.a();
        this.mFragments.f7151a.f7171g.dispatchConfigurationChanged(configuration);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.f(androidx.lifecycle.m.ON_CREATE);
        this.mFragments.f7151a.f7171g.dispatchCreate();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i16, Menu menu) {
        if (i16 != 0) {
            return super.onCreatePanelMenu(i16, menu);
        }
        boolean zOnCreatePanelMenu = super.onCreatePanelMenu(i16, menu);
        t0 t0Var = this.mFragments;
        return zOnCreatePanelMenu | t0Var.f7151a.f7171g.dispatchCreateOptionsMenu(menu, getMenuInflater());
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mFragments.f7151a.f7171g.dispatchDestroy();
        this.mFragmentLifecycleRegistry.f(androidx.lifecycle.m.ON_DESTROY);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        this.mFragments.f7151a.f7171g.dispatchLowMemory();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i16, MenuItem menuItem) {
        if (super.onMenuItemSelected(i16, menuItem)) {
            return true;
        }
        if (i16 == 0) {
            return this.mFragments.f7151a.f7171g.dispatchOptionsItemSelected(menuItem);
        }
        if (i16 != 6) {
            return false;
        }
        return this.mFragments.f7151a.f7171g.dispatchContextItemSelected(menuItem);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z16) {
        this.mFragments.f7151a.f7171g.dispatchMultiWindowModeChanged(z16);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.mFragments.a();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i16, Menu menu) {
        if (i16 == 0) {
            this.mFragments.f7151a.f7171g.dispatchOptionsMenuClosed(menu);
        }
        super.onPanelClosed(i16, menu);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.f7151a.f7171g.dispatchPause();
        this.mFragmentLifecycleRegistry.f(androidx.lifecycle.m.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z16) {
        this.mFragments.f7151a.f7171g.dispatchPictureInPictureModeChanged(z16);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Deprecated
    public boolean onPrepareOptionsPanel(View view, Menu menu) {
        return super.onPreparePanel(0, view, menu);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i16, View view, Menu menu) {
        return i16 == 0 ? onPrepareOptionsPanel(view, menu) | this.mFragments.f7151a.f7171g.dispatchPrepareOptionsMenu(menu) : super.onPreparePanel(i16, view, menu);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        this.mFragments.a();
        super.onRequestPermissionsResult(i16, strArr, iArr);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.mResumed = true;
        this.mFragments.a();
        this.mFragments.f7151a.f7171g.execPendingActions(true);
    }

    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.f(androidx.lifecycle.m.ON_RESUME);
        this.mFragments.f7151a.f7171g.dispatchResume();
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            this.mFragments.f7151a.f7171g.dispatchActivityCreated();
        }
        this.mFragments.a();
        this.mFragments.f7151a.f7171g.execPendingActions(true);
        this.mFragmentLifecycleRegistry.f(androidx.lifecycle.m.ON_START);
        this.mFragments.f7151a.f7171g.dispatchStart();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.a();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        this.mFragments.f7151a.f7171g.dispatchStop();
        this.mFragmentLifecycleRegistry.f(androidx.lifecycle.m.ON_STOP);
    }

    public void setEnterSharedElementCallback(s3.y1 y1Var) {
        int i16 = s3.h.f351581c;
        s3.b.c(this, null);
    }

    public void setExitSharedElementCallback(s3.y1 y1Var) {
        int i16 = s3.h.f351581c;
        s3.b.d(this, null);
    }

    public void startActivityFromFragment(Fragment fragment, Intent intent, int i16) {
        startActivityFromFragment(fragment, intent, i16, (Bundle) null);
    }

    @Deprecated
    public void startIntentSenderFromFragment(Fragment fragment, IntentSender intentSender, int i16, Intent intent, int i17, int i18, int i19, Bundle bundle) throws IntentSender.SendIntentException {
        if (i16 != -1) {
            fragment.startIntentSenderForResult(intentSender, i16, intent, i17, i18, i19, bundle);
        } else {
            int i26 = s3.h.f351581c;
            s3.a.c(this, intentSender, i16, intent, i17, i18, i19, bundle);
        }
    }

    public void supportFinishAfterTransition() {
        int i16 = s3.h.f351581c;
        s3.b.a(this);
    }

    @Deprecated
    public void supportInvalidateOptionsMenu() {
        invalidateOptionsMenu();
    }

    public void supportPostponeEnterTransition() {
        int i16 = s3.h.f351581c;
        s3.b.b(this);
    }

    public void supportStartPostponedEnterTransition() {
        int i16 = s3.h.f351581c;
        s3.b.e(this);
    }

    @Override // s3.g
    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i16) {
    }

    public void startActivityFromFragment(Fragment fragment, Intent intent, int i16, Bundle bundle) {
        if (i16 != -1) {
            fragment.startActivityForResult(intent, i16, bundle);
        } else {
            int i17 = s3.h.f351581c;
            s3.a.b(this, intent, -1, bundle);
        }
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }
}
