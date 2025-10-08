package ul2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import ph5.n0;
import wq4.ku2;

/* loaded from: classes7.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final Context f373997a;

    /* renamed from: b, reason: collision with root package name */
    public final ViewGroup f373998b;

    /* renamed from: c, reason: collision with root package name */
    public final ku2 f373999c;

    /* renamed from: d, reason: collision with root package name */
    public final u f374000d;

    /* renamed from: e, reason: collision with root package name */
    public final String f374001e;

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f374002f;

    /* renamed from: g, reason: collision with root package name */
    public final View f374003g;

    /* renamed from: h, reason: collision with root package name */
    public final View f374004h;

    /* renamed from: i, reason: collision with root package name */
    public final ViewGroup f374005i;

    /* renamed from: j, reason: collision with root package name */
    public int f374006j;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f374007k;

    /* renamed from: l, reason: collision with root package name */
    public di5.a f374008l;

    public n(Context context, ViewGroup root, ku2 miniAppAdInfo, u reporter) {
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
        this.f373997a = context;
        this.f373998b = root;
        this.f373999c = miniAppAdInfo;
        this.f374000d = reporter;
        this.f374001e = "Finder.FinderLiveAdFeedbackWidget";
        this.f374006j = -1;
        ArrayList arrayList = new ArrayList();
        this.f374007k = arrayList;
        Context context2 = root.getContext();
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        View decorView = ((AppCompatActivity) context2).getWindow().getDecorView();
        kotlin.jvm.internal.o.e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewInflate = View.inflate(context, R.layout.f44926al4, (ViewGroup) decorView);
        ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(R.id.e0v);
        this.f374002f = viewGroup;
        this.f374005i = (ViewGroup) viewInflate.findViewById(R.id.e0q);
        View viewFindViewById9 = viewInflate.findViewById(R.id.e0r);
        this.f374003g = viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(R.id.e0s);
        this.f374004h = viewFindViewById10;
        root.findViewById(R.id.f39363jl).setOnClickListener(new d(this));
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new e(this));
        }
        if (viewFindViewById9 != null) {
            viewFindViewById9.setOnClickListener(f.f373989d);
        }
        if (viewFindViewById9 != null && (viewFindViewById8 = viewFindViewById9.findViewById(R.id.lkp)) != null) {
            viewFindViewById8.setOnClickListener(new g(this));
        }
        if (viewFindViewById9 != null && (viewFindViewById7 = viewFindViewById9.findViewById(R.id.lkt)) != null) {
            viewFindViewById7.setOnClickListener(new h(this));
        }
        if (viewFindViewById9 != null && (viewFindViewById6 = viewFindViewById9.findViewById(R.id.gdv)) != null) {
            viewFindViewById6.setOnClickListener(new i(this));
        }
        if (viewFindViewById10 != null) {
            viewFindViewById10.setOnClickListener(j.f373993d);
        }
        if (viewFindViewById10 != null && (viewFindViewById5 = viewFindViewById10.findViewById(R.id.lkq)) != null) {
            arrayList.add(new oh5.l(viewFindViewById10 != null ? (TextView) viewFindViewById10.findViewById(R.id.lkr) : null, viewFindViewById5));
            viewFindViewById5.setOnClickListener(new k(this));
        }
        if (viewFindViewById10 != null && (viewFindViewById4 = viewFindViewById10.findViewById(R.id.lkl)) != null) {
            arrayList.add(new oh5.l(viewFindViewById10 != null ? (TextView) viewFindViewById10.findViewById(R.id.lkm) : null, viewFindViewById4));
            viewFindViewById4.setOnClickListener(new l(this));
        }
        if (viewFindViewById10 != null && (viewFindViewById3 = viewFindViewById10.findViewById(R.id.lkj)) != null) {
            arrayList.add(new oh5.l(viewFindViewById10 != null ? (TextView) viewFindViewById10.findViewById(R.id.lkk) : null, viewFindViewById3));
            viewFindViewById3.setOnClickListener(new a(this));
        }
        if (viewFindViewById10 != null && (viewFindViewById2 = viewFindViewById10.findViewById(R.id.dz6)) != null) {
            viewFindViewById2.setOnClickListener(new b(this));
        }
        if (viewFindViewById10 == null || (viewFindViewById = viewFindViewById10.findViewById(R.id.f41547ge0)) == null) {
            return;
        }
        viewFindViewById.setOnClickListener(new c(this));
    }

    public static final void a(n nVar, int i16) {
        Context context;
        nVar.getClass();
        m2.j(nVar.f374001e, "clickUninterest " + i16, null);
        ArrayList arrayList = nVar.f374007k;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            context = nVar.f373997a;
            if (!zHasNext) {
                break;
            }
            oh5.l lVar = (oh5.l) it.next();
            TextView textView = (TextView) lVar.f319907d;
            if (textView != null) {
                textView.setTextColor(context.getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            }
            View view = (View) lVar.f319908e;
            if (view != null) {
                view.setBackgroundResource(R.drawable.f38480zt);
            }
        }
        if (nVar.f374006j == i16) {
            nVar.f374006j = -1;
        } else {
            nVar.f374006j = i16;
            oh5.l lVar2 = (oh5.l) n0.Y(arrayList, i16);
            if (lVar2 != null) {
                TextView textView2 = (TextView) lVar2.f319907d;
                if (textView2 != null) {
                    textView2.setTextColor(context.getResources().getColor(R.color.f35342m));
                }
                View view2 = (View) lVar2.f319908e;
                if (view2 != null) {
                    view2.setBackgroundResource(R.drawable.f38481zu);
                }
            }
        }
        if (nVar.f374006j >= 0) {
            View view3 = nVar.f374004h;
            View viewFindViewById = view3 != null ? view3.findViewById(R.id.dz6) : null;
            if (viewFindViewById == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            View view4 = viewFindViewById;
            ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/liveAdUtil/FinderLiveAdFeedbackWidget", "clickUninterest", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/ui/liveAdUtil/FinderLiveAdFeedbackWidget", "clickUninterest", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public static final void b(n nVar) {
        String string;
        StringBuilder sb6 = new StringBuilder("goExposeUrl ");
        ku2 ku2Var = nVar.f373999c;
        sb6.append(ku2Var != null ? ku2Var.getString(7) : null);
        m2.j(nVar.f374001e, sb6.toString(), null);
        Intent intent = new Intent();
        if (ku2Var == null || (string = ku2Var.getString(7)) == null) {
            string = "";
        }
        intent.putExtra("rawUrl", string);
        oq4.l.j(nVar.f373997a, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public final void c() {
        ViewGroup viewGroup = this.f374002f;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(8);
    }
}
