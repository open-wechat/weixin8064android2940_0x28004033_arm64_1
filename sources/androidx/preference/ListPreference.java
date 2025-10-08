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
public class ListPreference extends DialogPreference {
    public final CharSequence[] X;
    public final CharSequence[] Y;
    public String Z;

    /* renamed from: p0, reason: collision with root package name */
    public String f7411p0;

    /* renamed from: x0, reason: collision with root package name */
    public boolean f7412x0;

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new h();

        /* renamed from: d, reason: collision with root package name */
        public String f7413d;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f7413d = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            super.writeToParcel(parcel, i16);
            parcel.writeString(this.f7413d);
        }
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i16, int i17) {
        super(context, attributeSet, i16, i17);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g0.f7494d, i16, i17);
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(2);
        this.X = textArray == null ? typedArrayObtainStyledAttributes.getTextArray(0) : textArray;
        CharSequence[] textArray2 = typedArrayObtainStyledAttributes.getTextArray(3);
        this.Y = textArray2 == null ? typedArrayObtainStyledAttributes.getTextArray(1) : textArray2;
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, g0.f7496f, i16, i17);
        this.f7411p0 = w3.r.h(typedArrayObtainStyledAttributes2, 32, 7);
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // androidx.preference.Preference
    public void F(CharSequence charSequence) {
        super.F(charSequence);
        if (charSequence == null && this.f7411p0 != null) {
            this.f7411p0 = null;
        } else {
            if (charSequence == null || charSequence.equals(this.f7411p0)) {
                return;
            }
            this.f7411p0 = charSequence.toString();
        }
    }

    public CharSequence J() {
        CharSequence[] charSequenceArr;
        CharSequence[] charSequenceArr2;
        String str = this.Z;
        int i16 = -1;
        if (str != null && (charSequenceArr2 = this.Y) != null) {
            int length = charSequenceArr2.length - 1;
            while (true) {
                if (length < 0) {
                    break;
                }
                if (charSequenceArr2[length].equals(str)) {
                    i16 = length;
                    break;
                }
                length--;
            }
        }
        if (i16 < 0 || (charSequenceArr = this.X) == null) {
            return null;
        }
        return charSequenceArr[i16];
    }

    public void L(String str) {
        boolean z16 = !TextUtils.equals(this.Z, str);
        if (z16 || !this.f7412x0) {
            this.Z = str;
            this.f7412x0 = true;
            D(str);
            if (z16) {
                n();
            }
        }
    }

    @Override // androidx.preference.Preference
    public CharSequence l() {
        CharSequence charSequenceJ = J();
        String str = this.f7411p0;
        if (str == null) {
            return this.f7431o;
        }
        Object[] objArr = new Object[1];
        if (charSequenceJ == null) {
            charSequenceJ = "";
        }
        objArr[0] = charSequenceJ;
        return String.format(str, objArr);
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
        L(savedState.f7413d);
    }

    @Override // androidx.preference.Preference
    public Parcelable y() {
        this.P = true;
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.f7440x) {
            return absSavedState;
        }
        SavedState savedState = new SavedState(absSavedState);
        savedState.f7413d = this.Z;
        return savedState;
    }

    @Override // androidx.preference.Preference
    public void z(Object obj) {
        L(j((String) obj));
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i16) {
        this(context, attributeSet, i16, 0);
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, w3.r.a(context, R.attr.f35063dy, android.R.attr.dialogPreferenceStyle));
    }
}
