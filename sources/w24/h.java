package w24;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.subapp.ui.openapi.AppPreference;

/* loaded from: classes9.dex */
public class h implements AdapterView.OnItemLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppPreference f388650d;

    public h(AppPreference appPreference) {
        this.f388650d = appPreference;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        e eVar = this.f388650d.L;
        if (eVar != null) {
            eVar.f388646e = !eVar.f388646e;
            eVar.notifyDataSetChanged();
        }
        return true;
    }
}
