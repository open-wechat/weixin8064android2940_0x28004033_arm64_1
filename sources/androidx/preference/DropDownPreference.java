package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class DropDownPreference extends ListPreference {

    /* renamed from: l1, reason: collision with root package name */
    public final ArrayAdapter f7404l1;

    /* renamed from: p1, reason: collision with root package name */
    public Spinner f7405p1;

    /* renamed from: q1, reason: collision with root package name */
    public final AdapterView.OnItemSelectedListener f7406q1;

    /* renamed from: y0, reason: collision with root package name */
    public final Context f7407y0;

    public DropDownPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.e_);
    }

    @Override // androidx.preference.Preference
    public void n() {
        super.n();
        this.f7404l1.notifyDataSetChanged();
    }

    @Override // androidx.preference.Preference
    public void r(f0 f0Var) {
        CharSequence[] charSequenceArr;
        Spinner spinner = (Spinner) f0Var.itemView.findViewById(R.id.f43291nf4);
        this.f7405p1 = spinner;
        spinner.setAdapter((SpinnerAdapter) this.f7404l1);
        this.f7405p1.setOnItemSelectedListener(this.f7406q1);
        Spinner spinner2 = this.f7405p1;
        String str = this.Z;
        int i16 = -1;
        if (str != null && (charSequenceArr = this.Y) != null) {
            int length = charSequenceArr.length - 1;
            while (true) {
                if (length < 0) {
                    break;
                }
                if (charSequenceArr[length].equals(str)) {
                    i16 = length;
                    break;
                }
                length--;
            }
        }
        spinner2.setSelection(i16);
        super.r(f0Var);
    }

    @Override // androidx.preference.DialogPreference, androidx.preference.Preference
    public void s() {
        this.f7405p1.performClick();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DropDownPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16, 0);
        this.f7406q1 = new f(this);
        this.f7407y0 = context;
        ArrayAdapter arrayAdapter = new ArrayAdapter(context, android.R.layout.simple_spinner_dropdown_item);
        this.f7404l1 = arrayAdapter;
        arrayAdapter.clear();
        CharSequence[] charSequenceArr = this.X;
        if (charSequenceArr != null) {
            for (CharSequence charSequence : charSequenceArr) {
                arrayAdapter.add(charSequence.toString());
            }
        }
    }
}
