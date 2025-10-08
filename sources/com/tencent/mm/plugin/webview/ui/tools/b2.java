package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import java.util.LinkedList;
import wq4.yl4;

/* loaded from: classes6.dex */
public final class b2 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f173883d;

    /* renamed from: e, reason: collision with root package name */
    public final LayoutInflater f173884e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f173885f;

    public b2(Context context, LinkedList linkedList) {
        this.f173884e = LayoutInflater.from(context);
        this.f173883d = linkedList;
        this.f173885f = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        LinkedList linkedList = this.f173883d;
        if (linkedList == null) {
            return 0;
        }
        return linkedList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        if (i16 >= 0) {
            LinkedList linkedList = this.f173883d;
            if (i16 < linkedList.size()) {
                return (yl4) linkedList.get(i16);
            }
        }
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        a2 a2Var;
        View viewInflate = null;
        LinkedList linkedList = this.f173883d;
        if (linkedList != null && linkedList.size() > 0) {
            yl4 yl4Var = (i16 < 0 || i16 >= linkedList.size()) ? null : (yl4) linkedList.get(i16);
            if (yl4Var == null) {
                return view;
            }
            if (view == null) {
                a2Var = new a2(null);
                viewInflate = this.f173884e.inflate(R.layout.cik, (ViewGroup) null, false);
                a2Var.f173828a = (ImageView) viewInflate.findViewById(R.id.f39817w2);
                a2Var.f173829b = (TextView) viewInflate.findViewById(R.id.f39815w0);
                viewInflate.setTag(a2Var);
            } else {
                viewInflate = view;
                a2Var = (a2) view.getTag();
            }
            int i17 = yl4Var.f415318f;
            if (i17 == 1) {
                a2Var.f173828a.setImageResource(R.drawable.f38063or);
            } else if (i17 == 3) {
                a2Var.f173828a.setImageResource(oj.C() ? R.raw.checkbox_selected_grey_dark_small : R.raw.checkbox_selected_grey_small);
            } else {
                a2Var.f173828a.setImageResource(R.raw.checkbox_selected_small);
            }
            a2Var.f173829b.setText(yl4Var.f415317e);
            ImageView imageView = a2Var.f173828a;
            imageView.setOnClickListener(new z1(this, yl4Var, imageView));
        }
        return viewInflate;
    }
}
