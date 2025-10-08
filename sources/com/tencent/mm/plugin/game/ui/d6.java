package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class d6 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final Context f132925d;

    /* renamed from: e, reason: collision with root package name */
    public String f132926e = "";

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f132927f = new LinkedList();

    public d6(Context context) {
        this.f132925d = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f132927f.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (b6) this.f132927f.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
        c6 c6Var;
        b6 b6Var = (b6) this.f132927f.get(i16);
        Context context = this.f132925d;
        if (view == null) {
            view = View.inflate(context, R.layout.bhp, null);
            c6Var = new c6(null);
            TextView textView = (TextView) view.findViewById(R.id.gon);
            c6Var.f132644a = textView;
            c6Var.f132645b = (ViewGroup) textView.getParent();
            c6Var.f132646c = (TextView) view.findViewById(R.id.gom);
            c6Var.f132647d = (TextView) view.findViewById(R.id.gok);
            c6Var.f132648e = (ViewGroup) c6Var.f132646c.getParent();
            TextView textView2 = (TextView) view.findViewById(R.id.gol);
            c6Var.f132649f = textView2;
            c6Var.f132650g = (ViewGroup) textView2.getParent().getParent();
            view.setTag(c6Var);
        } else {
            c6Var = (c6) view.getTag();
        }
        int i17 = b6Var.f132624a;
        if (i17 == 1) {
            c6Var.f132645b.setVisibility(0);
            c6Var.f132648e.setVisibility(8);
            c6Var.f132650g.setVisibility(8);
            c6Var.f132645b.setOnClickListener(null);
            c6Var.f132644a.setText(b6Var.f132625b);
        } else if (i17 == 2) {
            c6Var.f132645b.setVisibility(8);
            c6Var.f132648e.setVisibility(0);
            c6Var.f132650g.setVisibility(8);
            c6Var.f132646c.setText(b6Var.f132625b);
            c6Var.f132647d.setText(b6Var.f132627d);
        } else if (i17 == 3) {
            c6Var.f132645b.setVisibility(8);
            c6Var.f132648e.setVisibility(8);
            c6Var.f132650g.setVisibility(0);
            c6Var.f132649f.setTextColor(context.getResources().getColor(R.color.a0c));
            int color = context.getResources().getColor(R.color.f36032sq);
            int iIndexOf = b6Var.f132625b.indexOf(this.f132926e);
            if (iIndexOf >= 0) {
                SpannableString spannableString = new SpannableString(b6Var.f132625b);
                spannableString.setSpan(new ForegroundColorSpan(color), iIndexOf, this.f132926e.length() + iIndexOf, 33);
                c6Var.f132649f.setText(spannableString);
            } else {
                c6Var.f132649f.setText(b6Var.f132625b);
            }
        }
        return view;
    }
}
