package com.tencent.mm.plugin.card.ui;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GotoCardHomePageEvent;
import com.tencent.mm.plugin.card.model.CardGiftInfo;
import com.tencent.mm.plugin.card.model.CardInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.bh;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.es;
import wq4.o06;

/* loaded from: classes13.dex */
public class CardGiftReceiveUI extends MMActivity implements View.OnClickListener, com.tencent.mm.modelbase.u0 {
    public ImageView A;
    public ImageView B;
    public View C;
    public TextView D;
    public LinearLayout E;
    public ListView F;
    public RelativeLayout G;
    public LinearLayout H;
    public ImageView I;

    /* renamed from: J */
    public TextView f89446J;
    public LinearLayout K;
    public TextView L;
    public RelativeLayout M;
    public RelativeLayout N;
    public ImageView P;
    public ImageView Q;
    public TextView R;
    public Button S;
    public TextView T;
    public ListView U;
    public RelativeLayout V;
    public TextView W;
    public TextView X;
    public View Y;

    /* renamed from: e */
    public int f89447e;

    /* renamed from: f */
    public String f89448f;

    /* renamed from: g */
    public CardGiftInfo f89449g;

    /* renamed from: i */
    public ScrollView f89451i;

    /* renamed from: m */
    public LinearLayout f89452m;

    /* renamed from: n */
    public ImageView f89453n;

    /* renamed from: o */
    public TextView f89454o;

    /* renamed from: p */
    public TextView f89455p;

    /* renamed from: p0 */
    public ProgressBar f89456p0;

    /* renamed from: q */
    public ImageView f89457q;

    /* renamed from: r */
    public ImageView f89458r;

    /* renamed from: s */
    public LinearLayout f89459s;

    /* renamed from: t */
    public RelativeLayout f89460t;

    /* renamed from: u */
    public RelativeLayout f89461u;

    /* renamed from: v */
    public TextView f89462v;

    /* renamed from: w */
    public ImageView f89463w;

    /* renamed from: x */
    public TextView f89464x;

    /* renamed from: x0 */
    public RelativeLayout f89465x0;

    /* renamed from: y */
    public TextView f89466y;

    /* renamed from: z */
    public TextView f89468z;

