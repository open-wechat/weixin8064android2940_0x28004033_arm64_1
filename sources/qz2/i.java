package qz2;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.h3;
import com.tencent.mm.storage.l3;
import d05.z;
import java.util.ArrayList;
import java.util.Iterator;
import wk5.n0;

/* loaded from: classes.dex */
public final class i implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f341201d;

    public i(k kVar) {
        this.f341201d = kVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String string;
        ArrayList arrayListI2;
        if (editable == null || (string = editable.toString()) == null) {
            string = "";
        }
        k kVar = this.f341201d;
        kVar.getClass();
        ArrayList arrayList = new ArrayList();
        if (!n0.K(string)) {
            l3 l3VarAa = kz2.r.aa();
            if (l3VarAa != null && (arrayListI2 = l3VarAa.i2(string)) != null) {
                Iterator it = arrayListI2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((h3) it.next()).field_labelName);
                }
            }
            m2.j(d05.o.TAG, "searchResultStrList: " + arrayList.size(), null);
        }
        for (Class cls : k.f341203p) {
            AppCompatActivity activity = kVar.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((c) z.f207384a.a(activity).a(cls)).G3(string, n0.K(string) ? null : arrayList);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
