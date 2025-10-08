package kb3;

import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.widget.MvFrameListView;
import com.tencent.mm.plugin.mv.ui.widget.RangeSliderView;

/* loaded from: classes10.dex */
public final class n extends h3 {

    /* renamed from: d */
    public final MvFrameListView f288232d;

    /* renamed from: e */
    public final RangeSliderView f288233e;

    /* renamed from: f */
    public final View f288234f;

    /* renamed from: g */
    public final /* synthetic */ o f288235g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f288235g = oVar;
        View viewFindViewById = itemView.findViewById(R.id.gdt);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f288232d = (MvFrameListView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.n06);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f288233e = (RangeSliderView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.at8);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f288234f = viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.cqy);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
    }

    public final int h() {
        int adapterPosition = getAdapterPosition();
        this.f288235g.getClass();
        return adapterPosition - 1;
    }
}
