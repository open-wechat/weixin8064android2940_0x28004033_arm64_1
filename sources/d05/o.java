package d05;

import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.Arrays;

/* loaded from: classes9.dex */
public abstract class o extends p {
    public static final n Companion = new n(null);
    public static final String TAG = "SimpleUIComponent";
    public AppCompatActivity activity;
    private Fragment fragment;

    public o(AppCompatActivity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        setActivity(activity);
    }

    public Intent A3() {
        return getIntent();
    }

    @Override // d05.p
    public <T extends View> T findViewByIdByActivity(int i16) {
        return (T) getActivity().findViewById(i16);
    }

    public final AppCompatActivity getActivity() {
        AppCompatActivity appCompatActivity = this.activity;
        if (appCompatActivity != null) {
            return appCompatActivity;
        }
        kotlin.jvm.internal.o.o(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        throw null;
    }

    public final int getColor(int i16) {
        return getResources().getColor(i16);
    }

    public final float getDimension(int i16) {
        return getResources().getDimension(i16);
    }

    @Override // d05.p
    public View getFindViewIdRootView() {
        Fragment fragment = this.fragment;
        if (fragment == null || fragment == null) {
            return null;
        }
        return fragment.getView();
    }

    public final Fragment getFragment() {
        return this.fragment;
    }

    public final Intent getIntent() {
        Intent intent = getActivity().getIntent();
        kotlin.jvm.internal.o.f(intent, "getIntent(...)");
        return intent;
    }

    public final androidx.lifecycle.o getLifecycle() {
        Fragment fragment = this.fragment;
        androidx.lifecycle.o lifecycle = fragment != null ? fragment.getLifecycle() : null;
        if (lifecycle != null) {
            return lifecycle;
        }
        androidx.lifecycle.o lifecycle2 = getActivity().getLifecycle();
        kotlin.jvm.internal.o.f(lifecycle2, "getLifecycle(...)");
        return lifecycle2;
    }

    public final Resources getResources() {
        Resources resources = getActivity().getResources();
        kotlin.jvm.internal.o.f(resources, "getResources(...)");
        return resources;
    }

    public final String getString(int i16) throws Resources.NotFoundException {
        String string = getResources().getString(i16);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // d05.e, androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        StringBuilder sb6 = new StringBuilder("[onCleared] fragment=");
        Fragment fragment = this.fragment;
        sb6.append(fragment != null ? fragment.getClass().getName() : null);
        sb6.append(" activity=");
        sb6.append(getActivity().getClass().getName());
        String string = sb6.toString();
        Object[] objArr = new Object[0];
        if (t.f207369a != null) {
            Object[] obj = Arrays.copyOf(objArr, objArr.length);
            kotlin.jvm.internal.o.g(obj, "obj");
            m2.j(TAG, string, obj);
        }
    }

    public final void setActivity(AppCompatActivity appCompatActivity) {
        kotlin.jvm.internal.o.g(appCompatActivity, "<set-?>");
        this.activity = appCompatActivity;
    }

    public final void setFragment(Fragment fragment) {
        this.fragment = fragment;
    }

    public String toString() {
        return getClass().getName() + '@' + hashCode();
    }

    public final int getColor(int i16, Resources.Theme theme) {
        return getResources().getColor(i16, theme);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public o(Fragment fragment) {
        kotlin.jvm.internal.o.g(fragment, "fragment");
        FragmentActivity activity = fragment.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        this((AppCompatActivity) activity);
        this.fragment = fragment;
    }

    public o() {
    }
}
