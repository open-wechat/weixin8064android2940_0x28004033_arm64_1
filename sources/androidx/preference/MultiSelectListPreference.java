package androidx.preference;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import androidx.preference.Preference;
import androidx.preference.internal.AbstractMultiSelectListPreference;
import com.tencent.mm.R;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes12.dex */
public class MultiSelectListPreference extends AbstractMultiSelectListPreference {
    public final CharSequence[] X;
    public final CharSequence[] Y;
    public final Set Z;

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new j();

        /* renamed from: d, reason: collision with root package name */
        public Set f7417d;

        public SavedState(Parcel parcel) {
            super(parcel);
            int i16 = parcel.readInt();
            this.f7417d = new HashSet();
            String[] strArr = new String[i16];
            parcel.readStringArray(strArr);
            Collections.addAll(this.f7417d, strArr);
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            super.writeToParcel(parcel, i16);
            parcel.writeInt(this.f7417d.size());
            Set set = this.f7417d;
            parcel.writeStringArray((String[]) set.toArray(new String[set.size()]));
        }
    }

    public MultiSelectListPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16, 0);
        this.Z = new HashSet();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g0.f7495e, i16, 0);
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(2);
        this.X = textArray == null ? typedArrayObtainStyledAttributes.getTextArray(0) : textArray;
        CharSequence[] textArray2 = typedArrayObtainStyledAttributes.getTextArray(3);
        this.Y = textArray2 == null ? typedArrayObtainStyledAttributes.getTextArray(1) : textArray2;
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.internal.AbstractMultiSelectListPreference
    public CharSequence[] J() {
        return this.X;
    }

    @Override // androidx.preference.internal.AbstractMultiSelectListPreference
    public CharSequence[] L() {
        return this.Y;
    }

    @Override // androidx.preference.internal.AbstractMultiSelectListPreference
    public Set M() {
        return this.Z;
    }

    @Override // androidx.preference.internal.AbstractMultiSelectListPreference
    public void O(Set set) {
        Set set2 = this.Z;
        ((HashSet) set2).clear();
        set2.addAll(set);
        if (I()) {
            boolean zI = I();
            String str = this.f7434r;
            Set<String> stringSet = null;
            if (zI) {
                k();
                stringSet = this.f7424e.b().getStringSet(str, null);
            }
            if (set.equals(stringSet)) {
                return;
            }
            k();
            SharedPreferences.Editor editorA = this.f7424e.a();
            editorA.putStringSet(str, set);
            if (!this.f7424e.f7474e) {
                editorA.apply();
            }
        }
    }

    @Override // androidx.preference.Preference
    public Object u(TypedArray typedArray, int i16) {
        CharSequence[] textArray = typedArray.getTextArray(i16);
        HashSet hashSet = new HashSet();
        for (CharSequence charSequence : textArray) {
            hashSet.add(charSequence.toString());
        }
        return hashSet;
    }

    @Override // androidx.preference.Preference
    public void x(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(SavedState.class)) {
            super.x(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.x(savedState.getSuperState());
        O(savedState.f7417d);
    }

    @Override // androidx.preference.Preference
    public Parcelable y() {
        this.P = true;
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.f7440x) {
            return absSavedState;
        }
        SavedState savedState = new SavedState(absSavedState);
        savedState.f7417d = this.Z;
        return savedState;
    }

    @Override // androidx.preference.Preference
    public void z(Object obj) {
        Set<String> stringSet = (Set) obj;
        if (I()) {
            k();
            stringSet = this.f7424e.b().getStringSet(this.f7434r, stringSet);
        }
        O(stringSet);
    }

    public MultiSelectListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, w3.r.a(context, R.attr.f35063dy, android.R.attr.dialogPreferenceStyle));
    }
}
