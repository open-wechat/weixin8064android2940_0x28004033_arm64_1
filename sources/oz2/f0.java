package oz2;

import android.widget.ListView;
import com.tencent.mm.plugin.label.ui.ContactEditLabel;
import java.util.HashMap;
import tw4.o9;

/* loaded from: classes7.dex */
public final class f0 implements o9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactEditLabel f323305d;

    public f0(ContactEditLabel contactEditLabel) {
        this.f323305d = contactEditLabel;
    }

    @Override // tw4.o9
    public void Q0(String str) {
        int iIntValue;
        ContactEditLabel contactEditLabel = this.f323305d;
        y yVar = contactEditLabel.B;
        if (yVar == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        HashMap map = yVar.f323478o;
        if (map.get(str) == null) {
            iIntValue = -1;
        } else {
            Object obj = map.get(str);
            kotlin.jvm.internal.o.d(obj);
            iIntValue = ((Number) obj).intValue();
        }
        if (iIntValue != -1) {
            ListView listView = contactEditLabel.A;
            if (listView != null) {
                listView.setSelection(iIntValue);
            } else {
                kotlin.jvm.internal.o.o("listView");
                throw null;
            }
        }
    }
}
