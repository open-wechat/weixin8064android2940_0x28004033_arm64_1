package androidx.preference;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.util.DeviceProperties;
import com.tencent.mm.R;
import com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment;

/* loaded from: classes12.dex */
public abstract class PreferenceFragmentCompat extends HellAndroidXFragment implements b0, z, a0, e {

    /* renamed from: d */
    public c0 f7451d;

    /* renamed from: e */
    public RecyclerView f7452e;

    /* renamed from: f */
    public boolean f7453f;

    /* renamed from: g */
    public boolean f7454g;

    /* renamed from: h */
    public Context f7455h;

    /* renamed from: i */
    public int f7456i = R.layout.c_l;

    /* renamed from: m */
    public final t f7457m = new t(this);

    /* renamed from: n */
    public final Handler f7458n = new r(this);

    /* renamed from: o */
    public final Runnable f7459o = new s(this);

    public Preference N(CharSequence charSequence) {
        PreferenceScreen preferenceScreen;
        c0 c0Var = this.f7451d;
        if (c0Var == null || (preferenceScreen = c0Var.f7476g) == null) {
            return null;
        }
        return preferenceScreen.J(charSequence);
    }

    public abstract void O(Bundle bundle, String str);

    public void P(int i16, String str) throws Resources.NotFoundException {
        c0 c0Var = this.f7451d;
        if (c0Var == null) {
            throw new RuntimeException("This should be called after super.onCreate.");
        }
        Context context = this.f7455h;
        c0Var.f7474e = true;
        y yVar = new y(context, c0Var);
        XmlResourceParser xml = context.getResources().getXml(i16);
        try {
            Preference preferenceC = yVar.c(xml, null);
            xml.close();
            PreferenceScreen preferenceScreen = (PreferenceScreen) preferenceC;
            preferenceScreen.q(c0Var);
            SharedPreferences.Editor editor = c0Var.f7473d;
            if (editor != null) {
                editor.apply();
            }
            boolean z16 = false;
            c0Var.f7474e = false;
            Preference preference = preferenceScreen;
            if (str != null) {
                Preference preferenceJ = preferenceScreen.J(str);
                boolean z17 = preferenceJ instanceof PreferenceScreen;
                preference = preferenceJ;
                if (!z17) {
                    throw new IllegalArgumentException("Preference object with key " + str + " is not a PreferenceScreen");
                }
            }
            PreferenceScreen preferenceScreen2 = (PreferenceScreen) preference;
            c0 c0Var2 = this.f7451d;
            PreferenceScreen preferenceScreen3 = c0Var2.f7476g;
            if (preferenceScreen2 != preferenceScreen3) {
                if (preferenceScreen3 != null) {
                    preferenceScreen3.t();
                }
                c0Var2.f7476g = preferenceScreen2;
                z16 = true;
            }
            if (!z16 || preferenceScreen2 == null) {
                return;
            }
            this.f7453f = true;
            if (this.f7454g) {
                Handler handler = this.f7458n;
                if (handler.hasMessages(1)) {
                    return;
                }
                handler.obtainMessage(1).sendToTarget();
            }
        } catch (Throwable th6) {
            xml.close();
            throw th6;
        }
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TypedValue typedValue = new TypedValue();
        getActivity().getTheme().resolveAttribute(R.attr.hz, typedValue, true);
        int i16 = typedValue.resourceId;
        if (i16 == 0) {
            i16 = R.style.of;
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getActivity(), i16);
        this.f7455h = contextThemeWrapper;
        c0 c0Var = new c0(contextThemeWrapper);
        this.f7451d = c0Var;
        c0Var.f7479j = this;
        O(bundle, getArguments() != null ? getArguments().getString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT") : null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView recyclerView;
        TypedArray typedArrayObtainStyledAttributes = this.f7455h.obtainStyledAttributes(null, g0.f7497g, R.attr.hu, 0);
        this.f7456i = typedArrayObtainStyledAttributes.getResourceId(0, this.f7456i);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1);
        boolean z16 = typedArrayObtainStyledAttributes.getBoolean(3, true);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(this.f7455h);
        View viewInflate = layoutInflaterCloneInContext.inflate(this.f7456i, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(android.R.id.list_container);
        if (!(viewFindViewById instanceof ViewGroup)) {
            throw new RuntimeException("Content has view with id attribute 'android.R.id.list_container' that is not a ViewGroup class");
        }
        ViewGroup viewGroup2 = (ViewGroup) viewFindViewById;
        if (!this.f7455h.getPackageManager().hasSystemFeature(DeviceProperties.FEATURE_AUTO) || (recyclerView = (RecyclerView) viewGroup2.findViewById(R.id.lqa)) == null) {
            recyclerView = (RecyclerView) layoutInflaterCloneInContext.inflate(R.layout.c_n, viewGroup2, false);
            recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
            recyclerView.setAccessibilityDelegateCompat(new e0(recyclerView));
        }
        this.f7452e = recyclerView;
        t tVar = this.f7457m;
        recyclerView.N(tVar);
        if (drawable != null) {
            tVar.getClass();
            tVar.f7515e = drawable.getIntrinsicHeight();
        } else {
            tVar.f7515e = 0;
        }
        tVar.f7514d = drawable;
        tVar.f7517g.f7452e.C0();
        if (dimensionPixelSize != -1) {
            tVar.f7515e = dimensionPixelSize;
            tVar.f7517g.f7452e.C0();
        }
        tVar.f7516f = z16;
        if (this.f7452e.getParent() == null) {
            viewGroup2.addView(this.f7452e);
        }
        this.f7458n.post(this.f7459o);
        return viewInflate;
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        PreferenceScreen preferenceScreen;
        Handler handler = this.f7458n;
        handler.removeCallbacks(this.f7459o);
        handler.removeMessages(1);
        if (this.f7453f && (preferenceScreen = this.f7451d.f7476g) != null) {
            preferenceScreen.t();
        }
        this.f7452e = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        PreferenceScreen preferenceScreen = this.f7451d.f7476g;
        if (preferenceScreen != null) {
            Bundle bundle2 = new Bundle();
            preferenceScreen.e(bundle2);
            bundle.putBundle("android:preferences", bundle2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        c0 c0Var = this.f7451d;
        c0Var.f7477h = this;
        c0Var.f7478i = this;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        c0 c0Var = this.f7451d;
        c0Var.f7477h = null;
        c0Var.f7478i = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        PreferenceScreen preferenceScreen;
        Bundle bundle2;
        PreferenceScreen preferenceScreen2;
        super.onViewCreated(view, bundle);
        if (bundle != null && (bundle2 = bundle.getBundle("android:preferences")) != null && (preferenceScreen2 = this.f7451d.f7476g) != null) {
            preferenceScreen2.d(bundle2);
        }
        if (this.f7453f && (preferenceScreen = this.f7451d.f7476g) != null) {
            this.f7452e.setAdapter(new x(preferenceScreen));
            preferenceScreen.p();
        }
        this.f7454g = true;
    }

    @Override // androidx.preference.b0
    public boolean y(Preference preference) {
        if (preference.f7436t != null) {
            getActivity();
        }
        return false;
    }
}
