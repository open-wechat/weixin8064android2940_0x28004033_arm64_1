package wd3;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckedTextView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.order.ui.MallOrderDetailInfoUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class i extends BaseAdapter {

    /* renamed from: d */
    public final /* synthetic */ MallOrderDetailInfoUI f391224d;

    public i(MallOrderDetailInfoUI mallOrderDetailInfoUI, a aVar) {
        this.f391224d = mallOrderDetailInfoUI;
    }

    @Override // android.widget.Adapter
    /* renamed from: a */
    public ud3.b getItem(int i16) {
        return (ud3.b) ((ArrayList) this.f391224d.f144027f).get(i16);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((ArrayList) this.f391224d.f144027f).size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        return getItem(i16).f372415e;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        j jVar;
        ud3.b item = getItem(i16);
        int i17 = item.f372415e;
        MallOrderDetailInfoUI mallOrderDetailInfoUI = this.f391224d;
        if (i17 == 1) {
            View viewInflate = View.inflate(mallOrderDetailInfoUI, R.layout.bwa, null);
            View viewFindViewById = viewInflate.findViewById(R.id.kkj);
            mallOrderDetailInfoUI.f144043y = (CheckedTextView) viewInflate.findViewById(R.id.kkm);
            mallOrderDetailInfoUI.f144044z = (CheckedTextView) viewInflate.findViewById(R.id.kki);
            mallOrderDetailInfoUI.f144043y.setOnClickListener(mallOrderDetailInfoUI.B);
            mallOrderDetailInfoUI.f144044z.setOnClickListener(mallOrderDetailInfoUI.B);
            int i18 = i16 + 1;
            if (i18 < getCount()) {
                mallOrderDetailInfoUI.P6(viewFindViewById, getItem(i18));
            }
            return viewInflate;
        }
        if (i17 == 2) {
            View viewInflate2 = View.inflate(mallOrderDetailInfoUI, R.layout.bw_, null);
            TextView textView = (TextView) viewInflate2.findViewById(R.id.kki);
            View viewFindViewById2 = viewInflate2.findViewById(R.id.kkj);
            if (x8.O(item.f372412b, 0) >= 0) {
                textView.setText(R.string.grc);
                textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.raw.mall_order_detail_good, 0);
            } else {
                textView.setText(R.string.grb);
                textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.raw.mall_order_detail_bad, 0);
            }
            int i19 = i16 + 1;
            if (i19 < getCount()) {
                mallOrderDetailInfoUI.P6(viewFindViewById2, getItem(i19));
            }
            return viewInflate2;
        }
        if (view == null) {
            view = View.inflate(mallOrderDetailInfoUI, R.layout.bw9, null);
            jVar = new j(mallOrderDetailInfoUI, null);
            jVar.f391225a = (TextView) view.findViewById(R.id.kko);
            jVar.f391226b = (TextView) view.findViewById(R.id.kkn);
            jVar.f391227c = (TextView) view.findViewById(R.id.kkl);
            jVar.f391228d = view.findViewById(R.id.kkj);
            view.setTag(jVar);
        } else {
            jVar = (j) view.getTag();
        }
        jVar.f391225a.setText(item.f372411a);
        if (TextUtils.isEmpty(item.f372412b)) {
            jVar.f391226b.setVisibility(4);
        } else {
            jVar.f391226b.setVisibility(0);
            jVar.f391226b.setText(item.f372412b);
        }
        if (item.f372414d) {
            jVar.f391227c.setVisibility(0);
        } else {
            jVar.f391227c.setVisibility(8);
        }
        int i26 = i16 + 1;
        if (i26 < getCount()) {
            mallOrderDetailInfoUI.P6(jVar.f391228d, getItem(i26));
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 3;
    }
}
