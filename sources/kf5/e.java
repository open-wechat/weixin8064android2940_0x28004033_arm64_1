package kf5;

import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import com.tencent.mm.ui.kk;
import com.tencent.weui.base.preference.WeUIPreference;

/* loaded from: classes8.dex */
public class e implements AdapterView.OnItemLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ WeUIPreference f289128d;

    public e(WeUIPreference weUIPreference) {
        this.f289128d = weUIPreference;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        WeUIPreference weUIPreference = this.f289128d;
        if (i16 < weUIPreference.B.getHeaderViewsCount()) {
            return false;
        }
        int headerViewsCount = i16 - weUIPreference.B.getHeaderViewsCount();
        if (headerViewsCount >= weUIPreference.A.getCount()) {
            kk.b("MicroMsg.mmui.WeUIPreference", "itemlongclick, outofindex, %d, %d", Integer.valueOf(headerViewsCount), Integer.valueOf(weUIPreference.A.getCount()));
            return false;
        }
        g gVar = weUIPreference.A;
        ListView listView = weUIPreference.B;
        weUIPreference.getClass();
        return false;
    }
}
