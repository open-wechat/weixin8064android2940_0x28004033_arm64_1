package androidx.preference;

import android.view.View;
import android.widget.AdapterView;

/* loaded from: classes12.dex */
public class f implements AdapterView.OnItemSelectedListener {

    /* renamed from: d */
    public final /* synthetic */ DropDownPreference f7487d;

    public f(DropDownPreference dropDownPreference) {
        this.f7487d = dropDownPreference;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView, View view, int i16, long j16) {
        if (i16 >= 0) {
            DropDownPreference dropDownPreference = this.f7487d;
            String string = dropDownPreference.Y[i16].toString();
            if (string.equals(dropDownPreference.Z) || !dropDownPreference.c(string)) {
                return;
            }
            dropDownPreference.L(string);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView) {
    }
}
