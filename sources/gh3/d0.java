package gh3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.modelimage.o2;
import com.tencent.mm.plugin.readerapp.ui.ReaderAppUI;
import com.tencent.mm.pluginsdk.ui.i0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.ba;
import nt0.da;
import qp4.m1;
import rg0.j1;
import rj1.c1;
import sj1.f0;
import tw4.t4;
import xp4.l0;
import xp4.m0;

/* loaded from: classes7.dex */
public class d0 extends a {
    public final int A;
    public final /* synthetic */ ReaderAppUI B;

    /* renamed from: o, reason: collision with root package name */
    public final Context f247149o;

    /* renamed from: p, reason: collision with root package name */
    public int f247150p;

    /* renamed from: q, reason: collision with root package name */
    public int f247151q;

    /* renamed from: r, reason: collision with root package name */
    public final int f247152r;

    /* renamed from: s, reason: collision with root package name */
    public final int f247153s;

    /* renamed from: t, reason: collision with root package name */
    public final int f247154t;

    /* renamed from: u, reason: collision with root package name */
    public final int f247155u;

    /* renamed from: v, reason: collision with root package name */
    public final int f247156v;

    /* renamed from: w, reason: collision with root package name */
    public final int f247157w;

    /* renamed from: x, reason: collision with root package name */
    public final int f247158x;

    /* renamed from: y, reason: collision with root package name */
    public final int f247159y;

    /* renamed from: z, reason: collision with root package name */
    public final int f247160z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(ReaderAppUI readerAppUI, Context context, String str) {
        super(context, str);
        this.B = readerAppUI;
        this.f247152r = 0;
        this.f247153s = 0;
        this.f247154t = 0;
        this.f247155u = 0;
        this.f247156v = 0;
        this.f247157w = 0;
        this.f247160z = 1;
        this.A = 2;
        this.f247149o = context;
        this.f247150p = 3;
        this.f247151q = fh3.d0.ga().s0(readerAppUI.f145844i);
        this.f247153s = context.getResources().getDimensionPixelSize(R.dimen.f36735j3);
        this.f247154t = context.getResources().getDimensionPixelSize(R.dimen.f36677hf);
        this.f247152r = context.getResources().getDimensionPixelSize(R.dimen.f36380f);
        this.f247155u = context.getResources().getDimensionPixelSize(R.dimen.f36695hx);
        this.f247158x = context.getResources().getDimensionPixelSize(R.dimen.f37045s1);
        this.f247159y = context.getResources().getDimensionPixelSize(R.dimen.f37043rz);
        int iE = yi1.e.f437041a.e(context);
        int iK = is4.a.k(context);
        iE = iE >= iK ? iK : iE;
        float f16 = ReaderAppUI.f145839v;
        this.f247156v = (int) ((iE - ((int) (28.0f * f16))) / 2.35d);
        this.f247157w = (((int) ((iE - (f16 * 52.0f)) / 2.0f)) * 4) / 3;
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        return cursor.getString(0);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        List listX = x(i16);
        if (x8.L0(listX)) {
            m2.e("MicroMsg.ReaderAppUI", "getItemViewType info is null", null);
            return 0;
        }
        ArrayList arrayList = (ArrayList) listX;
        ba baVar = (ba) arrayList.get(0);
        baVar.i();
        if (!(baVar.f314142u == 1) || arrayList.size() < 2) {
            return 0;
        }
        return this.f247160z;
    }

