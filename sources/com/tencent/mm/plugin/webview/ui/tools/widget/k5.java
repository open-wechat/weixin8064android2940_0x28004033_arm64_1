package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.neattextview.textview.view.NeatTextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.l30;
import wq4.m30;
import wq4.wi;

/* loaded from: classes13.dex */
public final class k5 extends BaseAdapter {

    /* renamed from: h */
    public static final wu0.g f177203h;

    /* renamed from: d */
    public final Context f177204d;

    /* renamed from: e */
    public final LinkedList f177205e;

    /* renamed from: f */
    public final y5 f177206f;

    /* renamed from: g */
    public final ArrayList f177207g;

    static {
        wu0.f fVar = new wu0.f();
        fVar.f417296q = R.color.i1;
        fVar.f417281b = true;
        fVar.f417289j = 120;
        fVar.f417290k = 120;
        fVar.f417305z = new xp4.m0(0);
        fVar.A = new xp4.v(0);
        fVar.f417299t = true;
        fVar.f417300u = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 3);
        f177203h = fVar.a();
    }

    public k5(Context context, LinkedList list, y5 controller, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(list, "list");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f177204d = context;
        this.f177205e = list;
        this.f177206f = controller;
        this.f177207g = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.tencent.mm.plugin.webview.ui.tools.widget.b5 r12, wq4.wi r13, wq4.l30 r14, boolean r15) {
        /*
            r11 = this;
            java.lang.String r0 = "itemView"
            kotlin.jvm.internal.o.g(r12, r0)
            java.lang.String r0 = "info"
            kotlin.jvm.internal.o.g(r13, r0)
            r0 = 0
            if (r15 == 0) goto L14
            if (r14 == 0) goto L12
            int r1 = r14.f403712n
            goto L16
        L12:
            r1 = r0
            goto L1a
        L14:
            int r1 = r13.f413431n
        L16:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
        L1a:
            if (r15 == 0) goto L23
            if (r14 == 0) goto L21
            int r2 = r14.f403710i
            goto L25
        L21:
            r2 = r0
            goto L29
        L23:
            int r2 = r13.f413432o
        L25:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
        L29:
            if (r15 == 0) goto L32
            if (r14 == 0) goto L30
            int r3 = r14.f403711m
            goto L34
        L30:
            r3 = r0
            goto L38
        L32:
            int r3 = r13.f413433p
        L34:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
        L38:
            android.widget.ImageView r4 = r12.f176952f
            r4.setOnClickListener(r0)
            r0 = 0
            r5 = 8
            android.widget.TextView r6 = r12.f176954h
            android.widget.TextView r7 = r12.f176948b
            if (r1 != 0) goto L47
            goto L57
        L47:
            int r1 = r1.intValue()
            if (r1 != 0) goto L57
            r6.setVisibility(r0)
            r4.setVisibility(r5)
            r7.setVisibility(r5)
            goto L98
        L57:
            r6.setVisibility(r5)
            r4.setVisibility(r0)
            r7.setVisibility(r5)
            if (r2 == 0) goto L74
            int r1 = r2.intValue()
            if (r1 <= 0) goto L69
            goto L6a
        L69:
            r0 = r5
        L6a:
            r7.setVisibility(r0)
            java.lang.String r0 = r2.toString()
            r7.setText(r0)
        L74:
            if (r3 != 0) goto L77
            goto L84
        L77:
            int r0 = r3.intValue()
            if (r0 != 0) goto L84
            r0 = 2131689689(0x7f0f00d9, float:1.90084E38)
            r4.setImageResource(r0)
            goto L8a
        L84:
            r0 = 2131689690(0x7f0f00da, float:1.9008402E38)
            r4.setImageResource(r0)
        L8a:
            com.tencent.mm.plugin.webview.ui.tools.widget.e5 r0 = new com.tencent.mm.plugin.webview.ui.tools.widget.e5
            r5 = r0
            r6 = r11
            r7 = r15
            r8 = r14
            r9 = r13
            r10 = r12
            r5.<init>(r6, r7, r8, r9, r10)
            r4.setOnClickListener(r0)
        L98:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.widget.k5.a(com.tencent.mm.plugin.webview.ui.tools.widget.b5, wq4.wi, wq4.l30, boolean):void");
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f177205e.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (wi) ph5.n0.Y(this.f177205e, i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
        d5 d5Var;
        View viewInflate;
        ArrayList arrayList;
        LinearLayout linearLayout;
        LinkedList linkedList;
        View viewInflate2;
        kotlin.jvm.internal.o.g(viewGroup, "viewGroup");
        int i17 = 0;
        if (view == null) {
            viewInflate = LayoutInflater.from(this.f177204d).inflate(R.layout.c2j, (ViewGroup) null, false);
            d5Var = new d5(this, viewInflate);
            viewInflate.setTag(d5Var);
        } else {
            Object tag = view.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.widget.MPWriteCommentLayout.MPMyCommentItemAdapter.BizCommentViewHolder");
            d5Var = (d5) tag;
            viewInflate = view;
        }
        wi wiVar = (wi) ph5.n0.Y(this.f177205e, i16);
        if (wiVar != null) {
            vu0.a.b().h(wiVar.f413428h, d5Var.f177004a, f177203h);
            k5 k5Var = d5Var.f177010g;
            k5Var.getClass();
            b5 itemView = d5Var.f177007d;
            kotlin.jvm.internal.o.g(itemView, "itemView");
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String str = wiVar.f413427g;
            TextView textView = itemView.f176947a;
            float textSize = textView.getTextSize();
            ((w90.e) xVar).getClass();
            Context context = k5Var.f177204d;
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            String str2 = wiVar.f413429i;
            NeatTextView neatTextView = itemView.f176949c;
            float textSize2 = neatTextView.getTextSize();
            ((w90.e) xVar2).getClass();
            neatTextView.b(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str2, textSize2));
            int color = context.getResources().getColor(R.color.a5);
            WeImageView weImageView = itemView.f176950d;
            weImageView.setIconColor(color);
            weImageView.setVisibility(0);
            itemView.f176951e.setVisibility(0);
            weImageView.setOnClickListener(new g5(k5Var, wiVar));
            k5Var.a(itemView, wiVar, null, false);
            itemView.f176955i.setVisibility(8);
            itemView.f176956j.setVisibility(4);
            TextView textView2 = d5Var.f177008e;
            textView2.setVisibility(8);
            int i18 = y5.f177441p1;
            y5 y5Var = k5Var.f177206f;
            if (!y5Var.f177451y0) {
                y5Var.f177443l1 = true;
                y5Var.f177451y0 = true;
            }
            if (y5Var.f177443l1) {
                textView2.setVisibility(0);
                textView2.setOnClickListener(new c5(k5Var, wiVar));
                ArrayList arrayList2 = d5Var.f177009f;
                Iterator it = arrayList2.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    arrayList = k5Var.f177207g;
                    linearLayout = d5Var.f177005b;
                    if (!zHasNext) {
                        break;
                    }
                    View view2 = (View) it.next();
                    if (view2 != null) {
                        linearLayout.removeView(view2);
                        arrayList.add(view2);
                    }
                }
                arrayList2.clear();
                m30 m30Var = wiVar.f413434q;
                if (m30Var != null && (linkedList = m30Var.f404625d) != null && linkedList.size() > 0) {
                    LinkedList linkedList2 = wiVar.f413434q.f404625d;
                    kotlin.jvm.internal.o.d(linkedList2);
                    Iterator it5 = linkedList2.iterator();
                    int i19 = 0;
                    while (it5.hasNext()) {
                        Object next = it5.next();
                        int i26 = i19 + 1;
                        if (i19 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        l30 l30Var = (l30) next;
                        if (arrayList.size() > 0) {
                            Object objRemove = arrayList.remove(i17);
                            kotlin.jvm.internal.o.f(objRemove, "removeAt(...)");
                            viewInflate2 = (View) objRemove;
                        } else {
                            viewInflate2 = View.inflate(context, R.layout.c2i, null);
                            kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
                        }
                        arrayList2.add(viewInflate2);
                        linearLayout.addView(viewInflate2);
                        kotlin.jvm.internal.o.d(l30Var);
                        b5 b5Var = new b5(k5Var, viewInflate2);
                        j5 j5Var = new j5(b5Var, k5Var, wiVar);
                        LinearLayout linearLayout2 = linearLayout;
                        ArrayList arrayList3 = arrayList2;
                        boolean zB = kotlin.jvm.internal.o.b(wiVar.f413426f, l30Var.f403706e);
                        ImageView imageView = b5Var.f176951e;
                        ArrayList arrayList4 = arrayList;
                        WeImageView weImageView2 = b5Var.f176950d;
                        Iterator it6 = it5;
                        NeatTextView neatTextView2 = b5Var.f176949c;
                        View view3 = viewInflate;
                        TextView textView3 = b5Var.f176947a;
                        if (zB) {
                            if (!((Boolean) j5Var.invoke(Integer.valueOf(l30Var.f403713o))).booleanValue()) {
                                x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
                                String str3 = wiVar.f413427g;
                                float textSize3 = textView3.getTextSize();
                                ((w90.e) xVar3).getClass();
                                textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str3, textSize3));
                                x90.x xVar4 = (x90.x) bv4.n0.c(x90.x.class);
                                String str4 = l30Var.f403705d;
                                float textSize4 = neatTextView2.getTextSize();
                                ((w90.e) xVar4).getClass();
                                neatTextView2.b(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str4, textSize4));
                                weImageView2.setIconColor(context.getResources().getColor(R.color.a5));
                                weImageView2.setVisibility(0);
                                imageView.setVisibility(0);
                                k5Var.a(b5Var, wiVar, l30Var, true);
                                weImageView2.setOnClickListener(new i5(k5Var, wiVar, l30Var));
                            }
                        } else if (!((Boolean) j5Var.invoke(Integer.valueOf(l30Var.f403713o))).booleanValue()) {
                            x90.x xVar5 = (x90.x) bv4.n0.c(x90.x.class);
                            String string = context.getResources().getString(R.string.gz3);
                            float textSize5 = textView3.getTextSize();
                            ((w90.e) xVar5).getClass();
                            textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, string, textSize5));
                            x90.x xVar6 = (x90.x) bv4.n0.c(x90.x.class);
                            String str5 = l30Var.f403705d;
                            float textSize6 = neatTextView2.getTextSize();
                            ((w90.e) xVar6).getClass();
                            neatTextView2.b(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str5, textSize6));
                            weImageView2.setVisibility(8);
                            imageView.setVisibility(8);
                            k5Var.a(b5Var, wiVar, l30Var, true);
                        }
                        b5Var.f176955i.setVisibility(0);
                        ImageView imageView2 = b5Var.f176956j;
                        imageView2.setVisibility(4);
                        if (i26 < wiVar.f413434q.f404625d.size()) {
                            imageView2.setVisibility(kotlin.jvm.internal.o.b(l30Var.f403706e, ((l30) wiVar.f413434q.f404625d.get(i26)).f403706e) ? 0 : 4);
                        }
                        i19 = i26;
                        linearLayout = linearLayout2;
                        arrayList2 = arrayList3;
                        arrayList = arrayList4;
                        it5 = it6;
                        viewInflate = view3;
                        i17 = 0;
                    }
                }
            }
        }
        View view4 = viewInflate;
        int count = getCount() - 1;
        LinearLayout linearLayout3 = d5Var.f177006c;
        if (i16 == count) {
            linearLayout3.setVisibility(0);
            this.f177206f.getAppMsgCommentList();
        } else {
            linearLayout3.setVisibility(8);
        }
        return view4;
    }
}
