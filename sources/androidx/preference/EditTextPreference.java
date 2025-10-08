package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import androidx.preference.Preference;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class EditTextPreference extends DialogPreference {
    public String X;

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new g();

        /* renamed from: d, reason: collision with root package name */
        public String f7408d;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f7408d = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            super.writeToParcel(parcel, i16);
            parcel.writeString(this.f7408d);
        }
    }

    public EditTextPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16, 0);
    }

    @Override // androidx.preference.Preference
    public boolean H() {
        return TextUtils.isEmpty(this.X) || super.H();
    }

    public void J(String str) {
        boolean zH = H();
        this.X = str;
        D(str);
        boolean zH2 = H();
        if (zH2 != zH) {
            o(zH2);
        }
    }

    @Override // androidx.preference.Preference
    public Object u(TypedArray typedArray, int i16) {
        return typedArray.getString(i16);
    }

    @Override // androidx.preference.Preference
    public void x(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(SavedState.class)) {
            super.x(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.x(savedState.getSuperState());
        J(savedState.f7408d);
    }

    @Override // androidx.preference.Preference
    public Parcelable y() {
        this.P = true;
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.f7440x) {
            return absSavedState;
        }
        SavedState savedState = new SavedState(absSavedState);
        savedState.f7408d = this.X;
        return savedState;
    }

    @Override // androidx.preference.Preference
    public void z(Object obj) {
        J(j((String) obj));
    }

    public EditTextPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, w3.r.a(context, R.attr.f35078ed, android.R.attr.editTextPreferenceStyle));
    }
}
