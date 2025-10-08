package com.tencent.mm.plugin.card.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.model.CardInfo;
import com.tencent.mm.plugin.card.widget.CardTagTextView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class l4 implements cm1.k {

    /* renamed from: a, reason: collision with root package name */
    public Context f89688a;

    /* renamed from: b, reason: collision with root package name */
    public BaseAdapter f89689b;

    /* renamed from: c, reason: collision with root package name */
    public final int f89690c;

    /* renamed from: d, reason: collision with root package name */
    public final int f89691d;

    /* renamed from: e, reason: collision with root package name */
    public final int f89692e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f89693f = new LinkedList();

    public l4(Context context, BaseAdapter baseAdapter) throws Resources.NotFoundException {
        this.f89688a = context;
        this.f89689b = baseAdapter;
        this.f89690c = context.getResources().getDimensionPixelSize(R.dimen.j_);
        this.f89691d = this.f89688a.getResources().getDimensionPixelSize(R.dimen.f36695hx);
        this.f89692e = this.f89688a.getResources().getDimensionPixelOffset(R.dimen.f36991qj);
        this.f89688a.getResources().getDimensionPixelOffset(R.dimen.f36992qk);
    }

    @Override // cm1.k
    public View a(int i16, View view, ViewGroup viewGroup, cm1.j jVar) {
        k4 k4Var;
        View viewInflate;
        RelativeLayout relativeLayout;
        String strA;
        boolean z16;
        LinkedList linkedList;
        if (view == null) {
            if (jVar.g().equals("PRIVATE_TICKET_TITLE")) {
                viewInflate = View.inflate(this.f89688a, R.layout.f44436qh, null);
                TextView textView = (TextView) viewInflate.findViewById(R.id.bag);
                if (textView != null) {
                    textView.setText(this.f89688a.getString(R.string.f46789aw1));
                }
            } else if (jVar.g().equals("PRIVATE_INVOICE_TITLE")) {
                viewInflate = View.inflate(this.f89688a, R.layout.f44436qh, null);
                TextView textView2 = (TextView) viewInflate.findViewById(R.id.bag);
                if (textView2 != null) {
                    textView2.setText(this.f89688a.getString(R.string.ate));
                }
            } else {
                viewInflate = View.inflate(this.f89688a, R.layout.f44434qf, null);
            }
            k4Var = new k4(this);
            k4Var.f89671a = (RelativeLayout) viewInflate.findViewById(R.id.b99);
            k4Var.f89672b = (ImageView) viewInflate.findViewById(R.id.b_w);
            k4Var.f89673c = viewInflate.findViewById(R.id.bcn);
            k4Var.f89674d = (ImageView) viewInflate.findViewById(R.id.bcm);
            k4Var.f89675e = (TextView) viewInflate.findViewById(R.id.b8b);
            k4Var.f89676f = (TextView) viewInflate.findViewById(R.id.f40262bb0);
            k4Var.f89677g = (TextView) viewInflate.findViewById(R.id.f40263bb1);
            k4Var.f89678h = (ImageView) viewInflate.findViewById(R.id.b7p);
            k4Var.f89680j = (ImageView) viewInflate.findViewById(R.id.f40249b85);
            k4Var.f89681k = (ImageView) viewInflate.findViewById(R.id.b87);
            k4Var.f89682l = (ImageView) viewInflate.findViewById(R.id.b86);
            k4Var.f89679i = (LinearLayout) viewInflate.findViewById(R.id.bbr);
            viewInflate.setTag(k4Var);
        } else {
            k4Var = (k4) view.getTag();
            viewInflate = view;
        }
        if (k4Var.f89676f != null) {
            k4Var.f89676f.setTextSize(0, this.f89688a.getResources().getDimension(R.dimen.f36391q));
        }
        if (this.f89689b.getItem(i16) instanceof CardInfo) {
            CardInfo cardInfo = (CardInfo) this.f89689b.getItem(i16);
            int i17 = cardInfo.field_stickyIndex;
            if (i17 % 10 != 0) {
                if (i17 > 0) {
                    strA = um1.w.a(this.f89688a, i17, cardInfo);
                    z16 = true;
                }
                strA = "";
                z16 = false;
            } else {
                if (!x8.K0(cardInfo.field_label_wording)) {
                    strA = cardInfo.field_label_wording;
                    z16 = true;
                }
                strA = "";
                z16 = false;
            }
            if (z16) {
                int i18 = 0;
                while (true) {
                    int childCount = k4Var.f89679i.getChildCount();
                    linkedList = this.f89693f;
                    if (i18 >= childCount) {
                        break;
                    }
                    linkedList.add((CardTagTextView) k4Var.f89679i.getChildAt(i18));
                    i18++;
                }
                k4Var.f89679i.removeAllViews();
                k4Var.f89679i.setVisibility(0);
                CardTagTextView cardTagTextView = linkedList.size() == 0 ? new CardTagTextView(this.f89688a) : (CardTagTextView) linkedList.removeFirst();
                int i19 = this.f89691d;
                int i26 = this.f89690c;
                cardTagTextView.setPadding(i19, i26, i19, i26);
                cardTagTextView.setGravity(17);
                cardTagTextView.setMinWidth(this.f89688a.getResources().getDimensionPixelSize(R.dimen.f36997qp));
                cardTagTextView.setMinHeight(this.f89688a.getResources().getDimensionPixelSize(R.dimen.f36996qo));
                if (cardInfo.o()) {
                    cardTagTextView.setTextColor(is4.a.d(this.f89688a, R.color.f36366ab0));
                    cardTagTextView.setFillColor(is4.a.d(this.f89688a, R.color.f35629hc));
                } else {
                    cardTagTextView.setTextColor(is4.a.d(this.f89688a, R.color.f36137vo));
                    cardTagTextView.setFillColor(0);
                }
                cardTagTextView.setText(strA);
                cardTagTextView.setTextSize(1, 10.0f);
                k4Var.f89679i.addView(cardTagTextView);
            } else {
                k4Var.f89679i.setVisibility(8);
            }
        }
        boolean zC = jVar.c();
        int i27 = this.f89692e;
        if (zC) {
            k4Var.f89672b.setVisibility(0);
            k4Var.f89676f.setVisibility(0);
            k4Var.f89677g.setVisibility(8);
            k4Var.f89675e.setVisibility(0);
            k4Var.f89675e.setText(jVar.x0().f397568m);
            k4Var.f89676f.setText(jVar.x0().f397569n);
            if (jVar.W()) {
                View view2 = k4Var.f89673c;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/CardViewProxy", "updateView", "(ILcom/tencent/mm/plugin/card/ui/CardViewProxy$ViewHolder;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/card/ui/CardViewProxy", "updateView", "(ILcom/tencent/mm/plugin/card/ui/CardViewProxy$ViewHolder;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                k4Var.f89672b.setVisibility(4);
                ImageView imageView = k4Var.f89674d;
                if (TextUtils.isEmpty(jVar.x0().C)) {
                    um1.g0.d(this.f89688a, imageView, R.drawable.bz6, um1.a0.d(jVar.x0().f397571p));
                } else {
                    um1.g0.c(this.f89688a, imageView, jVar.x0().C, this.f89688a.getResources().getDimensionPixelSize(R.dimen.f36999qr), R.drawable.bz6, false, um1.a0.d(jVar.x0().f397571p));
                }
            } else {
                View view3 = k4Var.f89673c;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/CardViewProxy", "updateView", "(ILcom/tencent/mm/plugin/card/ui/CardViewProxy$ViewHolder;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/card/ui/CardViewProxy", "updateView", "(ILcom/tencent/mm/plugin/card/ui/CardViewProxy$ViewHolder;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                k4Var.f89672b.setVisibility(0);
                um1.g0.b(k4Var.f89672b, jVar.x0().f397562e, this.f89688a.getResources().getDimensionPixelSize(R.dimen.f36999qr), R.drawable.cbt, true);
            }
            if (jVar.o()) {
                if (x8.K0(jVar.q0().A)) {
                    k4Var.f89671a.setBackgroundDrawable(um1.a0.n(this.f89688a, um1.a0.d(jVar.x0().f397571p), i27));
                    k4Var.f89680j.setVisibility(8);
                    k4Var.f89681k.setVisibility(8);
                    k4Var.f89682l.setVisibility(0);
                } else {
                    k4Var.f89671a.setBackgroundDrawable(this.f89688a.getResources().getDrawable(R.drawable.f37912l0));
                    k4Var.f89680j.setVisibility(0);
                    k4Var.f89681k.setVisibility(0);
                    ImageView imageView2 = k4Var.f89680j;
                    String str = jVar.q0().A;
                    wu0.f fVar = new wu0.f();
                    fVar.f417286g = vj0.b.D();
                    fVar.f417285f = gm1.q.m(str);
                    fVar.f417281b = true;
                    fVar.f417301v = true;
                    fVar.f417280a = true;
                    fVar.f417294o = R.drawable.f37912l0;
                    fVar.f417290k = is4.a.h(this.f89688a, R.dimen.f36992qk);
                    fVar.f417289j = is4.a.B(this.f89688a);
                    vu0.a.b().h(str, imageView2, fVar.a());
                    imageView2.setImageMatrix(new Matrix());
                    k4Var.f89682l.setVisibility(8);
                }
                k4Var.f89675e.setTextColor(this.f89688a.getResources().getColor(R.color.f36366ab0));
                k4Var.f89676f.setTextColor(this.f89688a.getResources().getColor(R.color.f36366ab0));
            } else {
                k4Var.f89682l.setVisibility(8);
                k4Var.f89680j.setVisibility(8);
                k4Var.f89681k.setVisibility(8);
                k4Var.f89671a.setBackgroundDrawable(this.f89688a.getResources().getDrawable(R.drawable.f37912l0));
                k4Var.f89676f.setTextColor(this.f89688a.getResources().getColor(R.color.a0c));
                k4Var.f89675e.setTextColor(this.f89688a.getResources().getColor(R.color.a0c));
            }
        } else {
            k4Var.f89672b.setVisibility(8);
            k4Var.f89676f.setVisibility(8);
            k4Var.f89675e.setVisibility(8);
            k4Var.f89679i.setVisibility(8);
            k4Var.f89677g.setVisibility(0);
            Context context = this.f89688a;
            k4Var.f89671a.setBackgroundDrawable(um1.a0.n(context, context.getResources().getColor(R.color.f35628hb), i27));
            k4Var.f89677g.setText(this.f89688a.getResources().getString(R.string.auh));
        }
        int i28 = jVar.x0().f397566i;
        if (i16 != this.f89689b.getCount() - 1 || (relativeLayout = k4Var.f89671a) == null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) k4Var.f89671a.getLayoutParams();
            if (layoutParams.bottomMargin != 0) {
                layoutParams.bottomMargin = 0;
                k4Var.f89671a.setLayoutParams(layoutParams);
            }
        } else {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) relativeLayout.getLayoutParams();
            if (layoutParams2.bottomMargin != this.f89688a.getResources().getDimensionPixelOffset(R.dimen.f36688hq)) {
                layoutParams2.bottomMargin = this.f89688a.getResources().getDimensionPixelOffset(R.dimen.f36688hq);
                k4Var.f89671a.setLayoutParams(layoutParams2);
            }
        }
        return viewInflate;
    }

    public void b(View view, int i16) {
        ((k4) view.getTag()).f89678h.setVisibility(i16);
    }

    @Override // cm1.k
    public void release() {
        this.f89688a = null;
        this.f89689b = null;
        LinkedList linkedList = this.f89693f;
        if (linkedList != null) {
            linkedList.clear();
        }
    }
}
