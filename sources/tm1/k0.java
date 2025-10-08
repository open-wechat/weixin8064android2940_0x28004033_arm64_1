package tm1;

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
import wq4.s20;

/* loaded from: classes13.dex */
public class k0 implements cm1.k {

    /* renamed from: a, reason: collision with root package name */
    public Context f365818a;

    /* renamed from: b, reason: collision with root package name */
    public BaseAdapter f365819b;

    /* renamed from: c, reason: collision with root package name */
    public final int f365820c;

    /* renamed from: d, reason: collision with root package name */
    public final int f365821d;

    /* renamed from: e, reason: collision with root package name */
    public final int f365822e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f365823f = new LinkedList();

    public k0(Context context, BaseAdapter baseAdapter) throws Resources.NotFoundException {
        this.f365818a = context;
        this.f365819b = baseAdapter;
        this.f365820c = context.getResources().getDimensionPixelSize(R.dimen.j_);
        this.f365821d = this.f365818a.getResources().getDimensionPixelSize(R.dimen.f36695hx);
        this.f365822e = this.f365818a.getResources().getDimensionPixelOffset(R.dimen.f36991qj);
        this.f365818a.getResources().getDimensionPixelOffset(R.dimen.f36992qk);
    }

    @Override // cm1.k
    public View a(int i16, View view, ViewGroup viewGroup, cm1.j jVar) {
        j0 j0Var;
        View viewInflate;
        RelativeLayout relativeLayout;
        String strA;
        boolean z16;
        LinkedList linkedList;
        TextView textView;
        if (view == null) {
            int itemViewType = this.f365819b.getItemViewType(i16);
            if (itemViewType != 0) {
                viewInflate = (itemViewType == 1 || itemViewType != 2) ? View.inflate(this.f365818a, R.layout.f44434qf, null) : View.inflate(this.f365818a, R.layout.f44439qk, null);
            } else {
                viewInflate = View.inflate(this.f365818a, R.layout.f44436qh, null);
                if (jVar.g().equals("PRIVATE_TICKET_TITLE")) {
                    TextView textView2 = (TextView) viewInflate.findViewById(R.id.bag);
                    if (textView2 != null) {
                        textView2.setText(this.f365818a.getString(R.string.f46789aw1));
                    }
                } else if (jVar.g().equals("PRIVATE_INVOICE_TITLE") && (textView = (TextView) viewInflate.findViewById(R.id.bag)) != null) {
                    textView.setText(this.f365818a.getString(R.string.ate));
                }
            }
            j0Var = new j0(this);
            if (jVar.g().equals("PRIVATE_TICKET_TITLE") || jVar.g().equals("PRIVATE_INVOICE_TITLE")) {
                j0Var.f365807h = (TextView) viewInflate.findViewById(R.id.bag);
            } else if (jVar.v0()) {
                j0Var.f365812m = (TextView) viewInflate.findViewById(R.id.ban);
                j0Var.f365813n = (TextView) viewInflate.findViewById(R.id.baj);
                j0Var.f365814o = (TextView) viewInflate.findViewById(R.id.bal);
                j0Var.f365815p = (TextView) viewInflate.findViewById(R.id.bam);
            } else {
                j0Var.f365800a = (RelativeLayout) viewInflate.findViewById(R.id.b99);
                j0Var.f365801b = (ImageView) viewInflate.findViewById(R.id.b_w);
                j0Var.f365802c = viewInflate.findViewById(R.id.bcn);
                j0Var.f365803d = (ImageView) viewInflate.findViewById(R.id.bcm);
                j0Var.f365804e = (TextView) viewInflate.findViewById(R.id.b8b);
                j0Var.f365805f = (TextView) viewInflate.findViewById(R.id.f40262bb0);
                j0Var.f365806g = (TextView) viewInflate.findViewById(R.id.f40263bb1);
                j0Var.f365809j = (ImageView) viewInflate.findViewById(R.id.f40249b85);
                j0Var.f365810k = (ImageView) viewInflate.findViewById(R.id.b87);
                j0Var.f365811l = (ImageView) viewInflate.findViewById(R.id.b86);
                j0Var.f365808i = (LinearLayout) viewInflate.findViewById(R.id.bbr);
            }
            viewInflate.setTag(j0Var);
        } else {
            j0Var = (j0) view.getTag();
            if (j0Var.f365807h != null) {
                if (jVar.g().equals("PRIVATE_TICKET_TITLE")) {
                    j0Var.f365807h.setText(this.f365818a.getString(R.string.f46789aw1));
                } else {
                    j0Var.f365807h.setText(this.f365818a.getString(R.string.ate));
                }
            }
            viewInflate = view;
        }
        if (j0Var.f365805f != null) {
            j0Var.f365805f.setTextSize(0, this.f365818a.getResources().getDimension(R.dimen.f36391q));
        }
        boolean zC = jVar.c();
        int i17 = this.f365822e;
        if (zC) {
            if (jVar.g().equals("PRIVATE_TICKET_TITLE")) {
                j0Var.f365807h.setText(this.f365818a.getString(R.string.f46789aw1));
            } else if (jVar.g().equals("PRIVATE_INVOICE_TITLE")) {
                j0Var.f365807h.setText(this.f365818a.getString(R.string.ate));
            } else if (jVar.v0()) {
                LinkedList linkedList2 = jVar.x0().f397578s;
                j0Var.f365812m.setText(((s20) linkedList2.get(0)).f409522e);
                j0Var.f365814o.setText(((s20) linkedList2.get(1)).f409522e);
                LinkedList linkedList3 = jVar.q0().f416324q;
                j0Var.f365815p.setText(String.format(this.f365818a.getString(R.string.atm), ((s20) linkedList3.get(0)).f409522e));
                if (linkedList3.size() >= 2) {
                    j0Var.f365813n.setText(((s20) linkedList3.get(1)).f409522e);
                }
            } else {
                if (this.f365819b.getItem(i16) instanceof CardInfo) {
                    CardInfo cardInfo = (CardInfo) this.f365819b.getItem(i16);
                    if (!cardInfo.field_card_id.equals("PRIVATE_TICKET_TITLE") && !cardInfo.field_card_id.equals("PRIVATE_INVOICE_TITLE")) {
                        int i18 = cardInfo.field_stickyIndex;
                        if (i18 % 10 != 0) {
                            if (i18 > 0) {
                                strA = um1.w.a(this.f365818a, i18, cardInfo);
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
                            int i19 = 0;
                            while (true) {
                                int childCount = j0Var.f365808i.getChildCount();
                                linkedList = this.f365823f;
                                if (i19 >= childCount) {
                                    break;
                                }
                                linkedList.add((CardTagTextView) j0Var.f365808i.getChildAt(i19));
                                i19++;
                            }
                            j0Var.f365808i.removeAllViews();
                            j0Var.f365808i.setVisibility(0);
                            CardTagTextView cardTagTextView = linkedList.size() == 0 ? new CardTagTextView(this.f365818a) : (CardTagTextView) linkedList.removeFirst();
                            int i26 = this.f365821d;
                            int i27 = this.f365820c;
                            cardTagTextView.setPadding(i26, i27, i26, i27);
                            cardTagTextView.setGravity(17);
                            cardTagTextView.setMinWidth(this.f365818a.getResources().getDimensionPixelSize(R.dimen.f36997qp));
                            cardTagTextView.setMinHeight(this.f365818a.getResources().getDimensionPixelSize(R.dimen.f36996qo));
                            if (cardInfo.o()) {
                                cardTagTextView.setTextColor(is4.a.d(this.f365818a, R.color.f36366ab0));
                                cardTagTextView.setFillColor(is4.a.d(this.f365818a, R.color.f35629hc));
                            } else {
                                cardTagTextView.setTextColor(is4.a.d(this.f365818a, R.color.f36137vo));
                                cardTagTextView.setFillColor(0);
                            }
                            cardTagTextView.setText(strA);
                            cardTagTextView.setTextSize(1, 10.0f);
                            j0Var.f365808i.addView(cardTagTextView);
                        } else {
                            j0Var.f365808i.setVisibility(8);
                        }
                    }
                }
                j0Var.f365800a.setVisibility(0);
                j0Var.f365801b.setVisibility(0);
                j0Var.f365805f.setVisibility(0);
                j0Var.f365806g.setVisibility(8);
                j0Var.f365804e.setVisibility(0);
                j0Var.f365804e.setText(jVar.x0().f397568m);
                j0Var.f365805f.setText(jVar.x0().f397569n);
                if (jVar.W()) {
                    View view2 = j0Var.f365802c;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardTicketViewProxy", "updateView", "(ILcom/tencent/mm/plugin/card/ui/view/CardTicketViewProxy$ViewHolder;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/card/ui/view/CardTicketViewProxy", "updateView", "(ILcom/tencent/mm/plugin/card/ui/view/CardTicketViewProxy$ViewHolder;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    j0Var.f365801b.setVisibility(4);
                    ImageView imageView = j0Var.f365803d;
                    if (TextUtils.isEmpty(jVar.x0().C)) {
                        um1.g0.d(this.f365818a, imageView, R.drawable.bz6, um1.a0.d(jVar.x0().f397571p));
                    } else {
                        um1.g0.c(this.f365818a, imageView, jVar.x0().C, this.f365818a.getResources().getDimensionPixelSize(R.dimen.f36999qr), R.drawable.bz6, false, um1.a0.d(jVar.x0().f397571p));
                    }
                } else {
                    View view3 = j0Var.f365802c;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/view/CardTicketViewProxy", "updateView", "(ILcom/tencent/mm/plugin/card/ui/view/CardTicketViewProxy$ViewHolder;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/card/ui/view/CardTicketViewProxy", "updateView", "(ILcom/tencent/mm/plugin/card/ui/view/CardTicketViewProxy$ViewHolder;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    j0Var.f365801b.setVisibility(0);
                    um1.g0.b(j0Var.f365801b, jVar.x0().f397562e, this.f365818a.getResources().getDimensionPixelSize(R.dimen.f36999qr), R.drawable.cbt, true);
                }
                if (jVar.o()) {
                    if (x8.K0(jVar.q0().A)) {
                        j0Var.f365800a.setBackgroundDrawable(um1.a0.n(this.f365818a, um1.a0.d(jVar.x0().f397571p), i17));
                        j0Var.f365809j.setVisibility(8);
                        j0Var.f365810k.setVisibility(8);
                        j0Var.f365811l.setVisibility(0);
                    } else {
                        j0Var.f365800a.setBackgroundDrawable(this.f365818a.getResources().getDrawable(R.drawable.f37912l0));
                        j0Var.f365809j.setVisibility(0);
                        j0Var.f365810k.setVisibility(0);
                        ImageView imageView2 = j0Var.f365809j;
                        String str = jVar.q0().A;
                        wu0.f fVar = new wu0.f();
                        fVar.f417286g = vj0.b.D();
                        fVar.f417285f = gm1.q.m(str);
                        fVar.f417281b = true;
                        fVar.f417301v = true;
                        fVar.f417280a = true;
                        fVar.f417294o = R.drawable.f37912l0;
                        fVar.f417290k = is4.a.h(this.f365818a, R.dimen.f36992qk);
                        fVar.f417289j = is4.a.B(this.f365818a);
                        vu0.a.b().h(str, imageView2, fVar.a());
                        imageView2.setImageMatrix(new Matrix());
                        j0Var.f365811l.setVisibility(8);
                    }
                    j0Var.f365804e.setTextColor(this.f365818a.getResources().getColor(R.color.f36366ab0));
                    j0Var.f365805f.setTextColor(this.f365818a.getResources().getColor(R.color.f36366ab0));
                } else {
                    j0Var.f365811l.setVisibility(8);
                    j0Var.f365809j.setVisibility(8);
                    j0Var.f365810k.setVisibility(8);
                    j0Var.f365800a.setBackgroundDrawable(this.f365818a.getResources().getDrawable(R.drawable.f37912l0));
                    j0Var.f365805f.setTextColor(this.f365818a.getResources().getColor(R.color.f35619h1));
                    j0Var.f365804e.setTextColor(this.f365818a.getResources().getColor(R.color.f35619h1));
                }
            }
        } else if (!jVar.g().equals("PRIVATE_TICKET_TITLE") && !jVar.g().equals("PRIVATE_INVOICE_TITLE") && !jVar.v0()) {
            j0Var.f365801b.setVisibility(8);
            j0Var.f365805f.setVisibility(8);
            j0Var.f365804e.setVisibility(8);
            j0Var.f365808i.setVisibility(8);
            j0Var.f365806g.setVisibility(0);
            Context context = this.f365818a;
            j0Var.f365800a.setBackgroundDrawable(um1.a0.n(context, context.getResources().getColor(R.color.f35628hb), i17));
            j0Var.f365806g.setText(this.f365818a.getResources().getString(R.string.auh));
        }
        if (!jVar.g().equals("PRIVATE_TICKET_TITLE") && !jVar.g().equals("PRIVATE_INVOICE_TITLE") && !jVar.v0()) {
            int i28 = jVar.x0().f397566i;
            if (i16 != this.f365819b.getCount() - 1 || (relativeLayout = j0Var.f365800a) == null) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) j0Var.f365800a.getLayoutParams();
                if (layoutParams.bottomMargin != 0) {
                    layoutParams.bottomMargin = 0;
                    j0Var.f365800a.setLayoutParams(layoutParams);
                }
            } else {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) relativeLayout.getLayoutParams();
                if (layoutParams2.bottomMargin != this.f365818a.getResources().getDimensionPixelOffset(R.dimen.f36688hq)) {
                    layoutParams2.bottomMargin = this.f365818a.getResources().getDimensionPixelOffset(R.dimen.f36688hq);
                    j0Var.f365800a.setLayoutParams(layoutParams2);
                }
            }
        }
        return viewInflate;
    }

    @Override // cm1.k
    public void release() {
        this.f365818a = null;
        this.f365819b = null;
        LinkedList linkedList = this.f365823f;
        if (linkedList != null) {
            linkedList.clear();
        }
    }
}
