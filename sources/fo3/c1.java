package fo3;

import com.tencent.mm.plugin.scanner.ui.widget.ScanProductListLayout;

/* loaded from: classes7.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanProductListLayout f232376d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(ScanProductListLayout scanProductListLayout) {
        super(1);
        this.f232376d = scanProductListLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        ScanProductListLayout scanProductListLayout = this.f232376d;
        if (iIntValue == 0) {
            x0 productListCallBack = scanProductListLayout.getProductListCallBack();
            if (productListCallBack != null) {
                ((o1) productListCallBack).a(6);
            }
        } else if (iIntValue == 1) {
            scanProductListLayout.setRecyclerViewMarginTop(scanProductListLayout.getCloseStateTopMargin() - 0);
            x0 productListCallBack2 = scanProductListLayout.getProductListCallBack();
            if (productListCallBack2 != null) {
                ((o1) productListCallBack2).a(0);
            }
        }
        return oh5.f0.f319900a;
    }
}
