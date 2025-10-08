package androidx.preference;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import androidx.preference.Preference;

/* loaded from: classes12.dex */
public abstract class TwoStatePreference extends Preference {
    public CharSequence R;
    public CharSequence S;
    public boolean T;
    public boolean U;
    public boolean V;

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new m0();

        /* renamed from: d, reason: collision with root package name */
        public boolean f7466d;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f7466d = parcel.readInt() == 1;
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            super.writeToParcel(parcel, i16);
            parcel.writeInt(this.f7466d ? 1 : 0);
        }
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16, 0);
    }

    @Override // androidx.preference.Preference
    public boolean H() {
        return (this.V ? this.T : !this.T) || super.H();
    }

    public void J(boolean z16) {
        boolean z17 = this.T != z16;
        if (z17 || !this.U) {
            this.T = z16;
            this.U = true;
            if (I()) {
                boolean z18 = !z16;
                boolean zI = I();
                String str = this.f7434r;
                if (zI) {
                    k();
                    z18 = this.f7424e.b().getBoolean(str, z18);
                }
                if (z16 != z18) {
                    k();
                    SharedPreferences.Editor editorA = this.f7424e.a();
                    editorA.putBoolean(str, z16);
                    if (!this.f7424e.f7474e) {
                        editorA.apply();
                    }
                }
            }
            if (z17) {
                o(H());
                n();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void L(android.view.View r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof android.widget.TextView
            if (r0 != 0) goto L5
            return
        L5:
            android.widget.TextView r5 = (android.widget.TextView) r5
            boolean r0 = r4.T
            r1 = 0
            if (r0 == 0) goto L1b
            java.lang.CharSequence r0 = r4.R
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L1b
            java.lang.CharSequence r0 = r4.R
            r5.setText(r0)
        L19:
            r0 = r1
            goto L2e
        L1b:
            boolean r0 = r4.T
            if (r0 != 0) goto L2d
            java.lang.CharSequence r0 = r4.S
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L2d
            java.lang.CharSequence r0 = r4.S
            r5.setText(r0)
            goto L19
        L2d:
            r0 = 1
        L2e:
            if (r0 == 0) goto L3c
            java.lang.CharSequence r2 = r4.f7431o
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L3c
            r5.setText(r2)
            r0 = r1
        L3c:
            if (r0 != 0) goto L3f
            goto L41
        L3f:
            r1 = 8
        L41:
            int r0 = r5.getVisibility()
            if (r1 == r0) goto L4a
            r5.setVisibility(r1)
        L4a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.preference.TwoStatePreference.L(android.view.View):void");
    }

    @Override // androidx.preference.Preference
    public void s() {
        boolean z16 = !this.T;
        if (c(Boolean.valueOf(z16))) {
            J(z16);
        }
    }

    @Override // androidx.preference.Preference
    public Object u(TypedArray typedArray, int i16) {
        return Boolean.valueOf(typedArray.getBoolean(i16, false));
    }

    @Override // androidx.preference.Preference
    public void x(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(SavedState.class)) {
            super.x(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.x(savedState.getSuperState());
        J(savedState.f7466d);
    }

    @Override // androidx.preference.Preference
    public Parcelable y() {
        this.P = true;
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.f7440x) {
            return absSavedState;
        }
        SavedState savedState = new SavedState(absSavedState);
        savedState.f7466d = this.T;
        return savedState;
    }

    @Override // androidx.preference.Preference
    public void z(Object obj) {
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (I()) {
            k();
            zBooleanValue = this.f7424e.b().getBoolean(this.f7434r, zBooleanValue);
        }
        J(zBooleanValue);
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
