package wl2;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import ph5.n0;
import wq4.ku2;

/* loaded from: classes2.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f393422a;

    /* renamed from: b, reason: collision with root package name */
    public final View f393423b;

    /* renamed from: c, reason: collision with root package name */
    public final ku2 f393424c;

    /* renamed from: d, reason: collision with root package name */
    public final q f393425d;

    /* renamed from: e, reason: collision with root package name */
    public final String f393426e;

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f393427f;

    /* renamed from: g, reason: collision with root package name */
    public final View f393428g;

    /* renamed from: h, reason: collision with root package name */
    public final View f393429h;

    /* renamed from: i, reason: collision with root package name */
    public int f393430i;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f393431j;

    public o(Activity context, View root, ku2 miniAppAdInfo, q reporter) {
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        View viewFindViewById4;
        View viewFindViewById5;
        View viewFindViewById6;
        View viewFindViewById7;
        View viewFindViewById8;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(miniAppAdInfo, "miniAppAdInfo");
        kotlin.jvm.internal.o.g(reporter, "reporter");
        this.f393422a = context;
        this.f393423b = root;
        this.f393424c = miniAppAdInfo;
        this.f393425d = reporter;
        this.f393426e = "Finder.WxaAdUIC";
        this.f393430i = -1;
        ArrayList arrayList = new ArrayList();
        this.f393431j = arrayList;
        ViewGroup viewGroup = (ViewGroup) root.findViewById(R.id.e0v);
        this.f393427f = viewGroup;
        View viewFindViewById9 = viewGroup != null ? viewGroup.findViewById(R.id.e0r) : null;
        this.f393428g = viewFindViewById9;
        View viewFindViewById10 = viewGroup != null ? viewGroup.findViewById(R.id.e0s) : null;
        this.f393429h = viewFindViewById10;
        root.findViewById(R.id.f39363jl).setOnClickListener(new f(this));
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new g(this));
        }
        if (viewFindViewById9 != null) {
            viewFindViewById9.setOnClickListener(h.f393415d);
        }
        if (viewFindViewById9 != null && (viewFindViewById8 = viewFindViewById9.findViewById(R.id.lkp)) != null) {
            viewFindViewById8.setOnClickListener(new i(this));
        }
        if (viewFindViewById9 != null && (viewFindViewById7 = viewFindViewById9.findViewById(R.id.lkt)) != null) {
            viewFindViewById7.setOnClickListener(new j(this));
        }
        if (viewFindViewById9 != null && (viewFindViewById6 = viewFindViewById9.findViewById(R.id.gdv)) != null) {
            viewFindViewById6.setOnClickListener(new k(this));
        }
        TextView textView = viewFindViewById9 != null ? (TextView) viewFindViewById9.findViewById(R.id.f39397kg) : null;
        if (textView != null) {
            textView.setText(!x8.K0(miniAppAdInfo.getString(9)) ? miniAppAdInfo.getString(9) : context.getResources().getText(R.string.ckb));
        }
        if (viewFindViewById10 != null) {
            viewFindViewById10.setOnClickListener(l.f393419d);
        }
        if (viewFindViewById10 != null && (viewFindViewById5 = viewFindViewById10.findViewById(R.id.lkq)) != null) {
            arrayList.add(new oh5.l(viewFindViewById10 != null ? (TextView) viewFindViewById10.findViewById(R.id.lkr) : null, viewFindViewById5));
            viewFindViewById5.setOnClickListener(new m(this));
        }
        if (viewFindViewById10 != null && (viewFindViewById4 = viewFindViewById10.findViewById(R.id.lkl)) != null) {
            arrayList.add(new oh5.l(viewFindViewById10 != null ? (TextView) viewFindViewById10.findViewById(R.id.lkm) : null, viewFindViewById4));
            viewFindViewById4.setOnClickListener(new n(this));
        }
        if (viewFindViewById10 != null && (viewFindViewById3 = viewFindViewById10.findViewById(R.id.lkj)) != null) {
            arrayList.add(new oh5.l(viewFindViewById10 != null ? (TextView) viewFindViewById10.findViewById(R.id.lkk) : null, viewFindViewById3));
            viewFindViewById3.setOnClickListener(new c(this));
        }
        if (viewFindViewById10 != null && (viewFindViewById2 = viewFindViewById10.findViewById(R.id.dz6)) != null) {
            viewFindViewById2.setOnClickListener(new d(this));
        }
        if (viewFindViewById10 == null || (viewFindViewById = viewFindViewById10.findViewById(R.id.f41547ge0)) == null) {
            return;
        }
        viewFindViewById.setOnClickListener(new e(this));
    }

    public static final void a(o oVar, int i16) {
        Activity activity;
        oVar.getClass();
        m2.j(oVar.f393426e, "clickUninterest " + i16, null);
        ArrayList arrayList = oVar.f393431j;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            activity = oVar.f393422a;
            if (!zHasNext) {
                break;
            }
            oh5.l lVar = (oh5.l) it.next();
            TextView textView = (TextView) lVar.f319907d;
            if (textView != null) {
                textView.setTextColor(activity.getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            }
            View view = (View) lVar.f319908e;
            if (view != null) {
                view.setBackgroundResource(R.drawable.f38325vn);
            }
        }
        if (oVar.f393430i == i16) {
            oVar.f393430i = -1;
        } else {
            oVar.f393430i = i16;
            oh5.l lVar2 = (oh5.l) n0.Y(arrayList, i16);
            if (lVar2 != null) {
                TextView textView2 = (TextView) lVar2.f319907d;
                if (textView2 != null) {
                    textView2.setTextColor(activity.getResources().getColor(R.color.f35342m));
                }
                View view2 = (View) lVar2.f319908e;
                if (view2 != null) {
                    view2.setBackgroundResource(R.drawable.f38326vo);
                }
            }
        }
        if (oVar.f393430i >= 0) {
            View view3 = oVar.f393429h;
            View viewFindViewById = view3 != null ? view3.findViewById(R.id.dz6) : null;
            if (viewFindViewById == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            View view4 = viewFindViewById;
            ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/sharerel/WxaAdFeedbackWidget", "clickUninterest", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/ui/sharerel/WxaAdFeedbackWidget", "clickUninterest", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public static final void b(o oVar) {
        String string;
        StringBuilder sb6 = new StringBuilder("goExposeUrl ");
        ku2 ku2Var = oVar.f393424c;
        sb6.append(ku2Var != null ? ku2Var.getString(7) : null);
        m2.j(oVar.f393426e, sb6.toString(), null);
        Intent intent = new Intent();
        if (ku2Var == null || (string = ku2Var.getString(7)) == null) {
            string = "";
        }
        intent.putExtra("rawUrl", string);
        oq4.l.j(oVar.f393422a, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public final void c() {
        ViewGroup viewGroup = this.f393427f;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(8);
    }
}
