package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class x0 extends BaseAdapter {

    /* renamed from: d */
    public final Context f181500d;

    /* renamed from: e */
    public List f181501e;

    /* renamed from: f */
    public String f181502f;

    public x0(Context mContext) {
        kotlin.jvm.internal.o.g(mContext, "mContext");
        this.f181500d = mContext;
        this.f181502f = "";
        this.f181501e = new ArrayList();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f181501e.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (y0) this.f181501e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup parent) {
        w0 w0Var;
        View viewInflate;
        kotlin.jvm.internal.o.g(parent, "parent");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DropdownListAdapter", "duanyi test getView:" + i16, null);
        y0 y0Var = (y0) this.f181501e.get(i16);
        Context context = this.f181500d;
        if (view == null) {
            viewInflate = LayoutInflater.from(context).inflate(R.layout.a4s, parent, false);
            w0Var = new w0();
            w0Var.f181478a = (WeImageView) viewInflate.findViewById(R.id.hhr);
            w0Var.f181479b = (TextView) viewInflate.findViewById(R.id.hiq);
            w0Var.f181480c = (ImageView) viewInflate.findViewById(R.id.mkk);
            w0Var.f181481d = viewInflate.findViewById(R.id.hi_);
            viewInflate.setTag(w0Var);
        } else {
            Object tag = view.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.pluginsdk.ui.tools.DropdownListView.DropdownListAdapter.ViewHolder");
            w0Var = (w0) tag;
            viewInflate = view;
        }
        if (kotlin.jvm.internal.o.b(this.f181502f, y0Var.f181512a)) {
            ImageView imageView = w0Var.f181480c;
            kotlin.jvm.internal.o.d(imageView);
            imageView.setVisibility(0);
        } else {
            ImageView imageView2 = w0Var.f181480c;
            kotlin.jvm.internal.o.d(imageView2);
            imageView2.setVisibility(4);
        }
        if (i16 < getCount() - 1) {
            View view2 = w0Var.f181481d;
            kotlin.jvm.internal.o.d(view2);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/tools/DropdownListView$DropdownListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/pluginsdk/ui/tools/DropdownListView$DropdownListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view3 = w0Var.f181481d;
            kotlin.jvm.internal.o.d(view3);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/tools/DropdownListView$DropdownListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/pluginsdk/ui/tools/DropdownListView$DropdownListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        WeImageView weImageView = w0Var.f181478a;
        kotlin.jvm.internal.o.d(weImageView);
        weImageView.setImageDrawable(context.getResources().getDrawable(y0Var.f181513b));
        WeImageView weImageView2 = w0Var.f181478a;
        kotlin.jvm.internal.o.d(weImageView2);
        weImageView2.setIconColor(context.getResources().getColor(y0Var.f181514c));
        TextView textView = w0Var.f181479b;
        kotlin.jvm.internal.o.d(textView);
        textView.setVisibility(0);
        TextView textView2 = w0Var.f181479b;
        kotlin.jvm.internal.o.d(textView2);
        textView2.setText(y0Var.f181512a);
        return viewInflate;
    }
}
