package com.tencent.mm.plugin.address.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes13.dex */
public class c0 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final Context f70154d;

    /* renamed from: e, reason: collision with root package name */
    public List f70155e = new ArrayList();

    public c0(InvoiceListUI invoiceListUI, Context context) {
        this.f70154d = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f70155e.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (ry2.b) this.f70155e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View viewInflate;
        b0 b0Var = new b0(this);
        if (view == null) {
            viewInflate = View.inflate(this.f70154d, R.layout.d4z, null);
            b0Var.f70145a = (TextView) viewInflate.findViewById(R.id.f39481mn);
            b0Var.f70146b = (TextView) viewInflate.findViewById(R.id.f39488mv);
            View viewFindViewById = viewInflate.findViewById(R.id.ptv);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/address/ui/InvoiceListUI$InvoicesAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/address/ui/InvoiceListUI$InvoicesAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById2 = viewInflate.findViewById(R.id.sb9);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/address/ui/InvoiceListUI$InvoicesAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/address/ui/InvoiceListUI$InvoicesAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewInflate.setTag(b0Var);
        } else {
            b0Var = (b0) view.getTag();
            viewInflate = view;
        }
        ry2.b bVar = (ry2.b) this.f70155e.get(i16);
        String str = bVar.f350664e;
        if (str == null || !str.equals("0")) {
            String str2 = bVar.f350664e;
            if (str2 != null && str2.equals("1")) {
                b0Var.f70145a.setText(R.string.g2t);
                b0Var.f70146b.setText(bVar.f350666g);
            }
        } else {
            b0Var.f70145a.setText(R.string.g2p);
            b0Var.f70146b.setText(bVar.f350665f);
        }
        return viewInflate;
    }
}
