package pm1;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.widget.CardTagTextView;
import com.tencent.mm.sdk.platformtools.x8;
import gm1.t0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import um1.a0;
import um1.g0;
import wq4.s20;
import wq4.t66;
import x90.x;

/* loaded from: classes13.dex */
public class u implements cm1.k {

    /* renamed from: a, reason: collision with root package name */
    public Context f328793a;

    /* renamed from: b, reason: collision with root package name */
    public BaseAdapter f328794b;

    /* renamed from: c, reason: collision with root package name */
    public long f328795c = 0;

    /* renamed from: d, reason: collision with root package name */
    public long f328796d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final int f328797e;

    /* renamed from: f, reason: collision with root package name */
    public final int f328798f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f328799g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f328800h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f328801i;

    /* renamed from: j, reason: collision with root package name */
    public final LinkedList f328802j;

    public u(Context context, BaseAdapter baseAdapter) {
        ArrayList arrayList = new ArrayList();
        this.f328799g = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f328800h = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.f328801i = arrayList3;
        this.f328802j = new LinkedList();
        this.f328793a = context;
        this.f328794b = baseAdapter;
        this.f328797e = context.getResources().getDimensionPixelSize(R.dimen.f36709ib);
        this.f328798f = this.f328793a.getResources().getDimensionPixelSize(R.dimen.f36695hx);
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
    }

