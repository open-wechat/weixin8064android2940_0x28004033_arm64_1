package com.tencent.mm.plugin.card.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public class q4 extends BaseAdapter {

    /* renamed from: e, reason: collision with root package name */
    public final Context f89760e;

    /* renamed from: d, reason: collision with root package name */
    public final List f89759d = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public boolean f89761f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f89762g = false;

    public q4(Context context) {
        this.f89760e = context;
    }

    public final void a(View view, boolean z16, boolean z17) {
        Rect rect = new Rect();
        rect.left = view.getPaddingLeft();
        rect.right = view.getPaddingRight();
        rect.top = view.getPaddingTop();
        rect.bottom = view.getPaddingBottom();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        if (z16) {
            view.setBackgroundResource(R.drawable.f38748ap3);
        } else {
            view.setBackgroundResource(z17 ? R.drawable.c7y : R.drawable.bfj);
        }
        view.setLayoutParams(layoutParams);
        view.setPadding(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((ArrayList) this.f89759d).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (gm1.b) ((ArrayList) this.f89759d).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View viewInflate;
        p4 p4Var;
        List list = this.f89759d;
        gm1.b bVar = (gm1.b) ((ArrayList) list).get(i16);
        int i17 = bVar.f254380t;
        Context context = this.f89760e;
        if (i17 == 2) {
            View viewInflate2 = View.inflate(context, R.layout.f44379ow, null);
            TextView textView = (TextView) viewInflate2.findViewById(R.id.b8t);
            TextView textView2 = (TextView) viewInflate2.findViewById(R.id.b8s);
            LinearLayout linearLayout = (LinearLayout) viewInflate2.findViewById(R.id.mu7);
            if (this.f89762g) {
                viewInflate2.setBackgroundResource(R.drawable.f37920l8);
            }
            if (TextUtils.isEmpty(bVar.f254385y)) {
                linearLayout.setVisibility(8);
            } else {
                linearLayout.setTag(bVar.f254385y);
                linearLayout.setOnClickListener(new n4(this));
                ((ImageView) viewInflate2.findViewById(R.id.b8r)).setBackgroundColor(um1.a0.d(bVar.f254386z));
                linearLayout.setVisibility(0);
            }
            textView.setText(bVar.f410998d);
            textView2.setText(bVar.f410999e);
            return viewInflate2;
        }
        p4 p4Var2 = view != null ? (p4) view.getTag() : null;
        if (view == null || p4Var2 == null) {
            viewInflate = View.inflate(context, R.layout.f44380ox, null);
            p4Var = new p4(this, null);
            p4Var.f89738a = (TextView) viewInflate.findViewById(R.id.b8p);
            p4Var.f89739b = (TextView) viewInflate.findViewById(R.id.b8o);
            p4Var.f89740c = (TextView) viewInflate.findViewById(R.id.b8k);
            p4Var.f89741d = (ImageView) viewInflate.findViewById(R.id.b8m);
            p4Var.f89742e = viewInflate.findViewById(R.id.b8i);
            p4Var.f89743f = (CheckBox) viewInflate.findViewById(R.id.b8l);
            p4Var.f89744g = (WeImageView) viewInflate.findViewById(R.id.b8h);
            p4Var.f89745h = viewInflate.findViewById(R.id.b8q);
            if (this.f89762g) {
                viewInflate.findViewById(R.id.f40261ba5).setBackgroundResource(R.drawable.f37920l8);
                p4Var.f89744g.setIconColor(context.getResources().getColor(R.color.UN_BW_0_Alpha_0_3));
            }
            viewInflate.setTag(p4Var);
        } else {
            p4Var = p4Var2;
            viewInflate = view;
        }
        if (i16 == 0 && ((MMFragmentActivity) context).findViewById(R.id.b9m) == null) {
            View view2 = p4Var.f89745h;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/CellAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/card/ui/CellAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view3 = p4Var.f89745h;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/CellAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/card/ui/CellAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        p4Var.f89738a.setText(bVar.f410998d);
        if (bVar.f254382v) {
            p4Var.f89743f.setVisibility(0);
            p4Var.f89743f.setChecked(bVar.f254383w);
            p4Var.f89743f.setOnClickListener(new o4(this, bVar));
        } else {
            p4Var.f89743f.setVisibility(8);
        }
        if (TextUtils.isEmpty(bVar.f410999e)) {
            p4Var.f89739b.setVisibility(4);
        } else {
            p4Var.f89739b.setVisibility(0);
            p4Var.f89739b.setText(bVar.f410999e);
        }
        boolean z16 = (bVar.f411002h & 1) > 0;
        int i18 = R.color.UN_BW_0_Alpha_0_5;
        if (z16) {
            p4Var.f89738a.setGravity(17);
            p4Var.f89738a.setTextColor(context.getResources().getColor(R.color.f36137vo));
            p4Var.f89739b.setVisibility(8);
        } else {
            p4Var.f89738a.setGravity(3);
            p4Var.f89738a.setTextColor(context.getResources().getColor(bVar.f254384x ? R.color.a0c : R.color.UN_BW_0_Alpha_0_9));
            if (bVar.f254384x) {
                viewInflate.setBackgroundColor(context.getResources().getColor(R.color.aaw));
            } else {
                viewInflate.setBackgroundColor(context.getResources().getColor(R.color.UN_BW_97));
                p4Var.f89744g.setIconColor(context.getResources().getColor(R.color.UN_BW_0_Alpha_0_5));
            }
        }
        if (bVar.f254381u) {
            p4Var.f89740c.setVisibility(0);
        } else {
            p4Var.f89740c.setVisibility(8);
        }
        TextView textView3 = p4Var.f89739b;
        Resources resources = context.getResources();
        if (bVar.f254384x) {
            i18 = R.color.f35705jj;
        }
        textView3.setTextColor(resources.getColor(i18));
        if (!x8.K0(bVar.f411005n)) {
            p4Var.f89741d.setVisibility(0);
            um1.g0.b(p4Var.f89741d, bVar.f411005n, is4.a.b(context, 20), R.drawable.cbt, false);
        } else {
            p4Var.f89741d.setVisibility(8);
        }
        int i19 = i16 + 1;
        if (i19 < getCount()) {
            gm1.b bVar2 = (gm1.b) ((ArrayList) list).get(i16);
            View view4 = p4Var.f89742e;
            boolean z17 = !bVar.f254384x;
            if (bVar2 != null) {
                a(view4, bVar2.f254381u, z17);
            }
            gm1.b bVar3 = (gm1.b) ((ArrayList) list).get(i19);
            View view5 = p4Var.f89742e;
            boolean z18 = !bVar.f254384x;
            if (bVar3 != null) {
                a(view5, bVar3.f254381u, z18);
            }
        } else if (i19 == getCount()) {
            if (this.f89761f) {
                a(p4Var.f89742e, true, !bVar.f254384x);
            } else {
                a(p4Var.f89742e, false, !bVar.f254384x);
            }
        }
        return viewInflate;
    }
}
