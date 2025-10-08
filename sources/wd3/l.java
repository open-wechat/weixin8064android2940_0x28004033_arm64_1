package wd3;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.order.model.ProductSectionItem;
import com.tencent.mm.plugin.order.ui.MallOrderProductListUI;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;
import yy0.w0;

/* loaded from: classes10.dex */
public class l extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MallOrderProductListUI f391230d;

    public l(MallOrderProductListUI mallOrderProductListUI, k kVar) {
        this.f391230d = mallOrderProductListUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((ArrayList) this.f391230d.f144047g).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (ProductSectionItem) ((ArrayList) this.f391230d.f144047g).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        n nVar;
        MallOrderProductListUI mallOrderProductListUI = this.f391230d;
        if (view == null) {
            view = View.inflate(mallOrderProductListUI, R.layout.bws, null);
            nVar = new n(mallOrderProductListUI, null);
            nVar.f391233d = (ImageView) view.findViewById(R.id.hj7);
            nVar.f391235f = (TextView) view.findViewById(R.id.hj6);
            nVar.f391236g = (TextView) view.findViewById(R.id.f41831hj3);
            nVar.f391237h = (TextView) view.findViewById(R.id.hj8);
            nVar.f391238i = (TextView) view.findViewById(R.id.f41832hj4);
            nVar.f391239m = (TextView) view.findViewById(R.id.hj9);
            view.setTag(nVar);
        } else {
            nVar = (n) view.getTag();
        }
        ProductSectionItem productSectionItem = (ProductSectionItem) ((ArrayList) mallOrderProductListUI.f144047g).get(i16);
        String str = productSectionItem.f144008d;
        nVar.f391234e = str;
        if (TextUtils.isEmpty(str) || !r1.T(nVar.f391234e)) {
            nVar.f391233d.setImageResource(R.raw.mall_order_detail_frame);
        } else {
            s20.f fVar = (s20.f) n0.c(s20.f.class);
            yd3.c cVar = new yd3.c(nVar.f391234e);
            ((r20.e) fVar).getClass();
            nVar.f391233d.setImageBitmap(w0.d(cVar));
        }
        nVar.f391235f.setText(productSectionItem.f144009e);
        nVar.f391236g.setText(ProductSectionItem.Skus.a(productSectionItem.f144010f));
        nVar.f391237h.setText(productSectionItem.f144012h);
        nVar.f391238i.setText("+" + productSectionItem.f144011g);
        ((r20.e) ((s20.f) n0.c(s20.f.class))).aa(nVar);
        nVar.f391239m.setVisibility(8);
        return view;
    }
}
