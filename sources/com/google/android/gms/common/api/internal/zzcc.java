package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.i2;
import com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import t0.b;

/* loaded from: classes11.dex */
public final class zzcc extends HellAndroidXFragment implements LifecycleFragment {
    private static WeakHashMap<FragmentActivity, WeakReference<zzcc>> zzla = new WeakHashMap<>();
    private Map<String, LifecycleCallback> zzlb = new b();
    private int zzlc = 0;
    private Bundle zzld;

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    public final void addCallback(String str, LifecycleCallback lifecycleCallback) {
        if (this.zzlb.containsKey(str)) {
            StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 59);
            sb6.append("LifecycleCallback with tag ");
            sb6.append(str);
            sb6.append(" already added to this fragment.");
            throw new IllegalArgumentException(sb6.toString());
        }
        this.zzlb.put(str, lifecycleCallback);
        if (this.zzlc > 0) {
            new Handler(Looper.getMainLooper()).post(new zzcd(this, lifecycleCallback, str));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator<LifecycleCallback> it = this.zzlb.values().iterator();
        while (it.hasNext()) {
            it.next().dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    public final <T extends LifecycleCallback> T getCallbackOrNull(String str, Class<T> cls) {
        return cls.cast(this.zzlb.get(str));
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    public final /* synthetic */ Activity getLifecycleActivity() {
        return getActivity();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    public final boolean isCreated() {
        return this.zzlc > 0;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    public final boolean isStarted() {
        return this.zzlc >= 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        Iterator<LifecycleCallback> it = this.zzlb.values().iterator();
        while (it.hasNext()) {
            it.next().onActivityResult(i16, i17, intent);
        }
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.zzlc = 1;
        this.zzld = bundle;
        for (Map.Entry<String, LifecycleCallback> entry : this.zzlb.entrySet()) {
            entry.getValue().onCreate(bundle != null ? bundle.getBundle(entry.getKey()) : null);
        }
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.zzlc = 5;
        Iterator<LifecycleCallback> it = this.zzlb.values().iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.zzlc = 3;
        Iterator<LifecycleCallback> it = this.zzlb.values().iterator();
        while (it.hasNext()) {
            it.next().onResume();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle == null) {
            return;
        }
        for (Map.Entry<String, LifecycleCallback> entry : this.zzlb.entrySet()) {
            Bundle bundle2 = new Bundle();
            entry.getValue().onSaveInstanceState(bundle2);
            bundle.putBundle(entry.getKey(), bundle2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        this.zzlc = 2;
        Iterator<LifecycleCallback> it = this.zzlb.values().iterator();
        while (it.hasNext()) {
            it.next().onStart();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.zzlc = 4;
        Iterator<LifecycleCallback> it = this.zzlb.values().iterator();
        while (it.hasNext()) {
            it.next().onStop();
        }
    }

    public static zzcc zza(FragmentActivity fragmentActivity) {
        zzcc zzccVar;
        WeakReference<zzcc> weakReference = zzla.get(fragmentActivity);
        if (weakReference != null && (zzccVar = weakReference.get()) != null) {
            return zzccVar;
        }
        try {
            zzcc zzccVar2 = (zzcc) fragmentActivity.getSupportFragmentManager().findFragmentByTag("SupportLifecycleFragmentImpl");
            if (zzccVar2 == null || zzccVar2.isRemoving()) {
                zzccVar2 = new zzcc();
                i2 i2VarBeginTransaction = fragmentActivity.getSupportFragmentManager().beginTransaction();
                i2VarBeginTransaction.h(0, zzccVar2, "SupportLifecycleFragmentImpl", 1);
                i2VarBeginTransaction.e();
            }
            zzla.put(fragmentActivity, new WeakReference<>(zzccVar2));
            return zzccVar2;
        } catch (ClassCastException e16) {
            throw new IllegalStateException("Fragment with tag SupportLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e16);
        }
    }
}
