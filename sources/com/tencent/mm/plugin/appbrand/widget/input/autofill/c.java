package com.tencent.mm.plugin.appbrand.widget.input.autofill;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Filter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes12.dex */
public final class c extends ArrayAdapter implements c0 {

    /* renamed from: d, reason: collision with root package name */
    public final LayoutInflater f86057d;

    /* renamed from: e, reason: collision with root package name */
    public k f86058e;

    /* renamed from: f, reason: collision with root package name */
    public e0 f86059f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f86060g;

    public c(Context context, List list) {
        super(context, R.layout.f44145fe, list);
        this.f86060g = false;
        this.f86057d = LayoutInflater.from(context);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Filterable
    public Filter getFilter() {
        return super.getFilter();
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f86057d.inflate(R.layout.f44145fe, viewGroup, false);
        }
        b bVar = (b) view.getTag();
        if (bVar == null) {
            bVar = new b(this, view);
            view.setTag(bVar);
        }
        ge1.b bVar2 = (ge1.b) getItem(i16);
        bVar.f86052i = bVar2;
        bVar.f86048e.setText(bVar2.f237691b);
        String str = bVar2.f237692c;
        TextView textView = bVar.f86049f;
        textView.setText(str);
        textView.setVisibility(x8.K0(bVar2.f237692c) ? 8 : 0);
        View view2 = bVar.f86051h;
        int i17 = i16 != getCount() + (-1) ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/input/autofill/AutoFillAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/appbrand/widget/input/autofill/AutoFillAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return view;
    }

    @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
    }
}
