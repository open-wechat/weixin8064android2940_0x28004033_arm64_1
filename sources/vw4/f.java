package vw4;

import android.database.DataSetObserver;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.ui.base.BrandServiceSortView;
import com.tencent.mm.ui.base.sortview.BaseSortView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class f extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseSortView f387038a;

    public f(BaseSortView baseSortView) {
        this.f387038a = baseSortView;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        BaseSortView baseSortView = this.f387038a;
        j jVar = baseSortView.f186284r;
        if (jVar != null) {
            List list = baseSortView.f186276g.f387044d;
            BrandServiceSortView brandServiceSortView = (BrandServiceSortView) jVar;
            TextView textView = brandServiceSortView.H;
            if (textView == null || list == null) {
                return;
            }
            if (brandServiceSortView.f88614u == 1) {
                textView.setText(brandServiceSortView.getContext().getString(R.string.mdg, Integer.valueOf(((ArrayList) list).size())));
            } else {
                textView.setText(brandServiceSortView.getContext().getString(R.string.f46755ap2, Integer.valueOf(((ArrayList) list).size())));
            }
        }
    }
}
