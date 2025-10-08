package androidx.preference;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.preference.Preference;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class SeekBarPreference extends Preference {
    public int R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public SeekBar W;
    public TextView X;
    public final boolean Y;
    public final boolean Z;

    /* renamed from: p0, reason: collision with root package name */
    public final SeekBar.OnSeekBarChangeListener f7461p0;

    /* renamed from: x0, reason: collision with root package name */
    public final View.OnKeyListener f7462x0;

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new j0();

        /* renamed from: d, reason: collision with root package name */
        public int f7463d;

        /* renamed from: e, reason: collision with root package name */
        public int f7464e;

        /* renamed from: f, reason: collision with root package name */
        public int f7465f;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f7463d = parcel.readInt();
            this.f7464e = parcel.readInt();
            this.f7465f = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            super.writeToParcel(parcel, i16);
            parcel.writeInt(this.f7463d);
            parcel.writeInt(this.f7464e);
            parcel.writeInt(this.f7465f);
        }
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16, 0);
        this.f7461p0 = new h0(this);
        this.f7462x0 = new i0(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g0.f7500j, i16, 0);
        this.S = typedArrayObtainStyledAttributes.getInt(3, 0);
        int i17 = typedArrayObtainStyledAttributes.getInt(1, 100);
        int i18 = this.S;
        i17 = i17 < i18 ? i18 : i17;
        if (i17 != this.T) {
            this.T = i17;
            n();
        }
        int i19 = typedArrayObtainStyledAttributes.getInt(4, 0);
        if (i19 != this.U) {
            this.U = Math.min(this.T - this.S, Math.abs(i19));
            n();
        }
        this.Y = typedArrayObtainStyledAttributes.getBoolean(2, true);
        this.Z = typedArrayObtainStyledAttributes.getBoolean(5, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void J(int i16, boolean z16) {
        int i17 = this.S;
        if (i16 < i17) {
            i16 = i17;
        }
        int i18 = this.T;
        if (i16 > i18) {
            i16 = i18;
        }
        if (i16 != this.R) {
            this.R = i16;
            TextView textView = this.X;
            if (textView != null) {
                textView.setText(String.valueOf(i16));
            }
            if (I()) {
                int i19 = ~i16;
                boolean zI = I();
                String str = this.f7434r;
                if (zI) {
                    k();
                    i19 = this.f7424e.b().getInt(str, i19);
                }
                if (i16 != i19) {
                    k();
                    SharedPreferences.Editor editorA = this.f7424e.a();
                    editorA.putInt(str, i16);
                    if (!this.f7424e.f7474e) {
                        editorA.apply();
                    }
                }
            }
            if (z16) {
                n();
            }
        }
    }

    public void L(SeekBar seekBar) {
        int progress = this.S + seekBar.getProgress();
        if (progress != this.R) {
            if (c(Integer.valueOf(progress))) {
                J(progress, false);
            } else {
                seekBar.setProgress(this.R - this.S);
            }
        }
    }

    @Override // androidx.preference.Preference
    public void r(f0 f0Var) {
        super.r(f0Var);
        f0Var.itemView.setOnKeyListener(this.f7462x0);
        this.W = (SeekBar) f0Var.h(R.id.mhp);
        TextView textView = (TextView) f0Var.h(R.id.mhr);
        this.X = textView;
        if (this.Z) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
            this.X = null;
        }
        SeekBar seekBar = this.W;
        if (seekBar == null) {
            return;
        }
        seekBar.setOnSeekBarChangeListener(this.f7461p0);
        this.W.setMax(this.T - this.S);
        int i16 = this.U;
        if (i16 != 0) {
            this.W.setKeyProgressIncrement(i16);
        } else {
            this.U = this.W.getKeyProgressIncrement();
        }
        this.W.setProgress(this.R - this.S);
        TextView textView2 = this.X;
        if (textView2 != null) {
            textView2.setText(String.valueOf(this.R));
        }
        this.W.setEnabled(m());
    }

    @Override // androidx.preference.Preference
    public Object u(TypedArray typedArray, int i16) {
        return Integer.valueOf(typedArray.getInt(i16, 0));
    }

    @Override // androidx.preference.Preference
    public void x(Parcelable parcelable) {
        if (!parcelable.getClass().equals(SavedState.class)) {
            super.x(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.x(savedState.getSuperState());
        this.R = savedState.f7463d;
        this.S = savedState.f7464e;
        this.T = savedState.f7465f;
        n();
    }

    @Override // androidx.preference.Preference
    public Parcelable y() {
        this.P = true;
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.f7440x) {
            return absSavedState;
        }
        SavedState savedState = new SavedState(absSavedState);
        savedState.f7463d = this.R;
        savedState.f7464e = this.S;
        savedState.f7465f = this.T;
        return savedState;
    }

    @Override // androidx.preference.Preference
    public void z(Object obj) {
        if (obj == null) {
            obj = 0;
        }
        int iIntValue = ((Integer) obj).intValue();
        if (I()) {
            k();
            iIntValue = this.f7424e.b().getInt(this.f7434r, iIntValue);
        }
        J(iIntValue, true);
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.if_res_0x7f0404dc);
    }
}
