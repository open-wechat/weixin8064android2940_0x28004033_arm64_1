package vw4;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.ui.base.sortview.BaseSortView;

/* loaded from: classes7.dex */
public class h implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseSortView f387040d;

    public h(BaseSortView baseSortView) {
        this.f387040d = baseSortView;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        AdapterView.OnItemLongClickListener onItemLongClickListener = this.f387040d.f186278i;
        if (onItemLongClickListener != null) {
            return onItemLongClickListener.onItemLongClick(adapterView, view, i16, j16);
        }
        return false;
    }
}