    @Override // android.widget.Adapter, com.tencent.mm.pluginsdk.ui.tools.l3
    public View getView(int i16, View view, ViewGroup viewGroup) throws Exception {
        View view2;
        a0 a0Var;
        ArrayList arrayList;
        a0 a0Var2;
        ReaderAppUI readerAppUI;
        boolean z16;
        Integer num;
        View view3;
        int i17;
        a0 a0Var3;
        View viewInflate;
        int itemViewType = getItemViewType(i16);
        int i18 = this.f247160z;
        int i19 = this.f247152r;
        int i26 = this.f247153s;
        Context context = this.f247149o;
        ReaderAppUI readerAppUI2 = this.B;
        if (itemViewType == i18) {
            if (view == null) {
                a0Var3 = new a0(this);
                viewInflate = View.inflate(context, R.layout.f45389cc2, null);
                a0Var3.f247121a = (TextView) viewInflate.findViewById(R.id.f43851pl0);
                a0Var3.f247133m = (ImageView) viewInflate.findViewById(R.id.a_4);
                a0Var3.f247134n = (TextView) viewInflate.findViewById(R.id.kbb);
                c0 c0Var = new c0(this);
                a0Var3.f247135o = c0Var;
                c0Var.f247140a = viewInflate.findViewById(R.id.ckt);
                a0Var3.f247135o.b();
                c0 c0Var2 = new c0(this);
                a0Var3.f247136p = c0Var2;
                c0Var2.f247140a = viewInflate.findViewById(R.id.cku);
                a0Var3.f247136p.b();
                viewInflate.setTag(a0Var3);
            } else {
                a0Var3 = (a0) view.getTag();
                viewInflate = view;
            }
            ArrayList arrayList2 = (ArrayList) x(i16);
            if (arrayList2.size() >= 2) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                View view4 = viewInflate;
                ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter", "getWeiShiView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewInflate.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter", "getWeiShiView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ba baVar = (ba) arrayList2.get(0);
                a0Var3.f247121a.setText(m1.f(context, baVar.f314123b, false));
                wu0.f fVar = new wu0.f();
                fVar.f417296q = R.drawable.bgo;
                fVar.f417282c = true;
                fVar.f417299t = true;
                vu0.a aVarB = vu0.a.b();
                String str = baVar.f314132k;
                if (str == null) {
                    str = "";
                }
                aVarB.h(str, a0Var3.f247133m, fVar.a());
                TextView textView = a0Var3.f247134n;
                String str2 = baVar.f314131j;
                textView.setText(str2 != null ? str2 : "");
                a0Var3.f247134n.getPaint().setFakeBoldText(true);
                i0 i0Var = readerAppUI2.f145848p;
                if (i0Var != null) {
                    a0Var3.f247121a.setTextColor(i0Var.f180417a);
                    i0 i0Var2 = readerAppUI2.f145848p;
                    if (i0Var2.f180418b) {
                        a0Var3.f247121a.setShadowLayer(2.0f, 1.2f, 1.2f, i0Var2.f180419c);
                    } else {
                        a0Var3.f247121a.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                    }
                    if (readerAppUI2.f145848p.f180420d) {
                        a0Var3.f247121a.setBackgroundResource(R.drawable.f37971mc);
                        a0Var3.f247121a.setPadding(i26, i19, i26, i19);
                    } else {
                        a0Var3.f247121a.setBackgroundColor(0);
                    }
                }
                ba baVar2 = (ba) arrayList2.get(1);
                a0Var3.f247135o.a(baVar, i16, baVar.f());
                a0Var3.f247136p.a(baVar2, i16, baVar.f());
            } else {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                View view5 = viewInflate;
                ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter", "getWeiShiView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewInflate.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter", "getWeiShiView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            return viewInflate;
        }
        if (view == null) {
            a0 a0Var4 = new a0(this);
            View viewInflate2 = View.inflate(context, R.layout.f45388cc1, null);
            a0Var4.f247121a = (TextView) viewInflate2.findViewById(R.id.ljh);
            a0Var4.f247128h = (ViewGroup) viewInflate2.findViewById(R.id.ljc);
            a0Var4.f247124d = viewInflate2.findViewById(R.id.f40146au4);
            a0Var4.f247123c = viewInflate2.findViewById(R.id.cks);
            a0Var4.f247131k = (ImageView) viewInflate2.findViewById(R.id.l3k);
            a0Var4.f247130j = (ImageView) viewInflate2.findViewById(R.id.cle);
            a0Var4.f247122b = (TextView) viewInflate2.findViewById(R.id.lji);
            a0Var4.f247125e = (ImageView) viewInflate2.findViewById(R.id.ljg);
            a0Var4.f247126f = (TextView) viewInflate2.findViewById(R.id.ljf);
            a0Var4.f247127g = viewInflate2.findViewById(R.id.f43540of5);
            a0Var4.f247129i = (MMNeat7extView) viewInflate2.findViewById(R.id.odc);
            a0Var4.f247132l = new ArrayList();
            viewInflate2.setTag(a0Var4);
            a0Var = a0Var4;
            view2 = viewInflate2;
        } else {
            view2 = view;
            a0Var = (a0) view.getTag();
        }
        Iterator it = ((ArrayList) a0Var.f247132l).iterator();
        while (it.hasNext()) {
            a0Var.f247128h.removeView(((z) it.next()).f247205a);
        }
        ((ArrayList) a0Var.f247132l).clear();
        List listX = x(i16);
        ArrayList arrayList5 = (ArrayList) listX;
        if (arrayList5.size() > 0) {
            int size = arrayList5.size();
            ba baVar3 = (ba) arrayList5.get(0);
            a0Var.f247121a.setText(m1.f(context, baVar3.f314123b, false));
            i0 i0Var3 = readerAppUI2.f145848p;
            if (i0Var3 != null) {
                a0Var.f247121a.setTextColor(i0Var3.f180417a);
                i0 i0Var4 = readerAppUI2.f145848p;
                if (i0Var4.f180418b) {
                    a0Var.f247121a.setShadowLayer(2.0f, 1.2f, 1.2f, i0Var4.f180419c);
                } else {
                    a0Var.f247121a.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                }
                if (readerAppUI2.f145848p.f180420d) {
                    a0Var.f247121a.setBackgroundResource(R.drawable.f37971mc);
                    a0Var.f247121a.setPadding(i26, i19, i26, i19);
                } else {
                    a0Var.f247121a.setBackgroundColor(0);
                }
            }
            arrayList = arrayList5;
            a0Var2 = a0Var;
            a0Var2.f247127g.setOnClickListener(readerAppUI2.K6(baVar3, readerAppUI2.f145844i, i16, 0, baVar3.f()));
            boolean z17 = size == 1;
            a0Var2.f247122b.setText(baVar3.f());
            a0Var2.f247126f.setText(baVar3.d());
            boolean z18 = !x8.K0(baVar3.c());
            a0Var2.f247129i.b(baVar3.f());
            a0Var2.f247126f.setVisibility((!z17 || x8.K0(baVar3.d())) ? 8 : 0);
            a0Var2.f247130j.setVisibility(8);
            if (z17) {
                a0Var2.f247131k.setBackgroundResource(R.drawable.f38042o4);
                View view6 = a0Var2.f247124d;
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList6.add(0);
                Collections.reverse(arrayList6);
                ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter", "displayTopSlotArea", "(Lcom/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter$ReaderAppTopSlot;ZLcom/tencent/mm/model/ReaderAppInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view6, "com/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter", "displayTopSlotArea", "(Lcom/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter$ReaderAppTopSlot;ZLcom/tencent/mm/model/ReaderAppInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                a0Var2.f247129i.setVisibility(8);
                a0Var2.f247122b.setVisibility(0);
            } else {
                a0Var2.f247131k.setBackgroundResource(R.drawable.f38043o5);
                View view7 = a0Var2.f247124d;
                int i27 = z18 ? 8 : 0;
                ArrayList arrayList7 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList7.add(Integer.valueOf(i27));
                Collections.reverse(arrayList7);
                ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter", "displayTopSlotArea", "(Lcom/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter$ReaderAppTopSlot;ZLcom/tencent/mm/model/ReaderAppInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(view7, "com/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter", "displayTopSlotArea", "(Lcom/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter$ReaderAppTopSlot;ZLcom/tencent/mm/model/ReaderAppInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                a0Var2.f247122b.setVisibility(8);
                a0Var2.f247129i.setVisibility(0);
                a0Var2.f247129i.setTextColor(readerAppUI2.getContext().getResources().getColor(R.color.f36133vk));
                a0Var2.f247129i.setBackgroundResource(R.drawable.f38748ap3);
                a0Var2.f247129i.getPaint().setFakeBoldText(true);
            }
            ImageView imageView = a0Var2.f247131k;
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            int i28 = this.f247156v;
            layoutParams.height = i28;
            imageView.setLayoutParams(layoutParams);
            View view8 = a0Var2.f247123c;
            ViewGroup.LayoutParams layoutParams2 = view8.getLayoutParams();
            layoutParams2.height = i28;
            view8.setLayoutParams(layoutParams2);
            int i29 = this.f247154t;
            if (z18) {
                View view9 = a0Var2.f247123c;
                ArrayList arrayList8 = new ArrayList();
                arrayList8.add(0);
                Collections.reverse(arrayList8);
                ie0.a.d(view9, arrayList8.toArray(), "com/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter", "displayTopSlotArea", "(Lcom/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter$ReaderAppTopSlot;ZLcom/tencent/mm/model/ReaderAppInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view9.setVisibility(((Integer) arrayList8.get(0)).intValue());
                ie0.a.f(view9, "com/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter", "displayTopSlotArea", "(Lcom/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter$ReaderAppTopSlot;ZLcom/tencent/mm/model/ReaderAppInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                String strC = baVar3.c();
                ImageView imageView2 = a0Var2.f247125e;
                int i36 = this.f247156v;
                y yVar = new y(this, z17, a0Var2);
                String strD = o2.d(strC);
                float dimensionPixelSize = imageView2.getResources().getDimensionPixelSize(R.dimen.f37048s4);
                int iE = yi1.e.f437041a.e(readerAppUI2.getContext()) - ((int) (ReaderAppUI.f145839v * 28.0f));
                vu0.a aVarB2 = vu0.a.b();
                wu0.f fVar2 = new wu0.f();
                view3 = view2;
                fVar2.f417296q = R.drawable.f37776gs;
                fVar2.f417281b = true;
                fVar2.C = "2131231316";
                fVar2.f417289j = iE;
                fVar2.f417290k = i36;
                num = 0;
                fVar2.f417305z = new m0(0);
                fVar2.A = new xp4.v(0);
                fVar2.f417285f = au.a.b(strD);
                aVarB2.k(strD, imageView2, fVar2.a(), null, new l0(0, iE, i36, true, false, dimensionPixelSize, yVar));
                View view10 = a0Var2.f247124d;
                Drawable drawable = readerAppUI2.getResources().getDrawable(R.drawable.f38019nh);
                gk.f(drawable, context.getResources().getColor(R.color.f35332c));
                view10.setBackground(drawable);
                a0Var2.f247124d.setPadding(i29, this.f247155u, i29, i29);
                a0Var2.f247131k.setVisibility(0);
                z16 = false;
            } else {
                num = 0;
                view3 = view2;
                View view11 = a0Var2.f247123c;
                ArrayList arrayList9 = new ArrayList();
                arrayList9.add(8);
                Collections.reverse(arrayList9);
                ie0.a.d(view11, arrayList9.toArray(), "com/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter", "displayTopSlotArea", "(Lcom/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter$ReaderAppTopSlot;ZLcom/tencent/mm/model/ReaderAppInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view11.setVisibility(((Integer) arrayList9.get(0)).intValue());
                ie0.a.f(view11, "com/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter", "displayTopSlotArea", "(Lcom/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter$ReaderAppTopSlot;ZLcom/tencent/mm/model/ReaderAppInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                z16 = false;
                a0Var2.f247122b.setVisibility(0);
                a0Var2.f247126f.setVisibility(x8.K0(baVar3.d()) ? 8 : 0);
                if (z17) {
                    a0Var2.f247124d.setBackgroundResource(R.drawable.f38029nr);
                } else {
                    a0Var2.f247124d.setBackgroundResource(R.drawable.f38027np);
                }
                a0Var2.f247124d.setPadding(i29, i29, i29, i29);
                a0Var2.f247131k.setVisibility(8);
            }
            if (size > 1) {
                int i37 = 1;
                while (true) {
                    i17 = size - 1;
                    if (i37 >= i17) {
                        break;
                    }
                    u(a0Var2, listX, R.layout.f45392cc5, i37, i16, baVar3.f());
                    i37++;
                    readerAppUI2 = readerAppUI2;
                }
                readerAppUI = readerAppUI2;
                u(a0Var2, listX, R.layout.f45391cc4, i17, i16, baVar3.f());
            } else {
                readerAppUI = readerAppUI2;
            }
            f0 f0Var = (f0) j1.s(f0.class);
            if (f0Var != null) {
                ((c1) f0Var).e(baVar3.h(), 164, "wx073f4a4daff0abe8", baVar3.f(), baVar3.d(), StateEvent.Name.MESSAGE, 8);
            }
        } else {
            arrayList = arrayList5;
            a0Var2 = a0Var;
            readerAppUI = readerAppUI2;
            z16 = false;
            num = 0;
            view3 = view2;
        }
        a0Var2.f247127g.setTag(Integer.valueOf(i16));
        a0Var2.f247127g.setTag(R.id.ljk, num);
        o55.r rVar = readerAppUI.f145850r;
        View view12 = a0Var2.f247127g;
        p pVar = new p(readerAppUI, arrayList.size() == 1 ? true : z16);
        t4 t4Var = readerAppUI.f145853u;
        rVar.i(view12, pVar, t4Var);
        Iterator it5 = ((ArrayList) a0Var2.f247132l).iterator();
        int i38 = 1;
        while (it5.hasNext()) {
            z zVar = (z) it5.next();
            zVar.f247205a.setTag(Integer.valueOf(i16));
            int i39 = i38 + 1;
            zVar.f247205a.setTag(R.id.ljk, Integer.valueOf(i38));
            readerAppUI.f145850r.i(zVar.f247205a, new p(readerAppUI, arrayList.size() == 1 ? true : z16), t4Var);
            i38 = i39;
        }
        return view3;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return this.A;
    }

    @Override // gh3.a, android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        super.onScrollStateChanged(absListView, i16);
        if (absListView == null || i16 != 0) {
            return;
        }
        t(absListView.getFirstVisiblePosition(), absListView.getLastVisiblePosition());
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f247151q = fh3.d0.ga().s0(20);
        da daVarGa = fh3.d0.ga();
        s(daVarGa.f314178d.a("SELECT reserved3 from (SELECT reserved3,time from " + daVarGa.O0(20) + " GROUP BY reserved3 ORDER BY time DESC  LIMIT " + this.f247150p + ") ORDER BY time ASC", null, 0));
        m2.j("MicroMsg.ReaderAppUI", "[resetCursor] cost:%sms showCount:%s totalCount:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(this.f247150p), Integer.valueOf(this.f247151q));
        notifyDataSetChanged();
    }

    public void t(int i16, int i17) {
        f0 f0Var;
        if (i16 <= i17 && (f0Var = (f0) j1.s(f0.class)) != null) {
            LinkedList linkedList = new LinkedList();
            while (i16 <= i17) {
                ArrayList arrayList = (ArrayList) x(i16 - 1);
                if (arrayList.size() > 0) {
                    linkedList.clear();
                    sj1.b0 b0VarW = w((ba) arrayList.get(0));
                    if (b0VarW != null) {
                        b0VarW.f356753d = 4;
                        linkedList.add(b0VarW);
                    }
                    if (linkedList.size() > 0) {
                        ((c1) f0Var).f(linkedList, 8);
                    }
                    linkedList.size();
                    linkedList.clear();
                    for (int i18 = 1; i18 < arrayList.size(); i18++) {
                        sj1.b0 b0VarW2 = w((ba) arrayList.get(i18));
                        if (b0VarW2 != null) {
                            b0VarW2.f356753d = 5;
                            linkedList.add(b0VarW2);
                        }
                    }
                    if (linkedList.size() > 0) {
                        ((c1) f0Var).f(linkedList, 16);
                    }
                    linkedList.size();
                }
                i16++;
            }
        }
    }

    public void u(a0 a0Var, List list, int i16, int i17, int i18, String str) throws Throwable {
        z zVar = new z(this);
        View viewInflate = View.inflate(this.f247149o, i16, null);
        zVar.f247205a = viewInflate;
        ReaderAppUI readerAppUI = this.B;
        if (i16 == R.layout.f45392cc5) {
            Drawable drawable = readerAppUI.getResources().getDrawable(R.drawable.f38026no);
            AppCompatActivity context = readerAppUI.getContext();
            float f16 = lk.f195935a;
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.g_, typedValue, true);
            ColorStateList colorStateListB = u3.j.b(context, typedValue.resourceId);
            if (drawable == null) {
                drawable = null;
            } else {
                y3.b.h(drawable, colorStateListB);
            }
            viewInflate.setBackground(drawable);
        } else if (i16 == R.layout.f45391cc4) {
            Drawable drawable2 = readerAppUI.getResources().getDrawable(R.drawable.f38025nn);
            AppCompatActivity context2 = readerAppUI.getContext();
            float f17 = lk.f195935a;
            TypedValue typedValue2 = new TypedValue();
            context2.getTheme().resolveAttribute(R.attr.g_, typedValue2, true);
            ColorStateList colorStateListB2 = u3.j.b(context2, typedValue2.resourceId);
            if (drawable2 == null) {
                drawable2 = null;
            } else {
                y3.b.h(drawable2, colorStateListB2);
            }
            viewInflate.setBackground(drawable2);
        }
        zVar.f247206b = (TextView) zVar.f247205a.findViewById(R.id.obc);
        zVar.f247208d = (ImageView) zVar.f247205a.findViewById(R.id.cki);
        zVar.f247207c = zVar.f247205a.findViewById(R.id.ckn);
        zVar.f247209e = zVar.f247205a.findViewById(R.id.ofy);
        zVar.f247210f = zVar.f247205a.findViewById(R.id.chj);
        if (a0Var != null) {
            a0Var.f247128h.addView(zVar.f247205a);
            ((ArrayList) a0Var.f247132l).add(zVar);
        }
        ba baVar = (ba) list.get(i17);
        int size = list.size();
        int i19 = this.f247154t;
        if (i17 != 1) {
            View view = zVar.f247209e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter", "setItemLineAndPadding", "(Lcom/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter$ReaderAppCommSlot;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter", "setItemLineAndPadding", "(Lcom/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter$ReaderAppCommSlot;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ba baVar2 = (ba) list.get(i17 - 1);
            ba baVar3 = (ba) list.get(i17);
            if (x8.K0(baVar2.c()) || x8.K0(baVar3.c())) {
                View view2 = zVar.f247209e;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view2.getLayoutParams();
                layoutParams.rightMargin = i19;
                view2.setLayoutParams(layoutParams);
            } else {
                View view3 = zVar.f247209e;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                layoutParams2.rightMargin = this.f247159y;
                view3.setLayoutParams(layoutParams2);
            }
        } else if (x8.K0(((ba) list.get(0)).c())) {
            View view4 = zVar.f247209e;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter", "setItemLineAndPadding", "(Lcom/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter$ReaderAppCommSlot;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter", "setItemLineAndPadding", "(Lcom/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter$ReaderAppCommSlot;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view5 = zVar.f247209e;
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view5.getLayoutParams();
            layoutParams3.rightMargin = i19;
            view5.setLayoutParams(layoutParams3);
        } else {
            View view6 = zVar.f247209e;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view6, arrayList3.toArray(), "com/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter", "setItemLineAndPadding", "(Lcom/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter$ReaderAppCommSlot;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter", "setItemLineAndPadding", "(Lcom/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter$ReaderAppCommSlot;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        int i26 = this.f247153s;
        if (i17 == 1) {
            if (i17 == size - 1) {
                zVar.f247210f.setPadding(0, i19, 0, i19);
            } else {
                zVar.f247210f.setPadding(0, i19, 0, i26);
            }
        } else if (i17 == size - 1) {
            zVar.f247210f.setPadding(0, i26, 0, i19);
        } else {
            zVar.f247210f.setPadding(0, i26, 0, i26);
        }
        zVar.f247206b.setText(baVar.f());
        zVar.f247206b.setText(baVar.f());
        if (x8.K0(baVar.c())) {
            View view7 = zVar.f247207c;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view7, arrayList4.toArray(), "com/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter", "dealWithItemNews", "(Lcom/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter$ReaderAppTopSlot;Ljava/util/List;IIILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter", "dealWithItemNews", "(Lcom/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter$ReaderAppTopSlot;Ljava/util/List;IIILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            zVar.f247208d.setVisibility(0);
            String strC = baVar.c();
            ImageView imageView = zVar.f247208d;
            String strD = o2.d(strC);
            vu0.a aVarB = vu0.a.b();
            wu0.f fVar = new wu0.f();
            fVar.f417296q = R.color.f35653i1;
            fVar.f417281b = true;
            int i27 = this.f247158x;
            fVar.f417289j = i27;
            fVar.f417290k = i27;
            fVar.f417305z = new m0(0);
            fVar.A = new xp4.v(0);
            fVar.f417285f = au.a.b(strD);
            aVarB.k(strD, imageView, fVar.a(), null, new l0(0, 0, null, null));
        }
        zVar.f247205a.setOnClickListener(readerAppUI.K6(baVar, readerAppUI.f145844i, i18, i17, str));
        f0 f0Var = (f0) j1.s(f0.class);
        if (f0Var != null) {
            ((c1) f0Var).e(baVar.h(), 164, "wx073f4a4daff0abe8", baVar.f(), baVar.d(), StateEvent.Name.MESSAGE, 16);
        }
    }

    @Override // com.tencent.mm.ui.r9, android.widget.Adapter
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public String getItem(int i16) {
        return (String) super.getItem(i16);
    }

    public final sj1.b0 w(ba baVar) {
        if (baVar == null) {
            return null;
        }
        sj1.b0 b0Var = new sj1.b0();
        b0Var.f356750a = baVar.h();
        b0Var.f356752c = 164;
        b0Var.f356754e = "wx073f4a4daff0abe8";
        b0Var.f356755f = baVar.f();
        b0Var.f356756g = baVar.d();
        b0Var.f356757h = StateEvent.Name.MESSAGE;
        return b0Var;
    }

    public List x(int i16) {
        return fh3.d0.ga().t0(getItem(i16), 20);
    }
}
