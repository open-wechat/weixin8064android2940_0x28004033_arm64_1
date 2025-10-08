package w02;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.Pair;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.fa;
import com.tencent.mm.plugin.fav.ui.p6;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.base.FlowLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import gl.m3;
import java.util.ArrayList;
import java.util.LinkedList;
import nt0.w1;
import nt0.w6;
import nt0.x1;
import nt0.x7;
import r53.i3;
import rg0.j1;
import vz1.d2;
import vz1.o1;
import wq4.bm0;
import wq4.vl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public abstract class c {

    /* renamed from: a */
    public int f388126a;

    /* renamed from: b */
    public final int f388127b;

    /* renamed from: c */
    public final fa f388128c;

    /* renamed from: d */
    public final f f388129d = new f();

    /* renamed from: e */
    public i f388130e = null;

    public c(fa faVar) {
        this.f388128c = null;
        this.f388128c = faVar;
        this.f388127b = is4.a.h(faVar.f95260a, R.dimen.ex);
        this.f388126a = is4.a.h(faVar.f95260a, R.dimen.ex);
    }

    public static boolean h(View view, int i16) {
        return i(view, i16, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean i(android.view.View r4, int r5, wq4.zk0 r6) {
        /*
            Method dump skipped, instructions count: 760
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w02.c.i(android.view.View, int, wq4.zk0):boolean");
    }

    public static boolean j(View view, d2 d2Var) {
        if (d2Var == null) {
            return false;
        }
        return i(view, d2Var.field_type, null);
    }

    public View a(View view, g gVar, d2 d2Var) {
        if (view == null) {
            throw new NullPointerException("base item view is null");
        }
        if (gVar == null) {
            throw new NullPointerException("base holder is null");
        }
        WeImageView weImageView = (WeImageView) view.findViewById(R.id.dx1);
        gVar.f388166b = weImageView;
        if (weImageView == null) {
            throw new IllegalArgumentException("base item view do not contain id named fav_type_iv");
        }
        TextView textView = (TextView) view.findViewById(R.id.dvd);
        gVar.f388167c = textView;
        if (textView == null) {
            throw new IllegalArgumentException("base item view do not contain id named fav_name");
        }
        TextView textView2 = (TextView) view.findViewById(R.id.dx6);
        gVar.f388168d = textView2;
        if (textView2 == null) {
            throw new IllegalArgumentException("base item view do not contain id named fav_version_info");
        }
        TextView textView3 = (TextView) view.findViewById(R.id.dwo);
        gVar.f388169e = textView3;
        if (textView3 == null) {
            throw new IllegalArgumentException("base item view do not contain id named fav_time");
        }
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.dtq);
        gVar.f388170f = checkBox;
        if (checkBox == null) {
            throw new IllegalArgumentException("base item view do not contain id named checkbox");
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.dv8);
        gVar.f388173i = linearLayout;
        if (linearLayout == null) {
            throw new IllegalArgumentException("base item view do not contain id named fav_fl_tag_list");
        }
        FlowLayout flowLayout = (FlowLayout) view.findViewById(R.id.dwk);
        gVar.f388174j = flowLayout;
        if (flowLayout == null) {
            throw new IllegalArgumentException("base item view do not contain id named fav_fl_tag_list");
        }
        gVar.f388170f.setOnCheckedChangeListener(new d(this));
        gVar.f388165a = d2Var;
        view.setTag(gVar);
        gVar.f388171g = (LinearLayout) view.findViewById(R.id.dwi);
        TextView textView4 = (TextView) view.findViewById(R.id.dwh);
        gVar.f388172h = textView4;
        textView4.setOnClickListener(new e(this));
        return view;
    }

    public void b(ViewGroup viewGroup) {
        float f16;
        float f17;
        if (viewGroup == null) {
            return;
        }
        f fVar = this.f388129d;
        if (fVar.f388158c || fVar.f388161f) {
            f16 = viewGroup.getContext().getResources().getDisplayMetrics().density;
            f17 = 92.0f;
        } else {
            f16 = viewGroup.getContext().getResources().getDisplayMetrics().density;
            f17 = 56.0f;
        }
        this.f388126a = (int) ((viewGroup.getWidth() - (f16 * f17)) / 3.0f);
    }

    public Integer c(zk0 zk0Var) {
        return null;
    }

    public abstract View d(View view, ViewGroup viewGroup, d2 d2Var);

    public abstract void e(View view, vl0 vl0Var);

    public void f(g gVar, d2 d2Var) throws Resources.NotFoundException {
        ArrayList arrayList;
        gVar.f388165a = d2Var;
        f fVar = this.f388129d;
        if (fVar.f388161f) {
            gVar.f388169e.setText(o1.S(d2Var.field_datatotalsize));
        } else {
            TextView textView = gVar.f388169e;
            textView.setText(p6.a(textView.getContext(), gVar.f388165a.field_updateTime));
        }
        g(gVar);
        int i16 = 0;
        if (gVar.f388165a.S0()) {
            gVar.f388171g.setVisibility(0);
        } else {
            gVar.f388171g.setVisibility(8);
        }
        gVar.f388170f.setTag(d2Var);
        if (fVar.f388158c || fVar.f388161f) {
            gVar.f388170f.setVisibility(0);
            if (d2Var.f387299u1) {
                gVar.f388170f.setChecked(fVar.f388159d.get(d2Var.f387301w1) != null);
            } else {
                gVar.f388170f.setChecked(fVar.f388159d.get(x8.f1(Long.valueOf(d2Var.field_localId))) != null);
            }
        } else {
            gVar.f388170f.setVisibility(8);
        }
        gVar.f388172h.setTag(d2Var);
        LinearLayout linearLayout = gVar.f388173i;
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = linearLayout.getMeasuredWidth();
        linearLayout.getMeasuredHeight();
        Context context = linearLayout.getContext();
        int iB = (int) s65.x.b(context, measuredWidth);
        Object[] objArr = null;
        m2.j("MicroMsg.FavBaseListItem", "renderTag widthDp = " + iB, null);
        ArrayList arrayList2 = new ArrayList();
        LinkedList linkedList = d2Var.field_tagProto.f402531f;
        m2.j("MicroMsg.FavBaseListItem", "tagIdList = " + linkedList + ", tagList = " + arrayList2, null);
        if (linkedList.size() > 0) {
            a02.b bVar = a02.b.f63a;
            lt4.d0 d0VarI = m3.f250882f.i();
            d0VarI.f300465d = m3.f250883g.k(linkedList);
            d0VarI.f300464c = "MicroMsg.SDK.BaseFavTagInfo";
            lt4.g0 g0VarA = d0VarI.a();
            m2.j("MicroMsg.FavTagStorage", "[queryByIds] sql = " + g0VarA, null);
            ArrayList arrayList3 = (ArrayList) g0VarA.k(a02.b.f64b, a02.a.class);
            if (arrayList3.isEmpty()) {
                arrayList2.addAll(d2Var.field_tagProto.f402530e);
            } else {
                for (int i17 = 0; i17 < arrayList3.size(); i17++) {
                    arrayList2.add(((a02.a) arrayList3.get(i17)).field_name);
                }
            }
        } else {
            arrayList2.addAll(d2Var.field_tagProto.f402530e);
        }
        ArrayList arrayList4 = new ArrayList();
        int i18 = 0;
        int iIntValue = 0;
        while (i18 < arrayList2.size()) {
            final String str = (String) arrayList2.get(i18);
            if (x8.K0(str)) {
                arrayList = arrayList2;
            } else {
                m2.j("MicroMsg.FavBaseListItem", "field_tagProto.userDefList [ " + i18 + " ] : " + str, objArr);
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(i16);
                ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                float f16 = (float) 10;
                linearLayout2.setPadding(i16, i16, s65.x.a(context, f16), i16);
                linearLayout2.setLayoutParams(layoutParams);
                WeImageView weImageView = new WeImageView(context);
                int iA = s65.x.a(context, 16);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iA, iA);
                layoutParams2.gravity = 17;
                weImageView.setLayoutParams(layoutParams2);
                weImageView.setImageResource(R.raw.fav_list_tag);
                weImageView.setIconColor(is4.a.d(context, R.color.fp));
                TextView textView2 = new TextView(context);
                arrayList = arrayList2;
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams3.leftMargin = s65.x.a(context, 5);
                textView2.setLayoutParams(layoutParams3);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                textView2.setTextSize(12);
                textView2.setSingleLine(true);
                textView2.setTextColor(is4.a.d(context, R.color.fp));
                textView2.setText(str);
                textView2.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                int measuredWidth2 = textView2.getMeasuredWidth();
                linearLayout2.addView(weImageView);
                linearLayout2.addView(textView2);
                Pair pair = new Pair(linearLayout2, Integer.valueOf((int) (21 + s65.x.b(context, measuredWidth2) + f16)));
                arrayList4.add((View) pair.first);
                if (this.f388130e != null) {
                    ((View) pair.first).setOnClickListener(new View.OnClickListener() { // from class: w02.c$$a
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            c cVar = this.f388131d;
                            cVar.getClass();
                            ArrayList arrayList5 = new ArrayList();
                            String str2 = str;
                            arrayList5.add(str2);
                            arrayList5.add(view);
                            Object[] array = arrayList5.toArray();
                            arrayList5.clear();
                            ie0.a.b("com/tencent/mm/plugin/fav/ui/listitem/FavBaseListItem", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", cVar, array);
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(str2);
                            arrayList6.add(view);
                            Object[] array2 = arrayList6.toArray();
                            arrayList6.clear();
                            ie0.a.b("com/tencent/mm/plugin/fav/ui/listitem/FavBaseListItem", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", cVar, array2);
                            cVar.f388130e.a(str2);
                            ie0.a.h(cVar, "com/tencent/mm/plugin/fav/ui/listitem/FavBaseListItem", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                            ie0.a.h(cVar, "com/tencent/mm/plugin/fav/ui/listitem/FavBaseListItem", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                        }
                    });
                    m2.j("MicroMsg.FavBaseListItem", "tag name = " + str + ", set on tag click listener", null);
                }
                iIntValue += ((Integer) pair.second).intValue();
            }
            i18++;
            arrayList2 = arrayList;
            i16 = 0;
            objArr = null;
        }
        m2.j("MicroMsg.FavBaseListItem", "totalWidthDp = " + iIntValue + " , tagListFL widthDp = " + iB, null);
        linearLayout.removeAllViews();
        gVar.f388174j.removeAllViews();
        for (int i19 = 0; i19 < arrayList4.size(); i19++) {
            final View view = (View) arrayList4.get(i19);
            int iF = is4.a.f(context, R.dimen.bl);
            int i26 = iF / 2;
            view.setPadding(0, i26, iF * 2, i26);
            if (iIntValue < iB) {
                gVar.f388174j.setVisibility(8);
                linearLayout.addView(view);
            } else {
                gVar.f388174j.setVisibility(0);
                gVar.f388174j.addView((View) arrayList4.get(i19));
            }
            final int iF2 = is4.a.f(context, R.dimen.dv);
            final View view2 = (View) view.getParent();
            view2.post(new Runnable() { // from class: w02.c$$b
                @Override // java.lang.Runnable
                public final void run() {
                    Rect rect = new Rect();
                    View view3 = view;
                    view3.getHitRect(rect);
                    int i27 = rect.top;
                    int i28 = iF2;
                    rect.top = i27 - i28;
                    rect.bottom += i28;
                    rect.left -= i28;
                    rect.right += i28;
                    view2.setTouchDelegate(new TouchDelegate(rect, view3));
                }
            });
        }
        Integer numC = c(o1.G(d2Var));
        if (numC == null) {
            gVar.f388166b.setVisibility(8);
        } else {
            gVar.f388166b.setVisibility(0);
            gVar.f388166b.s(numC.intValue(), R.color.FG_2);
        }
    }

    public void g(g gVar) {
        String strW;
        Context context = gVar.f388167c.getContext();
        d3 d3VarF0 = ((u1) ((i3) j1.s(i3.class))).fa().f0(gVar.f388165a.field_fromUser);
        if (d3VarF0 == null || !d3VarF0.h1().equals(gVar.f388165a.field_fromUser)) {
            m2.s("MicroMsg.FavBaseListItem", "render name, user is %s, but name is null", gVar.f388165a.field_fromUser);
            gVar.f388167c.setText("");
            ((w6) x7.a()).a(gVar.f388165a.field_fromUser, "", null);
            return;
        }
        if (d3.E4(gVar.f388165a.field_fromUser)) {
            bm0 bm0Var = gVar.f388165a.field_favProto.f410836d;
            if (w1.s().equals(bm0Var.f395705f)) {
                strW = o1.w(bm0Var.f395707h);
            } else {
                p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
                String str = bm0Var.f395705f;
                ((o53.a) u0Var).getClass();
                strW = x1.c(str);
            }
        } else {
            strW = o1.w(d3VarF0.h1());
        }
        TextView textView = gVar.f388167c;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        float textSize = gVar.f388167c.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strW, textSize));
    }

    public void k(View view) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        int i16 = this.f388126a;
        layoutParams.width = i16;
        layoutParams.height = i16;
        view.setLayoutParams(layoutParams);
    }
}
