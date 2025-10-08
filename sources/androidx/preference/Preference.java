package androidx.preference;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public class Preference implements Comparable<Preference> {
    public boolean A;
    public boolean B;
    public boolean C;
    public final boolean D;
    public final boolean E;
    public final boolean F;
    public final boolean G;
    public final boolean H;
    public final boolean I;

    /* renamed from: J */
    public int f7422J;
    public final int K;
    public n L;
    public List M;
    public PreferenceGroup N;
    public boolean P;
    public final View.OnClickListener Q;

    /* renamed from: d */
    public final Context f7423d;

    /* renamed from: e */
    public c0 f7424e;

    /* renamed from: f */
    public long f7425f;

    /* renamed from: g */
    public boolean f7426g;

    /* renamed from: h */
    public o f7427h;

    /* renamed from: i */
    public p f7428i;

    /* renamed from: m */
    public int f7429m;

    /* renamed from: n */
    public CharSequence f7430n;

    /* renamed from: o */
    public CharSequence f7431o;

    /* renamed from: p */
    public int f7432p;

    /* renamed from: q */
    public Drawable f7433q;

    /* renamed from: r */
    public final String f7434r;

    /* renamed from: s */
    public Intent f7435s;

    /* renamed from: t */
    public final String f7436t;

    /* renamed from: u */
    public Bundle f7437u;

    /* renamed from: v */
    public final boolean f7438v;

    /* renamed from: w */
    public final boolean f7439w;

    /* renamed from: x */
    public final boolean f7440x;

    /* renamed from: y */
    public final String f7441y;

    /* renamed from: z */
    public Object f7442z;

    public static class BaseSavedState extends AbsSavedState {
        public static final Parcelable.Creator<BaseSavedState> CREATOR = new m();

        public BaseSavedState(Parcel parcel) {
            super(parcel);
        }

        public BaseSavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public Preference(Context context, AttributeSet attributeSet, int i16, int i17) {
        this.f7429m = Integer.MAX_VALUE;
        this.f7438v = true;
        this.f7439w = true;
        this.f7440x = true;
        this.A = true;
        this.B = true;
        this.C = true;
        this.D = true;
        this.E = true;
        this.G = true;
        this.I = true;
        this.f7422J = R.layout.c_d;
        this.Q = new l(this);
        this.f7423d = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g0.f7496f, i16, i17);
        this.f7432p = typedArrayObtainStyledAttributes.getResourceId(22, typedArrayObtainStyledAttributes.getResourceId(0, 0));
        this.f7434r = w3.r.h(typedArrayObtainStyledAttributes, 25, 6);
        CharSequence text = typedArrayObtainStyledAttributes.getText(33);
        this.f7430n = text == null ? typedArrayObtainStyledAttributes.getText(4) : text;
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(32);
        this.f7431o = text2 == null ? typedArrayObtainStyledAttributes.getText(7) : text2;
        this.f7429m = typedArrayObtainStyledAttributes.getInt(27, typedArrayObtainStyledAttributes.getInt(8, Integer.MAX_VALUE));
        this.f7436t = w3.r.h(typedArrayObtainStyledAttributes, 21, 13);
        this.f7422J = typedArrayObtainStyledAttributes.getResourceId(26, typedArrayObtainStyledAttributes.getResourceId(3, R.layout.c_d));
        this.K = typedArrayObtainStyledAttributes.getResourceId(34, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        this.f7438v = typedArrayObtainStyledAttributes.getBoolean(20, typedArrayObtainStyledAttributes.getBoolean(2, true));
        boolean z16 = typedArrayObtainStyledAttributes.getBoolean(29, typedArrayObtainStyledAttributes.getBoolean(5, true));
        this.f7439w = z16;
        this.f7440x = typedArrayObtainStyledAttributes.getBoolean(28, typedArrayObtainStyledAttributes.getBoolean(1, true));
        this.f7441y = w3.r.h(typedArrayObtainStyledAttributes, 19, 10);
        this.D = typedArrayObtainStyledAttributes.getBoolean(16, typedArrayObtainStyledAttributes.getBoolean(16, z16));
        this.E = typedArrayObtainStyledAttributes.getBoolean(17, typedArrayObtainStyledAttributes.getBoolean(17, z16));
        if (typedArrayObtainStyledAttributes.hasValue(18)) {
            this.f7442z = u(typedArrayObtainStyledAttributes, 18);
        } else if (typedArrayObtainStyledAttributes.hasValue(11)) {
            this.f7442z = u(typedArrayObtainStyledAttributes, 11);
        }
        this.I = typedArrayObtainStyledAttributes.getBoolean(30, typedArrayObtainStyledAttributes.getBoolean(12, true));
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(31);
        this.F = zHasValue;
        if (zHasValue) {
            this.G = typedArrayObtainStyledAttributes.getBoolean(31, typedArrayObtainStyledAttributes.getBoolean(14, true));
        }
        this.H = typedArrayObtainStyledAttributes.getBoolean(23, typedArrayObtainStyledAttributes.getBoolean(15, false));
        this.C = typedArrayObtainStyledAttributes.getBoolean(24, typedArrayObtainStyledAttributes.getBoolean(24, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    public void B(View view) {
        Intent intent;
        b0 b0Var;
        if (m()) {
            s();
            p pVar = this.f7428i;
            if (pVar != null) {
                b bVar = (b) pVar;
                bVar.f7468a.V = Integer.MAX_VALUE;
                x xVar = bVar.f7469b.f7480a;
                Handler handler = xVar.f7527i;
                Runnable runnable = xVar.f7529n;
                handler.removeCallbacks(runnable);
                handler.post(runnable);
                return;
            }
            c0 c0Var = this.f7424e;
            if ((c0Var == null || (b0Var = c0Var.f7477h) == null || !b0Var.y(this)) && (intent = this.f7435s) != null) {
                Context context = this.f7423d;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "androidx/preference/Preference", "performClick", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "androidx/preference/Preference", "performClick", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        }
    }

    public boolean D(String str) {
        if (!I()) {
            return false;
        }
        if (TextUtils.equals(str, j(null))) {
            return true;
        }
        k();
        SharedPreferences.Editor editorA = this.f7424e.a();
        editorA.putString(this.f7434r, str);
        if (!this.f7424e.f7474e) {
            editorA.apply();
        }
        return true;
    }

    public final void E(View view, boolean z16) {
        view.setEnabled(z16);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                E(viewGroup.getChildAt(childCount), z16);
            }
        }
    }

    public void F(CharSequence charSequence) {
        if ((charSequence != null || this.f7431o == null) && (charSequence == null || charSequence.equals(this.f7431o))) {
            return;
        }
        this.f7431o = charSequence;
        n();
    }

    public final void G(boolean z16) {
        boolean z17;
        if (this.C != z16) {
            this.C = z16;
            n nVar = this.L;
            if (nVar != null) {
                x xVar = (x) nVar;
                if (((ArrayList) xVar.f7524f).contains(this)) {
                    d dVar = xVar.f7528m;
                    dVar.getClass();
                    int i16 = 0;
                    if ((this instanceof PreferenceGroup) || dVar.f7482c) {
                        x xVar2 = dVar.f7480a;
                        Handler handler = xVar2.f7527i;
                        Runnable runnable = xVar2.f7529n;
                        handler.removeCallbacks(runnable);
                        handler.post(runnable);
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    if (z17) {
                        return;
                    }
                    if (!this.C) {
                        int size = ((ArrayList) xVar.f7523e).size();
                        while (i16 < size && !equals(((ArrayList) xVar.f7523e).get(i16))) {
                            if (i16 == size - 1) {
                                return;
                            } else {
                                i16++;
                            }
                        }
                        ((ArrayList) xVar.f7523e).remove(i16);
                        xVar.notifyItemRemoved(i16);
                        return;
                    }
                    Iterator it = ((ArrayList) xVar.f7524f).iterator();
                    int i17 = -1;
                    while (it.hasNext()) {
                        Preference preference = (Preference) it.next();
                        if (equals(preference)) {
                            break;
                        } else if (preference.C) {
                            i17++;
                        }
                    }
                    int i18 = i17 + 1;
                    ((ArrayList) xVar.f7523e).add(i18, this);
                    xVar.notifyItemInserted(i18);
                }
            }
        }
    }

    public boolean H() {
        return !m();
    }

    public boolean I() {
        return this.f7424e != null && this.f7440x && (TextUtils.isEmpty(this.f7434r) ^ true);
    }

    public boolean c(Object obj) {
        o oVar = this.f7427h;
        return oVar == null || oVar.L(this, obj);
    }

    @Override // java.lang.Comparable
    public int compareTo(Preference preference) {
        Preference preference2 = preference;
        int i16 = this.f7429m;
        int i17 = preference2.f7429m;
        if (i16 != i17) {
            return i16 - i17;
        }
        CharSequence charSequence = this.f7430n;
        CharSequence charSequence2 = preference2.f7430n;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference2.f7430n.toString());
    }

    public void d(Bundle bundle) {
        Parcelable parcelable;
        String str = this.f7434r;
        if (!(!TextUtils.isEmpty(str)) || (parcelable = bundle.getParcelable(str)) == null) {
            return;
        }
        this.P = false;
        x(parcelable);
        if (!this.P) {
            throw new IllegalStateException("Derived class did not call super.onRestoreInstanceState()");
        }
    }

    public void e(Bundle bundle) {
        String str = this.f7434r;
        if (!TextUtils.isEmpty(str)) {
            this.P = false;
            Parcelable parcelableY = y();
            if (!this.P) {
                throw new IllegalStateException("Derived class did not call super.onSaveInstanceState()");
            }
            if (parcelableY != null) {
                bundle.putParcelable(str, parcelableY);
            }
        }
    }

    public long i() {
        return this.f7425f;
    }

    public String j(String str) {
        if (!I()) {
            return str;
        }
        k();
        return this.f7424e.b().getString(this.f7434r, str);
    }

    public q k() {
        c0 c0Var = this.f7424e;
        if (c0Var != null) {
            c0Var.getClass();
        }
        return null;
    }

    public CharSequence l() {
        return this.f7431o;
    }

    public boolean m() {
        return this.f7438v && this.A && this.B;
    }

    public void n() {
        n nVar = this.L;
        if (nVar != null) {
            x xVar = (x) nVar;
            int iIndexOf = xVar.f7523e.indexOf(this);
            if (iIndexOf != -1) {
                xVar.notifyItemChanged(iIndexOf, this);
            }
        }
    }

    public void o(boolean z16) {
        List list = this.M;
        if (list == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            Preference preference = (Preference) arrayList.get(i16);
            if (preference.A == z16) {
                preference.A = !z16;
                preference.o(preference.H());
                preference.n();
            }
        }
    }

    public void p() {
        c0 c0Var;
        PreferenceScreen preferenceScreen;
        String str = this.f7441y;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Preference preferenceJ = (TextUtils.isEmpty(str) || (c0Var = this.f7424e) == null || (preferenceScreen = c0Var.f7476g) == null) ? null : preferenceScreen.J(str);
        if (preferenceJ == null) {
            throw new IllegalStateException("Dependency \"" + str + "\" not found for preference \"" + this.f7434r + "\" (title: \"" + ((Object) this.f7430n) + "\"");
        }
        if (preferenceJ.M == null) {
            preferenceJ.M = new ArrayList();
        }
        ((ArrayList) preferenceJ.M).add(this);
        boolean zH = preferenceJ.H();
        if (this.A == zH) {
            this.A = !zH;
            o(H());
            n();
        }
    }

    public void q(c0 c0Var) {
        SharedPreferences sharedPreferencesB;
        long j16;
        this.f7424e = c0Var;
        if (!this.f7426g) {
            synchronized (c0Var) {
                j16 = c0Var.f7471b;
                c0Var.f7471b = 1 + j16;
            }
            this.f7425f = j16;
        }
        k();
        if (I()) {
            if (this.f7424e != null) {
                k();
                sharedPreferencesB = this.f7424e.b();
            } else {
                sharedPreferencesB = null;
            }
            if (sharedPreferencesB.contains(this.f7434r)) {
                z(null);
                return;
            }
        }
        Object obj = this.f7442z;
        if (obj != null) {
            z(obj);
        }
    }

    public void r(f0 f0Var) {
        f0Var.itemView.setOnClickListener(this.Q);
        f0Var.itemView.setId(0);
        TextView textView = (TextView) f0Var.h(android.R.id.title);
        if (textView != null) {
            CharSequence charSequence = this.f7430n;
            if (TextUtils.isEmpty(charSequence)) {
                textView.setVisibility(8);
            } else {
                textView.setText(charSequence);
                textView.setVisibility(0);
                if (this.F) {
                    textView.setSingleLine(this.G);
                }
            }
        }
        TextView textView2 = (TextView) f0Var.h(android.R.id.summary);
        if (textView2 != null) {
            CharSequence charSequenceL = l();
            if (TextUtils.isEmpty(charSequenceL)) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(charSequenceL);
                textView2.setVisibility(0);
            }
        }
        ImageView imageView = (ImageView) f0Var.h(android.R.id.icon);
        boolean z16 = this.H;
        if (imageView != null) {
            int i16 = this.f7432p;
            if (i16 != 0 || this.f7433q != null) {
                if (this.f7433q == null) {
                    Object obj = u3.j.f369215a;
                    this.f7433q = u3.e.b(this.f7423d, i16);
                }
                Drawable drawable = this.f7433q;
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                }
            }
            if (this.f7433q != null) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(z16 ? 4 : 8);
            }
        }
        View viewH = f0Var.h(R.id.h6w);
        if (viewH == null) {
            viewH = f0Var.h(android.R.id.icon_frame);
        }
        if (viewH != null) {
            if (this.f7433q != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewH, arrayList.toArray(), "androidx/preference/Preference", "onBindViewHolder", "(Landroidx/preference/PreferenceViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewH.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewH, "androidx/preference/Preference", "onBindViewHolder", "(Landroidx/preference/PreferenceViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                int i17 = z16 ? 4 : 8;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(i17));
                Collections.reverse(arrayList2);
                ie0.a.d(viewH, arrayList2.toArray(), "androidx/preference/Preference", "onBindViewHolder", "(Landroidx/preference/PreferenceViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewH.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewH, "androidx/preference/Preference", "onBindViewHolder", "(Landroidx/preference/PreferenceViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        if (this.I) {
            E(f0Var.itemView, m());
        } else {
            E(f0Var.itemView, true);
        }
        View view = f0Var.itemView;
        boolean z17 = this.f7439w;
        view.setFocusable(z17);
        f0Var.itemView.setClickable(z17);
        f0Var.f7489e = this.D;
        f0Var.f7490f = this.E;
    }

    public void s() {
    }

    public void t() {
        List list;
        c0 c0Var;
        PreferenceScreen preferenceScreen;
        String str = this.f7441y;
        if (str != null) {
            Preference preferenceJ = (TextUtils.isEmpty(str) || (c0Var = this.f7424e) == null || (preferenceScreen = c0Var.f7476g) == null) ? null : preferenceScreen.J(str);
            if (preferenceJ == null || (list = preferenceJ.M) == null) {
                return;
            }
            ((ArrayList) list).remove(this);
        }
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        CharSequence charSequence = this.f7430n;
        if (!TextUtils.isEmpty(charSequence)) {
            sb6.append(charSequence);
            sb6.append(' ');
        }
        CharSequence charSequenceL = l();
        if (!TextUtils.isEmpty(charSequenceL)) {
            sb6.append(charSequenceL);
            sb6.append(' ');
        }
        if (sb6.length() > 0) {
            sb6.setLength(sb6.length() - 1);
        }
        return sb6.toString();
    }

    public Object u(TypedArray typedArray, int i16) {
        return null;
    }

    public void w(h4.l lVar) {
    }

    public void x(Parcelable parcelable) {
        this.P = true;
        if (parcelable != AbsSavedState.EMPTY_STATE && parcelable != null) {
            throw new IllegalArgumentException("Wrong state class -- expecting Preference State");
        }
    }

    public Parcelable y() {
        this.P = true;
        return AbsSavedState.EMPTY_STATE;
    }

    public void z(Object obj) {
    }

    public Preference(Context context, AttributeSet attributeSet, int i16) {
        this(context, attributeSet, i16, 0);
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, w3.r.a(context, R.attr.hy, android.R.attr.preferenceStyle));
    }
}