    @Override // cm1.k
    public View a(int i16, View view, ViewGroup viewGroup, cm1.j jVar) throws Resources.NotFoundException {
        t tVar;
        View viewInflate;
        RelativeLayout relativeLayout;
        LinkedList linkedList;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (view == null) {
            viewInflate = View.inflate(this.f328793a, R.layout.f44458r3, null);
            tVar = new t(this);
            tVar.f328781a = (LinearLayout) viewInflate.findViewById(R.id.bc9);
            tVar.f328782b = (TextView) viewInflate.findViewById(R.id.f40260ba4);
            tVar.f328783c = (TextView) viewInflate.findViewById(R.id.ba_);
            tVar.f328784d = (RelativeLayout) viewInflate.findViewById(R.id.b99);
            tVar.f328785e = (ImageView) viewInflate.findViewById(R.id.b_w);
            tVar.f328786f = (TextView) viewInflate.findViewById(R.id.b8b);
            tVar.f328787g = (TextView) viewInflate.findViewById(R.id.f40262bb0);
            tVar.f328791k = viewInflate.findViewById(R.id.bad);
            tVar.f328788h = (TextView) viewInflate.findViewById(R.id.nrk);
            tVar.f328789i = (TextView) viewInflate.findViewById(R.id.b7s);
            tVar.f328790j = (TextView) viewInflate.findViewById(R.id.f40263bb1);
            tVar.f328792l = (TextView) viewInflate.findViewById(R.id.b9c);
            tVar.f328788h.setEllipsize(TextUtils.TruncateAt.MIDDLE);
            viewInflate.setTag(tVar);
        } else {
            tVar = (t) view.getTag();
            viewInflate = view;
        }
        cm1.j jVar2 = (cm1.j) this.f328794b.getItem(i16);
        int iG = jVar2.G();
        if (nm1.f.a(jVar2.G()) && (i16 != 0 ? iG != ((cm1.j) this.f328794b.getItem(i16 + (-1))).G() : !TextUtils.isEmpty(jVar2.A(iG)))) {
            tVar.f328782b.setVisibility(0);
            tVar.f328782b.setText(jVar2.A(iG));
            if (TextUtils.isEmpty(jVar2.v(iG))) {
                tVar.f328783c.setVisibility(8);
            } else {
                tVar.f328783c.setVisibility(0);
                tVar.f328783c.setText(jVar2.v(iG));
            }
        } else {
            tVar.f328782b.setVisibility(8);
            tVar.f328783c.setVisibility(8);
            tVar.f328782b.setText("");
        }
        if (jVar.c()) {
            tVar.f328785e.setVisibility(0);
            tVar.f328786f.setVisibility(0);
            tVar.f328781a.setVisibility(0);
            tVar.f328787g.setVisibility(0);
            tVar.f328792l.setVisibility(0);
            View view2 = tVar.f328791k;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/card/sharecard/ui/ShareCardViewProxy", "updateView", "(ILcom/tencent/mm/plugin/card/sharecard/ui/ShareCardViewProxy$ViewHolder;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/card/sharecard/ui/ShareCardViewProxy", "updateView", "(ILcom/tencent/mm/plugin/card/sharecard/ui/ShareCardViewProxy$ViewHolder;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            tVar.f328788h.setVisibility(0);
            tVar.f328789i.setVisibility(0);
            tVar.f328790j.setVisibility(8);
            tVar.f328786f.setText(jVar.x0().f397568m);
            if (!jVar.W()) {
                tVar.f328787g.setText(jVar.x0().f397569n);
            } else if (jVar.x0().f397578s != null && jVar.x0().f397578s.size() == 1) {
                tVar.f328787g.setText(((s20) jVar.x0().f397578s.get(0)).f409521d);
            } else if (jVar.x0().f397578s != null && jVar.x0().f397578s.size() == 2) {
                tVar.f328787g.setText(((s20) jVar.x0().f397578s.get(0)).f409521d + "-" + ((s20) jVar.x0().f397578s.get(1)).f409521d);
            }
            g0.b(tVar.f328785e, jVar.x0().f397562e, this.f328793a.getResources().getDimensionPixelSize(R.dimen.f36999qr), R.drawable.cbt, true);
            tVar.f328786f.setTextColor(this.f328793a.getResources().getColor(R.color.f35619h1));
            String strF = jVar.f();
            Map map = (Map) t0.ga().a("key_share_card_annoucement_map");
            String str = map == null ? "" : (String) map.get(strF);
            if (TextUtils.isEmpty(str)) {
                tVar.f328789i.setText("");
            } else {
                tVar.f328789i.setText(str);
            }
            String strF2 = jVar.f();
            Map map2 = (Map) t0.ga().a("key_share_card_username_map");
            String str2 = map2 == null ? "" : (String) map2.get(strF2);
            boolean zA = nm1.f.a(jVar.G());
            if (!TextUtils.isEmpty(str2) && zA) {
                TextView textView = tVar.f328788h;
                x xVar = (x) n0.c(x.class);
                Context context = this.f328793a;
                textView.setText(((w90.e) xVar).Ia(context, str2, context.getResources().getDimensionPixelOffset(R.dimen.f36741j9)));
            } else if (TextUtils.isEmpty(jVar.a())) {
                tVar.f328788h.setText("");
            } else {
                String strP = a0.p(jVar.a());
                if (TextUtils.isEmpty(strP)) {
                    tVar.f328788h.setText("");
                } else {
                    String string = this.f328793a.getResources().getString(R.string.f46787av4, strP);
                    TextView textView2 = tVar.f328788h;
                    x xVar2 = (x) n0.c(x.class);
                    Context context2 = this.f328793a;
                    textView2.setText(((w90.e) xVar2).Ia(context2, string, context2.getResources().getDimensionPixelOffset(R.dimen.f36741j9)));
                }
            }
            int iD = nm1.f.d(jVar.f());
            if (iD <= 1 || !zA) {
                tVar.f328792l.setVisibility(8);
            } else {
                tVar.f328792l.setText("X" + iD);
                tVar.f328792l.setVisibility(0);
            }
            if ((jVar.x0().N == null || x8.L0(jVar.x0().N.f401629e)) && !nm1.f.m(jVar.f())) {
                tVar.f328781a.setVisibility(8);
            } else {
                tVar.f328781a.setVisibility(0);
                int i17 = 0;
                while (true) {
                    int childCount = tVar.f328781a.getChildCount();
                    linkedList = this.f328802j;
                    if (i17 >= childCount) {
                        break;
                    }
                    linkedList.add((CardTagTextView) tVar.f328781a.getChildAt(i17));
                    i17++;
                }
                tVar.f328781a.removeAllViews();
                boolean zM = nm1.f.m(jVar.f());
                int i18 = this.f328797e;
                int i19 = this.f328798f;
                if (zM) {
                    CardTagTextView cardTagTextView = linkedList.size() == 0 ? new CardTagTextView(this.f328793a) : (CardTagTextView) linkedList.removeFirst();
                    cardTagTextView.setPadding(i19, i18, i19, i18);
                    cardTagTextView.setTextColor(this.f328793a.getResources().getColor(R.color.a2y));
                    cardTagTextView.setText(this.f328793a.getString(R.string.ave));
                    cardTagTextView.setTextSize(12.0f);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.rightMargin = this.f328793a.getResources().getDimensionPixelOffset(R.dimen.f36688hq);
                    tVar.f328781a.addView(cardTagTextView, layoutParams);
                }
                if (jVar.x0().N != null && !x8.L0(jVar.x0().N.f401629e)) {
                    Iterator it = jVar.x0().N.f401629e.iterator();
                    while (it.hasNext()) {
                        t66 t66Var = (t66) it.next();
                        CardTagTextView cardTagTextView2 = linkedList.size() == 0 ? new CardTagTextView(this.f328793a) : (CardTagTextView) linkedList.removeFirst();
                        cardTagTextView2.setPadding(i19, i18, i19, i18);
                        cardTagTextView2.setTextColor(a0.d(t66Var.f410524e));
                        cardTagTextView2.setText(t66Var.f410523d);
                        cardTagTextView2.setTextSize(12.0f);
                        tVar.f328781a.addView(cardTagTextView2);
                    }
                }
            }
        } else {
            tVar.f328785e.setVisibility(8);
            tVar.f328786f.setVisibility(8);
            tVar.f328781a.setVisibility(8);
            tVar.f328787g.setVisibility(8);
            tVar.f328792l.setVisibility(8);
            View view3 = tVar.f328791k;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/card/sharecard/ui/ShareCardViewProxy", "updateView", "(ILcom/tencent/mm/plugin/card/sharecard/ui/ShareCardViewProxy$ViewHolder;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/card/sharecard/ui/ShareCardViewProxy", "updateView", "(ILcom/tencent/mm/plugin/card/sharecard/ui/ShareCardViewProxy$ViewHolder;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            tVar.f328788h.setVisibility(8);
            tVar.f328789i.setVisibility(8);
            tVar.f328790j.setVisibility(0);
            tVar.f328790j.setText(this.f328793a.getResources().getString(R.string.auh));
        }
        if (i16 != this.f328794b.getCount() - 1 || (relativeLayout = tVar.f328784d) == null) {
            RelativeLayout relativeLayout2 = tVar.f328784d;
            if (relativeLayout2 != null) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) relativeLayout2.getLayoutParams();
                if (layoutParams2.bottomMargin != 0) {
                    layoutParams2.bottomMargin = 0;
                    tVar.f328784d.setLayoutParams(layoutParams2);
                }
            }
        } else {
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) relativeLayout.getLayoutParams();
            if (layoutParams3.bottomMargin != this.f328793a.getResources().getDimensionPixelOffset(R.dimen.f36688hq)) {
                layoutParams3.bottomMargin = this.f328793a.getResources().getDimensionPixelOffset(R.dimen.f36688hq);
                tVar.f328784d.setLayoutParams(layoutParams3);
            }
        }
        this.f328795c += System.currentTimeMillis() - jCurrentTimeMillis;
        this.f328796d++;
        ArrayList arrayList3 = this.f328800h;
        if (!arrayList3.contains(jVar.g())) {
            arrayList3.add(jVar.g());
            this.f328801i.add(jVar.f());
            this.f328799g.add(Integer.valueOf(i16));
        }
        return viewInflate;
    }

    @Override // cm1.k
    public void release() {
        this.f328793a = null;
        this.f328794b = null;
        if (this.f328796d > 0) {
            ArrayList arrayList = new ArrayList();
            IDKey iDKey = new IDKey();
            iDKey.SetID(281);
            iDKey.SetKey(5);
            iDKey.SetValue(1L);
            IDKey iDKey2 = new IDKey();
            iDKey2.SetID(281);
            iDKey2.SetKey(6);
            iDKey2.SetValue((int) (this.f328795c / this.f328796d));
            arrayList.add(iDKey);
            arrayList.add(iDKey2);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.j(arrayList, true, false);
        }
        ArrayList arrayList2 = this.f328799g;
        int size = arrayList2.size();
        ArrayList arrayList3 = this.f328800h;
        int size2 = arrayList3.size();
        ArrayList arrayList4 = this.f328801i;
        if (size == size2 && arrayList3.size() == arrayList4.size() && arrayList2.size() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (int i16 = 0; i16 < arrayList2.size(); i16++) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13220, arrayList4.get(i16), arrayList3.get(i16), arrayList2.get(i16), Long.valueOf(jCurrentTimeMillis));
            }
        }
        arrayList2.clear();
        arrayList3.clear();
        arrayList4.clear();
        LinkedList linkedList = this.f328802j;
        if (linkedList != null) {
            linkedList.clear();
        }
    }
}
