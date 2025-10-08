package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import androidx.preference.Preference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public abstract class PreferenceGroup extends Preference {
    public final List R;
    public boolean S;
    public int T;
    public boolean U;
    public int V;
    public final t0.n W;

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i16, int i17) {
        super(context, attributeSet, i16, i17);
        this.S = true;
        this.T = 0;
        this.U = false;
        this.V = Integer.MAX_VALUE;
        this.W = new t0.n();
        new Handler();
        this.R = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g0.f7498h, i16, i17);
        this.S = typedArrayObtainStyledAttributes.getBoolean(2, typedArrayObtainStyledAttributes.getBoolean(2, true));
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            int i18 = typedArrayObtainStyledAttributes.getInt(1, typedArrayObtainStyledAttributes.getInt(1, Integer.MAX_VALUE));
            if (i18 != Integer.MAX_VALUE) {
                TextUtils.isEmpty(this.f7434r);
            }
            this.V = i18;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public Preference J(CharSequence charSequence) {
        Preference preferenceJ;
        if (TextUtils.equals(this.f7434r, charSequence)) {
            return this;
        }
        int iM = M();
        for (int i16 = 0; i16 < iM; i16++) {
            Preference preferenceL = L(i16);
            String str = preferenceL.f7434r;
            if (str != null && str.equals(charSequence)) {
                return preferenceL;
            }
            if ((preferenceL instanceof PreferenceGroup) && (preferenceJ = ((PreferenceGroup) preferenceL).J(charSequence)) != null) {
                return preferenceJ;
            }
        }
        return null;
    }

    public Preference L(int i16) {
        return (Preference) ((ArrayList) this.R).get(i16);
    }

    public int M() {
        return ((ArrayList) this.R).size();
    }

    @Override // androidx.preference.Preference
    public void d(Bundle bundle) {
        super.d(bundle);
        int iM = M();
        for (int i16 = 0; i16 < iM; i16++) {
            L(i16).d(bundle);
        }
    }

    @Override // androidx.preference.Preference
    public void e(Bundle bundle) {
        super.e(bundle);
        int iM = M();
        for (int i16 = 0; i16 < iM; i16++) {
            L(i16).e(bundle);
        }
    }

    @Override // androidx.preference.Preference
    public void o(boolean z16) {
        super.o(z16);
        int iM = M();
        for (int i16 = 0; i16 < iM; i16++) {
            Preference preferenceL = L(i16);
            if (preferenceL.B == z16) {
                preferenceL.B = !z16;
                preferenceL.o(preferenceL.H());
                preferenceL.n();
            }
        }
    }

    @Override // androidx.preference.Preference
    public void p() {
        super.p();
        this.U = true;
        int iM = M();
        for (int i16 = 0; i16 < iM; i16++) {
            L(i16).p();
        }
    }

    @Override // androidx.preference.Preference
    public void t() {
        super.t();
        this.U = false;
        int iM = M();
        for (int i16 = 0; i16 < iM; i16++) {
            L(i16).t();
        }
    }

    @Override // androidx.preference.Preference
    public void x(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(SavedState.class)) {
            super.x(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.V = savedState.f7460d;
        super.x(savedState.getSuperState());
    }

    @Override // androidx.preference.Preference
    public Parcelable y() {
        this.P = true;
        return new SavedState(AbsSavedState.EMPTY_STATE, this.V);
    }

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new u();

        /* renamed from: d, reason: collision with root package name */
        public final int f7460d;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f7460d = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            super.writeToParcel(parcel, i16);
            parcel.writeInt(this.f7460d);
        }

        public SavedState(Parcelable parcelable, int i16) {
            super(parcelable);
            this.f7460d = i16;
        }
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i16) {
        this(context, attributeSet, i16, 0);
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
