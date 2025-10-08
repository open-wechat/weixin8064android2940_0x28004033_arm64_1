package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class z5 extends BaseAdapter {

    /* renamed from: m */
    public final Context f133451m;

    /* renamed from: n */
    public ArrayList f133452n;

    /* renamed from: o */
    public final int f133453o;

    /* renamed from: s */
    public ArrayList f133457s;

    /* renamed from: d */
    public boolean f133445d = false;

    /* renamed from: e */
    public boolean f133446e = false;

    /* renamed from: f */
    public int f133447f = 0;

    /* renamed from: g */
    public int f133448g = 0;

    /* renamed from: h */
    public int f133449h = 0;

    /* renamed from: i */
    public int f133450i = 0;

    /* renamed from: p */
    public int f133454p = 0;

    /* renamed from: q */
    public boolean f133455q = false;

    /* renamed from: r */
    public boolean f133456r = false;

    public z5(Context context, ArrayList arrayList) {
        this.f133451m = context;
        this.f133452n = arrayList;
        this.f133453o = context.getResources().getColor(R.color.sq);
    }

    public final void a(TextView textView, String str) {
        if (x8.K0(str)) {
            textView.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.f133457s;
        if (arrayList == null) {
            this.f133457s = new ArrayList();
        } else {
            arrayList.clear();
        }
        StringBuilder sb6 = new StringBuilder(str);
        y5 y5Var = new y5(this, null);
        for (int iIndexOf = sb6.indexOf("<em>"); iIndexOf >= 0; iIndexOf = sb6.indexOf("<em>")) {
            y5Var.f133434a = iIndexOf;
            sb6.delete(iIndexOf, iIndexOf + 4);
            int iIndexOf2 = sb6.indexOf("</em>");
            if (iIndexOf2 < 0) {
                break;
            }
            y5Var.f133435b = iIndexOf2;
            sb6.delete(iIndexOf2, iIndexOf2 + 5);
            this.f133457s.add(y5Var);
        }
        SpannableString spannableString = new SpannableString(sb6.toString());
        Iterator it = this.f133457s.iterator();
        while (it.hasNext()) {
            y5 y5Var2 = (y5) it.next();
            if (y5Var2.f133434a < y5Var2.f133435b) {
                spannableString.setSpan(new ForegroundColorSpan(this.f133453o), y5Var2.f133434a, y5Var2.f133435b, 33);
            }
        }
        textView.setText(spannableString);
        textView.setVisibility(0);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayList = this.f133452n;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return this.f133452n.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        return ((w5) getItem(i16)).f133379k;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
        v5 v5Var;
        View viewInflate;
        int i17;
        TextView textView;
        w5 w5Var = (w5) getItem(i16);
        Context context = this.f133451m;
        if (view == null) {
            v5Var = new v5(null);
            int i18 = w5Var.f133379k;
            viewInflate = View.inflate(context, i18 != 0 ? i18 != 1 ? i18 != 2 ? i18 != 3 ? i18 != 5 ? i18 != 6 ? 0 : R.layout.bho : R.layout.bhn : R.layout.bhq : R.layout.bhs : R.layout.bhl : R.layout.bhr, null);
            v5Var.f133348a = viewInflate.findViewById(R.id.gmf);
            v5Var.f133349b = (ImageView) viewInflate.findViewById(R.id.gmi);
            v5Var.f133350c = (TextView) viewInflate.findViewById(R.id.gmk);
            v5Var.f133351d = (TextView) viewInflate.findViewById(R.id.gmd);
            v5Var.f133352e = (TextView) viewInflate.findViewById(R.id.gmg);
            v5Var.f133353f = (TextView) viewInflate.findViewById(R.id.gml);
            v5Var.f133354g = viewInflate.findViewById(R.id.gmh);
            v5Var.f133355h = (TextView) viewInflate.findViewById(R.id.ne_);
            v5Var.f133356i = (TextView) viewInflate.findViewById(R.id.cmd);
            viewInflate.setTag(v5Var);
            TextView textView2 = v5Var.f133350c;
            if (textView2 != null && (textView = v5Var.f133352e) != null) {
                textView2.getViewTreeObserver().addOnGlobalLayoutListener(new u5(this, textView2, textView));
            }
        } else {
            v5Var = (v5) view.getTag();
            viewInflate = view;
        }
        int i19 = w5Var.f133379k;
        if (i19 == 0) {
            v5Var.f133352e.setText(w5Var.f133370b);
        } else if (i19 == 1) {
            if (!x8.K0(w5Var.f133372d)) {
                aw2.v vVar = new aw2.v();
                vVar.f10142a = false;
                vVar.f10143b = false;
                aw2.y.a().e(v5Var.f133349b, w5Var.f133372d, vVar.a(), null);
            }
            a(v5Var.f133350c, w5Var.f133370b);
            a(v5Var.f133351d, w5Var.f133373e);
            a(v5Var.f133352e, w5Var.f133371c);
        } else if (i19 == 2) {
            if (x8.K0(w5Var.f133372d)) {
                v5Var.f133349b.setVisibility(8);
            } else {
                aw2.v vVar2 = new aw2.v();
                vVar2.f10142a = false;
                vVar2.f10143b = false;
                vVar2.f10145d = true;
                aw2.y.a().e(v5Var.f133349b, w5Var.f133372d, vVar2.a(), null);
                v5Var.f133349b.setVisibility(0);
            }
            a(v5Var.f133350c, w5Var.f133370b);
            a(v5Var.f133352e, w5Var.f133371c);
            if (x8.K0(w5Var.f133374f)) {
                v5Var.f133355h.setVisibility(8);
            } else {
                TextView textView3 = v5Var.f133355h;
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                String str = w5Var.f133374f;
                ((w90.e) xVar).getClass();
                textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str));
                v5Var.f133355h.setVisibility(0);
            }
            long j16 = w5Var.f133375g;
            if (j16 > 0) {
                v5Var.f133356i.setText(aw2.e.a(context, j16 * 1000));
                v5Var.f133356i.setVisibility(0);
            } else {
                v5Var.f133356i.setVisibility(8);
            }
        } else if (i19 == 3) {
            if (!x8.K0(w5Var.f133372d)) {
                aw2.v vVar3 = new aw2.v();
                vVar3.f10142a = false;
                vVar3.f10143b = false;
                aw2.y.a().e(v5Var.f133349b, w5Var.f133372d, vVar3.a(), null);
            }
            a(v5Var.f133350c, w5Var.f133370b);
            a(v5Var.f133351d, w5Var.f133373e);
            a(v5Var.f133352e, w5Var.f133371c);
            TextView textView4 = v5Var.f133353f;
            LinkedList linkedList = w5Var.f133376h;
            StringBuilder sb6 = new StringBuilder();
            if (x8.L0(linkedList)) {
                textView4.setVisibility(8);
            } else {
                int size = linkedList.size();
                int i26 = 0;
                while (true) {
                    i17 = size - 1;
                    if (i26 >= i17) {
                        break;
                    }
                    sb6.append(((String) linkedList.get(i26)) + "\n");
                    i26++;
                }
                sb6.append((String) linkedList.get(i17));
                textView4.setVisibility(0);
                textView4.setText(sb6.toString());
            }
        } else if (i19 == 5) {
            v5Var.f133349b.setImageResource(R.raw.search_more_button_icon);
            v5Var.f133350c.setText(w5Var.f133370b);
        } else if (i19 == 6) {
            v5Var.f133350c.setText(w5Var.f133370b);
        }
        int i27 = w5Var.f133379k;
        if (i27 != 0) {
            if (i27 == 1 || i27 == 2 || i27 == 3 || i27 == 5) {
                v5Var.f133348a.setBackgroundResource(R.drawable.q2);
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.iq);
                v5Var.f133348a.setPadding(0, dimensionPixelSize, 0, dimensionPixelSize);
            }
        } else if (w5Var.f133380l) {
            View view2 = v5Var.f133354g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/GameSearchAdapter", "bindItemData", "(Lcom/tencent/mm/plugin/game/ui/GameSearchAdapter$Item;Lcom/tencent/mm/plugin/game/ui/GameSearchAdapter$Holder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/game/ui/GameSearchAdapter", "bindItemData", "(Lcom/tencent/mm/plugin/game/ui/GameSearchAdapter$Item;Lcom/tencent/mm/plugin/game/ui/GameSearchAdapter$Holder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view3 = v5Var.f133354g;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/game/ui/GameSearchAdapter", "bindItemData", "(Lcom/tencent/mm/plugin/game/ui/GameSearchAdapter$Item;Lcom/tencent/mm/plugin/game/ui/GameSearchAdapter$Holder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/game/ui/GameSearchAdapter", "bindItemData", "(Lcom/tencent/mm/plugin/game/ui/GameSearchAdapter$Item;Lcom/tencent/mm/plugin/game/ui/GameSearchAdapter$Holder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return viewInflate;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 7;
    }
}
