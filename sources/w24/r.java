package w24;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.subapp.ui.openapi.ServicePreference;

/* loaded from: classes7.dex */
public class r implements AdapterView.OnItemLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ ServicePreference f388665d;

    public r(ServicePreference servicePreference) {
        this.f388665d = servicePreference;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        l lVar = this.f388665d.L;
        if (lVar != null) {
            lVar.f388655e = !lVar.f388655e;
            lVar.notifyDataSetChanged();
        }
        return true;
    }
}