    /* renamed from: h */
    public com.tencent.mm.ui.widget.dialog.r3 f89450h = null;
    public final com.tencent.mm.sdk.platformtools.q3 Z = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());

    /* renamed from: y0 */
    public final um1.b f89467y0 = new l1(this);

    public static void K6(CardGiftReceiveUI cardGiftReceiveUI, boolean z16) {
        if (cardGiftReceiveUI.f89465x0 != null) {
            return;
        }
        RelativeLayout relativeLayout = (RelativeLayout) View.inflate(cardGiftReceiveUI, R.layout.pj, null);
        cardGiftReceiveUI.f89465x0 = relativeLayout;
        cardGiftReceiveUI.Y = relativeLayout.findViewById(R.id.av1);
        cardGiftReceiveUI.W = (TextView) cardGiftReceiveUI.f89465x0.findViewById(R.id.on6);
        cardGiftReceiveUI.X = (TextView) cardGiftReceiveUI.f89465x0.findViewById(R.id.on5);
        cardGiftReceiveUI.W.setOnClickListener(cardGiftReceiveUI);
        cardGiftReceiveUI.X.setOnClickListener(cardGiftReceiveUI);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        if (z16) {
            if (cardGiftReceiveUI.V.getVisibility() == 0) {
                layoutParams.addRule(3, R.id.c2);
            } else {
                layoutParams.addRule(3, R.id.b_6);
            }
            layoutParams.bottomMargin = cardGiftReceiveUI.M6(30);
            layoutParams.topMargin = cardGiftReceiveUI.M6(40);
        } else {
            layoutParams.addRule(12, -1);
            layoutParams.bottomMargin = cardGiftReceiveUI.M6(30);
            layoutParams.topMargin = cardGiftReceiveUI.M6(40);
        }
        if (cardGiftReceiveUI.V.getVisibility() == 0) {
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1);
            if (cardGiftReceiveUI.M.getVisibility() == 0) {
                layoutParams2.topMargin = cardGiftReceiveUI.M6(0);
                cardGiftReceiveUI.V.setLayoutParams(layoutParams2);
            } else {
                layoutParams2.topMargin = cardGiftReceiveUI.M6(60);
            }
            cardGiftReceiveUI.V.setLayoutParams(layoutParams2);
            cardGiftReceiveUI.V.addView(cardGiftReceiveUI.f89465x0, layoutParams);
        } else {
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -1);
            layoutParams3.topMargin = cardGiftReceiveUI.M6(60);
            cardGiftReceiveUI.G.setLayoutParams(layoutParams3);
            cardGiftReceiveUI.G.addView(cardGiftReceiveUI.f89465x0, layoutParams);
        }
        if (x8.K0(cardGiftReceiveUI.f89449g.T)) {
            cardGiftReceiveUI.W.setVisibility(8);
        } else {
            cardGiftReceiveUI.W.setVisibility(0);
            cardGiftReceiveUI.W.setText(cardGiftReceiveUI.f89449g.T);
        }
        if (x8.K0(cardGiftReceiveUI.f89449g.U)) {
            View view = cardGiftReceiveUI.Y;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/CardGiftReceiveUI", "updateBottom", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/card/ui/CardGiftReceiveUI", "updateBottom", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            cardGiftReceiveUI.X.setVisibility(8);
        } else {
            View view2 = cardGiftReceiveUI.Y;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/CardGiftReceiveUI", "updateBottom", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/card/ui/CardGiftReceiveUI", "updateBottom", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            cardGiftReceiveUI.X.setVisibility(0);
            cardGiftReceiveUI.X.setText(cardGiftReceiveUI.f89449g.U);
        }
        if (x8.K0(cardGiftReceiveUI.f89449g.f89280g)) {
            cardGiftReceiveUI.G.setVisibility(8);
        }
    }

    public final void L6() {
        CardGiftInfo cardGiftInfo = this.f89449g;
        if (cardGiftInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardGiftReceiveUI", "doUpdate due to cardGiftInfo is null!", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftReceiveUI", "cardGiftInfo.descLayoutMode:%d", Integer.valueOf(cardGiftInfo.C));
        int i16 = this.f89449g.C;
        if (i16 != 1 && i16 == 2) {
            this.f89459s.setVisibility(8);
            this.f89452m.setVisibility(0);
            this.f89454o.setText(this.f89449g.A);
            this.f89455p.setText(this.f89449g.f89290s + "     " + this.f89449g.f89291t + getContext().getString(R.string.ask));
            if (x8.K0(this.f89449g.B)) {
                this.f89453n.setVisibility(8);
            } else {
                this.f89453n.setVisibility(0);
                wu0.f fVar = new wu0.f();
                fVar.f417286g = vj0.b.D();
                fVar.f417285f = gm1.q.m(this.f89449g.B);
                fVar.f417281b = true;
                fVar.f417280a = true;
                vu0.a.b().h(this.f89449g.B, this.f89453n, fVar.a());
            }
            if (x8.K0(this.f89449g.E)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftReceiveUI", "cardGiftInfo.descriptionTitleColor is empty", null);
            } else {
                this.f89454o.setTextColor(x8.e(this.f89449g.E, getResources().getColor(R.color.a0c)));
            }
            if (x8.K0(this.f89449g.F)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftReceiveUI", "cardGiftInfo.cardTitleColor is empty", null);
            } else {
                this.f89455p.setTextColor(x8.e(this.f89449g.F, getResources().getColor(R.color.a0c)));
            }
            if (x8.K0(this.f89449g.f89289r)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftReceiveUI", "cardLogoLUrl is null", null);
            } else {
                wu0.f fVar2 = new wu0.f();
                fVar2.f417286g = vj0.b.D();
                fVar2.f417285f = gm1.q.m(this.f89449g.f89289r);
                fVar2.f417299t = true;
                fVar2.f417281b = true;
                fVar2.f417280a = true;
                fVar2.f417295p = new ColorDrawable(um1.a0.d("#CCCCCC"));
                vu0.a.b().h(this.f89449g.f89289r, this.f89458r, fVar2.a());
            }
            if (x8.K0(this.f89449g.f89288q)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftReceiveUI", "cardBackgroundPicUrl is null", null);
            } else {
                wu0.f fVar3 = new wu0.f();
                fVar3.f417286g = vj0.b.D();
                fVar3.f417285f = gm1.q.m(this.f89449g.f89288q);
                fVar3.f417281b = true;
                fVar3.f417280a = true;
                fVar3.f417295p = new ColorDrawable(um1.a0.d("#CCCCCC"));
                fVar3.f417299t = true;
                fVar3.f417300u = is4.a.b(this, 8);
                vu0.a.b().h(this.f89449g.f89288q, this.f89457q, fVar3.a());
            }
        } else {
            Q6();
        }
        if (this.f89449g.Q == 1) {
            this.H.setVisibility(0);
            this.K.setVisibility(8);
            this.G.setVisibility(8);
            TextView textView = this.f89446J;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String str = this.f89449g.f89278e;
            float textSize = this.f89446J.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, str, textSize));
            P6(this.I);
        } else {
            this.H.setVisibility(8);
            this.K.setVisibility(0);
            this.G.setVisibility(0);
            P6(this.Q);
            TextView textView2 = this.R;
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            String str2 = this.f89449g.f89278e;
            float textSize2 = this.R.getTextSize();
            ((w90.e) xVar2).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, str2, textSize2));
            if ((x8.K0(this.f89449g.f89281h) || "undefined".equals(this.f89449g.f89281h)) && (x8.K0(this.f89449g.f89282i) || "undefined".equals(this.f89449g.f89282i))) {
                this.M.setVisibility(8);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftReceiveUI", "fromUserImgUrl is empty", null);
            } else {
                this.M.setVisibility(0);
            }
            CardGiftInfo cardGiftInfo2 = this.f89449g;
            if (cardGiftInfo2 == null || x8.K0(cardGiftInfo2.f89281h)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardGiftReceiveUI", "fromUserContentPicUrl is null", null);
            } else {
                CardGiftInfo cardGiftInfo3 = this.f89449g;
                um1.c.a(cardGiftInfo3.f89281h, cardGiftInfo3.f89284n, cardGiftInfo3.f89295x, 2);
            }
            CardGiftInfo cardGiftInfo4 = this.f89449g;
            if (cardGiftInfo4 == null || x8.K0(cardGiftInfo4.f89283m)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardGiftReceiveUI", "fromUserContentThumbPicUrl is null", null);
            } else {
                CardGiftInfo cardGiftInfo5 = this.f89449g;
                um1.c.a(cardGiftInfo5.f89283m, cardGiftInfo5.f89286p, cardGiftInfo5.f89298z, 2);
            }
            if (!x8.K0(this.f89449g.f89280g)) {
                TextView textView3 = this.L;
                x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
                String str3 = this.f89449g.f89280g;
                float textSize3 = this.L.getTextSize();
                ((w90.e) xVar3).getClass();
                textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, str3, textSize3));
            }
        }
        if (this.f89449g.M.size() > 0) {
            View view = this.C;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/CardGiftReceiveUI", "updateCardList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/card/ui/CardGiftReceiveUI", "updateCardList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.F.setVisibility(8);
            if (this.f89449g.M.size() <= 2) {
                this.D.setVisibility(8);
                N6(this.f89449g.M);
            } else {
                LinkedList linkedList = new LinkedList();
                linkedList.add((CardGiftInfo.AcceptedCardItem) this.f89449g.M.get(0));
                linkedList.add((CardGiftInfo.AcceptedCardItem) this.f89449g.M.get(1));
                N6(linkedList);
                this.D.setVisibility(0);
                this.D.setOnClickListener(this);
                LinkedList linkedList2 = new LinkedList();
                for (int i17 = 0; i17 < this.f89449g.M.size(); i17++) {
                    if (i17 != 0 && i17 != 1) {
                        linkedList2.add((CardGiftInfo.AcceptedCardItem) this.f89449g.M.get(i17));
                    }
                }
                this.F.setAdapter((ListAdapter) new o1(this, linkedList2));
                O6(this.F);
            }
        } else {
            View view2 = this.C;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/CardGiftReceiveUI", "updateCardList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/card/ui/CardGiftReceiveUI", "updateCardList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.D.setVisibility(8);
            this.F.setVisibility(8);
        }
        if (this.f89449g.N.size() > 0) {
            this.V.setVisibility(0);
            this.U.setVisibility(0);
            this.U.setAdapter((ListAdapter) new m1(this));
            O6(this.U);
            if (!x8.K0(this.f89449g.P)) {
                this.T.setVisibility(0);
                this.T.setText(this.f89449g.P);
            }
        } else if (x8.K0(this.f89449g.P)) {
            this.V.setVisibility(8);
            this.T.setVisibility(8);
            this.U.setVisibility(8);
        } else {
            this.V.setVisibility(0);
            this.T.setVisibility(0);
            this.T.setText(this.f89449g.P);
            this.U.setVisibility(8);
        }
        if (x8.K0(this.f89449g.W)) {
            this.S.setVisibility(8);
        } else {
            this.S.setVisibility(0);
            this.S.setText(this.f89449g.W);
            this.S.setOnClickListener(new f1(this));
        }
        if (x8.K0(this.f89449g.I) && x8.K0(this.f89449g.f89292u) && x8.K0(this.f89449g.T) && x8.K0(this.f89449g.U)) {
            this.f89451i.setFillViewport(true);
        } else {
            this.f89451i.getViewTreeObserver().addOnGlobalLayoutListener(new g1(this));
        }
    }

    public final int M6(int i16) {
        return is4.a.b(getContext(), i16);
    }

    public final void N6(LinkedList linkedList) {
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            CardGiftInfo.AcceptedCardItem acceptedCardItem = (CardGiftInfo.AcceptedCardItem) it.next();
            View viewInflate = View.inflate(this, R.layout.ph, null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.olg);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.olf);
            textView.setText(acceptedCardItem.f89299d);
            textView2.setText(acceptedCardItem.f89300e + getContext().getString(R.string.ask));
            this.E.addView(viewInflate);
        }
    }

    public void O6(ListView listView) {
        ListAdapter adapter = listView.getAdapter();
        if (adapter == null) {
            return;
        }
        int count = adapter.getCount();
        int measuredHeight = 0;
        for (int i16 = 0; i16 < count; i16++) {
            View view = adapter.getView(i16, null, listView);
            view.measure(0, 0);
            measuredHeight += view.getMeasuredHeight();
        }
        ViewGroup.LayoutParams layoutParams = listView.getLayoutParams();
        layoutParams.height = measuredHeight + (listView.getDividerHeight() * (adapter.getCount() - 1));
        listView.setLayoutParams(layoutParams);
    }

    public final void P6(ImageView imageView) {
        if (x8.K0(this.f89449g.f89279f)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftReceiveUI", "fromUserImgUrl is null", null);
            return;
        }
        int iB = is4.a.b(this, 20);
        wu0.f fVar = new wu0.f();
        fVar.f417286g = vj0.b.D();
        fVar.f417285f = gm1.q.m(this.f89449g.f89279f);
        fVar.f417281b = true;
        fVar.f417299t = true;
        fVar.f417300u = 3;
        fVar.f417280a = true;
        fVar.f417290k = iB;
        fVar.f417289j = iB;
        fVar.f417295p = new ColorDrawable(um1.a0.d("#CCCCCC"));
        vu0.a.b().h(this.f89449g.f89279f, imageView, fVar.a());
    }

    public final void Q6() {
        this.f89452m.setVisibility(8);
        this.f89459s.setVisibility(0);
        this.f89464x.setText(this.f89449g.f89290s);
        if (this.f89449g.Q == 1) {
            this.A.setAlpha(0.5f);
            this.f89466y.setVisibility(8);
            this.f89468z.setVisibility(8);
            this.f89461u.setVisibility(8);
            this.f89460t.setVisibility(8);
        } else {
            this.f89466y.setVisibility(0);
            this.f89468z.setVisibility(0);
            this.f89461u.setVisibility(0);
            this.f89460t.setVisibility(0);
            this.f89466y.setText(this.f89449g.f89291t);
            this.f89468z.setText(R.string.ask);
            if (x8.K0(this.f89449g.f89291t)) {
                this.f89466y.setVisibility(8);
                this.f89468z.setVisibility(8);
            }
            if (x8.K0(this.f89449g.G)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftReceiveUI", "cardGiftInfo.cardPriceTitleColor is empty", null);
            } else {
                this.f89466y.setTextColor(x8.e(this.f89449g.G, getResources().getColor(R.color.a0c)));
            }
        }
        if (x8.K0(this.f89449g.B)) {
            this.f89463w.setVisibility(8);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftReceiveUI", "descIconUrl is null", null);
        } else {
            this.f89463w.setVisibility(0);
            wu0.f fVar = new wu0.f();
            fVar.f417286g = vj0.b.D();
            fVar.f417285f = gm1.q.m(this.f89449g.B);
            fVar.f417281b = true;
            fVar.f417280a = true;
            vu0.a.b().h(this.f89449g.B, this.f89463w, fVar.a());
        }
        if (x8.K0(this.f89449g.A)) {
            this.f89462v.setVisibility(8);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftReceiveUI", "descIconUrl is null", null);
        } else {
            this.f89462v.setVisibility(0);
            this.f89462v.setText(this.f89449g.A);
            if (x8.K0(this.f89449g.E)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftReceiveUI", "cardGiftInfo.descriptionTitleColor is empty", null);
            } else {
                this.f89462v.setTextColor(x8.e(this.f89449g.E, getResources().getColor(R.color.a0c)));
            }
        }
        if (x8.K0(this.f89449g.F)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftReceiveUI", "cardGiftInfo.cardTitleColor is empty", null);
        } else {
            this.f89464x.setTextColor(x8.e(this.f89449g.F, getResources().getColor(R.color.a0c)));
        }
        if (x8.K0(this.f89449g.f89289r)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftReceiveUI", "cardLogoLUrl is null", null);
        } else {
            wu0.f fVar2 = new wu0.f();
            fVar2.f417286g = vj0.b.D();
            fVar2.f417285f = gm1.q.m(this.f89449g.f89289r);
            fVar2.f417299t = true;
            fVar2.f417281b = true;
            fVar2.f417280a = true;
            fVar2.f417295p = new ColorDrawable(um1.a0.d("#CCCCCC"));
            vu0.a.b().h(this.f89449g.f89289r, this.B, fVar2.a());
        }
        if (x8.K0(this.f89449g.f89288q)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftReceiveUI", "cardBackgroundPicUrl is null", null);
            return;
        }
        wu0.f fVar3 = new wu0.f();
        fVar3.f417286g = vj0.b.D();
        fVar3.f417285f = gm1.q.m(this.f89449g.f89288q);
        fVar3.f417281b = true;
        fVar3.f417280a = true;
        fVar3.f417295p = new ColorDrawable(um1.a0.d("#CCCCCC"));
        fVar3.f417299t = true;
        fVar3.f417300u = is4.a.b(this, 8);
        vu0.a.b().h(this.f89449g.f89288q, this.A, fVar3.a());
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.pl;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f89451i = (ScrollView) findViewById(R.id.b_f);
        this.f89452m = (LinearLayout) findViewById(R.id.bci);
        this.f89453n = (ImageView) findViewById(R.id.hnq);
        this.f89454o = (TextView) findViewById(R.id.opr);
        this.f89455p = (TextView) findViewById(R.id.opq);
        this.f89457q = (ImageView) findViewById(R.id.hno);
        this.f89458r = (ImageView) findViewById(R.id.hnp);
        this.f89457q.setOnClickListener(this);
        this.f89459s = (LinearLayout) findViewById(R.id.bch);
        this.f89460t = (RelativeLayout) findViewById(R.id.agp);
        this.f89461u = (RelativeLayout) findViewById(R.id.agu);
        this.f89462v = (TextView) findViewById(R.id.om_);
        this.f89464x = (TextView) findViewById(R.id.opl);
        this.f89463w = (ImageView) findViewById(R.id.hnk);
        this.f89466y = (TextView) findViewById(R.id.oq9);
        this.f89468z = (TextView) findViewById(R.id.oq_);
        this.A = (ImageView) findViewById(R.id.hlf);
        this.B = (ImageView) findViewById(R.id.hlg);
        this.A.setOnClickListener(this);
        this.C = findViewById(R.id.baq);
        this.D = (TextView) findViewById(R.id.opt);
        this.E = (LinearLayout) findViewById(R.id.bap);
        this.F = (ListView) findViewById(R.id.bar);
        this.G = (RelativeLayout) findViewById(R.id.b_5);
        this.H = (LinearLayout) findViewById(R.id.gs8);
        this.I = (ImageView) findViewById(R.id.hlk);
        this.f89446J = (TextView) findViewById(R.id.on9);
        this.K = (LinearLayout) findViewById(R.id.gs7);
        this.Q = (ImageView) findViewById(R.id.hlj);
        this.R = (TextView) findViewById(R.id.on8);
        this.L = (TextView) findViewById(R.id.on7);
        this.M = (RelativeLayout) findViewById(R.id.b_y);
        this.N = (RelativeLayout) findViewById(R.id.haz);
        this.P = (ImageView) findViewById(R.id.oni);
        this.M.setOnClickListener(this);
        this.N.setOnClickListener(this);
        this.T = (TextView) findViewById(R.id.okq);
        this.U = (ListView) findViewById(R.id.c2);
        this.V = (RelativeLayout) findViewById(R.id.b_3);
        this.S = (Button) findViewById(R.id.bac);
        this.f89456p0 = (ProgressBar) findViewById(R.id.h_0);
        setActionbarColor(getResources().getColor(R.color.aaw));
        setMMTitle("");
        setBackBtn(new h1(this));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/CardGiftReceiveUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getId() == R.id.haz) {
            if (!x8.K0(this.f89449g.f89282i)) {
                Intent intent = new Intent(this, (Class<?>) CardGiftVideoUI.class);
                intent.putExtra("key_gift_into", this.f89449g);
                intent.putExtra("key_is_mute", false);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent);
                Collections.reverse(arrayList2);
                ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/CardGiftReceiveUI", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList2.get(0));
                ie0.a.f(this, "com/tencent/mm/plugin/card/ui/CardGiftReceiveUI", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                overridePendingTransition(0, 0);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13866, 3, this.f89448f, rj.v.a(this.f89447e));
            }
        } else if (view.getId() == R.id.b_y) {
            if (this.f89456p0.getVisibility() == 0) {
                ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardGiftReceiveUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            if (!x8.K0(this.f89449g.f89281h)) {
                Intent intent2 = new Intent(this, (Class<?>) CardGiftImageUI.class);
                intent2.putExtra("key_gift_into", this.f89449g);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(intent2);
                Collections.reverse(arrayList3);
                ie0.a.d(this, arrayList3.toArray(), "com/tencent/mm/plugin/card/ui/CardGiftReceiveUI", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList3.get(0));
                ie0.a.f(this, "com/tencent/mm/plugin/card/ui/CardGiftReceiveUI", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                overridePendingTransition(0, 0);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13866, 4, this.f89448f, rj.v.a(this.f89447e));
            }
        } else if (view.getId() == R.id.on5) {
            CardGiftInfo cardGiftInfo = this.f89449g;
            if (cardGiftInfo != null && cardGiftInfo.f89294w) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13866, 7, this.f89448f, rj.v.a(this.f89447e));
                if (!"cardhomepage/couponandgiftcard".equals(this.f89449g.V)) {
                    GotoCardHomePageEvent gotoCardHomePageEvent = new GotoCardHomePageEvent();
                    AppCompatActivity context = getContext();
                    bh bhVar = gotoCardHomePageEvent.f51772g;
                    bhVar.f212420a = context;
                    bhVar.f212421b = 2;
                    gotoCardHomePageEvent.e();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftReceiveUI", "enter to cardhome", null);
                } else if (((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_CARD_ENTRANCE_SWITCH_V2_BOOLEAN_SYNC, Boolean.TRUE)).booleanValue()) {
                    Intent intent3 = new Intent();
                    intent3.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1);
                    oq4.l.j(getContext(), "card", ".ui.v3.CouponCardListUI", intent3, null);
                } else {
                    GotoCardHomePageEvent gotoCardHomePageEvent2 = new GotoCardHomePageEvent();
                    gotoCardHomePageEvent2.f51772g.f212420a = getContext();
                    gotoCardHomePageEvent2.e();
                }
                finish();
                overridePendingTransition(0, 0);
            }
        } else if (view.getId() == R.id.on6) {
            if (!TextUtils.isEmpty(this.f89449g.R) && !TextUtils.isEmpty(this.f89449g.S)) {
                int intExtra = getIntent().getIntExtra("key_from_appbrand_type", 0);
                CardGiftInfo cardGiftInfo2 = this.f89449g;
                um1.d.d(cardGiftInfo2.H, cardGiftInfo2.R, cardGiftInfo2.S, 1062, intExtra);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13866, 8, this.f89448f, rj.v.a(this.f89447e));
            } else if (!x8.K0(this.f89449g.f89276J)) {
                um1.d.j(this, this.f89449g.f89276J, 0);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13866, 8, this.f89448f, rj.v.a(this.f89447e));
            }
        } else if (view.getId() == R.id.hlf || view.getId() == R.id.hno) {
            if (x8.K0(this.f89449g.K) || x8.K0(this.f89449g.L)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardGiftReceiveUI", "cardGiftInfo.userCardId is null", null);
            } else {
                LinkedList linkedList = new LinkedList();
                es esVar = new es();
                CardGiftInfo cardGiftInfo3 = this.f89449g;
                esVar.f398452d = cardGiftInfo3.K;
                esVar.f398453e = cardGiftInfo3.L;
                linkedList.add(esVar);
                String stringExtra = getIntent().getStringExtra("key_template_id");
                o06 o06Var = new o06();
                o06Var.f406176d = stringExtra;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftReceiveUI", "doBatchGetCardItemByTpInfo templateId:%s", stringExtra);
                rg0.j1.n().f345592b.g(new gm1.b0(linkedList, o06Var, 27));
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13866, 9, this.f89448f, rj.v.a(this.f89447e));
            }
        } else if (view.getId() == R.id.opt) {
            if (this.F.getVisibility() == 0) {
                this.F.setVisibility(8);
                this.D.setText("\u67e5\u770b\u5168\u90e8");
            } else {
                this.F.setVisibility(0);
                this.D.setText("\u6536\u8d77");
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardGiftReceiveUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f89448f = getIntent().getStringExtra("key_order_id");
        this.f89447e = getIntent().getIntExtra("key_biz_uin", -1);
        this.f89449g = (CardGiftInfo) getIntent().getParcelableExtra("key_gift_into");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftReceiveUI", "onCreate, orderId:%s, bizUin:%s", this.f89448f, Integer.valueOf(this.f89447e));
        initView();
        rg0.j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.webview.c0.CTRL_INDEX, this);
        rg0.j1.n().f345592b.a(1099, this);
        um1.c.b(this.f89467y0);
        if (this.f89449g != null) {
            L6();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftReceiveUI", "cardGiftInfo is null, sync GiftCard from serve", null);
        if (this.f89447e == -1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardGiftReceiveUI", "NetSceneGetCardGiftInfo, bizUin is -1, fail!", null);
            return;
        }
        if (this.f89448f == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardGiftReceiveUI", "NetSceneGetCardGiftInfo, orderId is null, fail", null);
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardGiftReceiveUI", "doNetSceneGetCardGiftInfo", null);
        rg0.j1.n().f345592b.g(new gm1.g0(this.f89447e, this.f89448f));
        com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(getContext(), null, getString(R.string.ggc), true, true, new i1(this));
        this.f89450h = r3VarP;
        if (r3VarP != null) {
            r3VarP.show();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rg0.j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.webview.c0.CTRL_INDEX, this);
        rg0.j1.n().f345592b.s(1099, this);
        um1.c.c(this.f89467y0);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f89450h;
        if (r3Var != null && r3Var.isShowing()) {
            this.f89450h.dismiss();
        }
        if (i16 != 0 || i17 != 0) {
            if (n1Var instanceof gm1.g0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardGiftReceiveUI", "NetSceneGetCardGiftInfo onSceneEnd fail, errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
                um1.r.e(this, str, true);
                return;
            } else {
                if (n1Var instanceof gm1.b0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardGiftReceiveUI", ", NetSceneBatchGetCardItemByTpInfo onSceneEnd fail return!  errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
                    return;
                }
                return;
            }
        }
        if (n1Var instanceof gm1.g0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftReceiveUI", "card gift info cgi success!", null);
            this.f89449g = ((gm1.g0) n1Var).f254417f;
            L6();
            return;
        }
        if (n1Var instanceof gm1.b0) {
            Intent intent = new Intent(this, (Class<?>) CardDetailUI.class);
            LinkedList linkedList = ((gm1.b0) n1Var).f254389f;
            if (linkedList == null || linkedList.size() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardGiftReceiveUI", "NetSceneBatchGetCardItemByTpInfo resp cardinfo list  size is null or empty!", null);
                return;
            }
            cm1.j jVar = (cm1.j) linkedList.get(0);
            if (jVar == null || !(jVar instanceof CardInfo)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardGiftReceiveUI", "NetSceneBatchGetCardItemByTpInfo resp cardInfo  is null!", null);
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                arrayList.add((CardInfo) it.next());
            }
            intent.putExtra("key_card_info", (CardInfo) jVar);
            intent.putExtra("key_previous_scene", 27);
            intent.putExtra("key_from_scene", 27);
            intent.putExtra("key_from_appbrand_type", intent.getIntExtra("key_from_appbrand_type", 0));
            intent.putExtra("key_card_git_info", this.f89449g);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/CardGiftReceiveUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList2.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/card/ui/CardGiftReceiveUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }
}
