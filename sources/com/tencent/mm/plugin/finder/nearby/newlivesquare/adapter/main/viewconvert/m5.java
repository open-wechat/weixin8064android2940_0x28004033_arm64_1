package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.app.Application;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.SpecialColumnItemConvertFactory;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.al2;

/* loaded from: classes9.dex */
public class m5 extends c75.r implements ah2.a, yg2.a {

    /* renamed from: e */
    public final rg2.y2 f114878e;

    /* renamed from: f */
    public final rg2.j f114879f;

    /* renamed from: g */
    public final float f114880g;

    /* renamed from: h */
    public final al2 f114881h;

    /* renamed from: i */
    public final int f114882i;

    /* renamed from: m */
    public final yc2.d f114883m;

    /* renamed from: n */
    public al2 f114884n;

    /* renamed from: o */
    public sg2.e f114885o;

    /* renamed from: p */
    public WxRecyclerView f114886p;

    /* renamed from: q */
    public WxRecyclerAdapter f114887q;

    /* renamed from: r */
    public int f114888r;

    /* renamed from: s */
    public float f114889s;

    public m5(rg2.y2 outsideEventListener, rg2.j outsideOperator, float f16, al2 contextObj, int i16) {
        kotlin.jvm.internal.o.g(outsideEventListener, "outsideEventListener");
        kotlin.jvm.internal.o.g(outsideOperator, "outsideOperator");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        this.f114878e = outsideEventListener;
        this.f114879f = outsideOperator;
        this.f114880g = f16;
        this.f114881h = contextObj;
        this.f114882i = i16;
        this.f114883m = new yc2.d();
        this.f114888r = 3;
        this.f114889s = 0.5f;
    }

    public static final void n(m5 m5Var, c75.s0 s0Var, int i16) {
        m5Var.getClass();
        Context context = s0Var.f20431e;
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity != null) {
            d05.z zVar = d05.z.f207384a;
            al2 al2VarJ3 = ((jz) zVar.a(mMActivity).a(jz.class)).J3();
            androidx.lifecycle.c1 c1VarA = zVar.a(mMActivity).a(qh2.w.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            qh2.w wVar = (qh2.w) c1VarA;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.SpecialColumnListConvert", "foldElementReport type: " + i16, null);
            if (i16 == 0) {
                wVar.C3("", al2VarJ3.getString(1), "focus_area_fold_button", null);
            } else {
                if (i16 != 1) {
                    return;
                }
                wVar.D3(al2VarJ3.getString(1), "focus_area_fold_button", null);
            }
        }
    }

    public static /* synthetic */ void s(m5 m5Var, TextView textView, View view, ug2.j0 j0Var, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: performExpand");
        }
        if ((i16 & 8) != 0) {
            z16 = false;
        }
        m5Var.r(textView, view, j0Var, z16);
    }

    @Override // ah2.a
    public ArrayList a(ArrayList collectScene) {
        kotlin.jvm.internal.o.g(collectScene, "collectScene");
        WxRecyclerView wxRecyclerView = this.f114886p;
        WxRecyclerAdapter wxRecyclerAdapter = this.f114887q;
        return (wxRecyclerView == null || wxRecyclerAdapter == null) ? new ArrayList() : rg2.j2.f345725a.c(wxRecyclerView, wxRecyclerAdapter, collectScene);
    }

    @Override // yg2.a
    public RecyclerView b() {
        return this.f114886p;
    }

    @Override // c75.r
    public int e() {
        return R.layout.c6z;
    }

    /* JADX WARN: Removed duplicated region for block: B:164:0x007f  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r44, c75.c r45, int r46, int r47, boolean r48, java.util.List r49) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1133
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.m5.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        p(holder);
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).f7623i = true;
        }
        WxRecyclerView wxRecyclerView = (WxRecyclerView) holder.n(R.id.m96);
        if (wxRecyclerView != null) {
            c75.o.b(wxRecyclerView, new k5(holder, this), new l5(this));
        }
    }

    @Override // c75.r
    public void l(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SpecialColumnListConvert", "#onViewRecycled holder=" + holder, null);
        o(holder);
    }

    public final void o(c75.s0 s0Var) {
        WxRecyclerView wxRecyclerView;
        Object obj = s0Var.f20434h;
        if (obj != null && (obj instanceof x4)) {
            x4 x4Var = (x4) obj;
            WxRecyclerView wxRecyclerView2 = x4Var.f115074a;
            if (wxRecyclerView2 != null) {
                Context context = s0Var.f20431e;
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                wxRecyclerView2.setAdapter(new tg2.o(new SpecialColumnItemConvertFactory((MMActivity) context, false, false, 0, this.f114879f, this.f114881h, this.f114882i, 0.0f, 128, null), new ArrayList()));
            }
            rg2.x2 x2Var = x4Var.f115075b;
            if (x2Var != null) {
                ((ArrayList) this.f114878e.f345857a).remove(x2Var);
            }
            androidx.recyclerview.widget.t2 t2Var = x4Var.f115076c;
            if (t2Var != null && (wxRecyclerView = x4Var.f115074a) != null) {
                wxRecyclerView.U0(t2Var);
            }
            fg2.i0 i0Var = x4Var.f115077d;
            if (i0Var != null) {
                i0Var.o();
            }
            x4Var.f115077d = null;
            Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = x4Var.f115078e;
            if (activityLifecycleCallbacks != null) {
                Context applicationContext = com.tencent.mm.sdk.platformtools.a3.f181960a.getApplicationContext();
                Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
                if (application != null) {
                    application.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
                }
            }
        }
        s0Var.f20434h = null;
    }

    public final void p(c75.s0 s0Var) {
        if (this.f114884n == null || this.f114885o == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.SpecialColumnListConvert", "reportContext:" + this.f114884n + ", nearbyLiveViewItemClick:" + this.f114885o, null);
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            this.f114885o = new sg2.e(al2VarJ3, (MMActivity) context2, null, 0, this.f114879f);
            this.f114884n = al2VarJ3;
        }
    }

    public final void q(c75.s0 s0Var, int i16, boolean z16) {
        Context context = s0Var.f20431e;
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity != null) {
            al2 al2VarJ3 = ((jz) d05.z.f207384a.a(mMActivity).a(jz.class)).J3();
            androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(mMActivity).a(qh2.w.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            qh2.w wVar = (qh2.w) c1VarA;
            lf0.g gVar = new lf0.g();
            gVar.s("column_id", Integer.valueOf(i16));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.SpecialColumnListConvert", "moreIconReport columnId: " + i16 + " isExpose: " + z16, null);
            if (z16) {
                String string = al2VarJ3.getString(1);
                String string2 = gVar.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                wVar.C3("", string, "main_page_column_right_more", wk5.i0.r(string2, ",", ";", false));
                return;
            }
            String string3 = al2VarJ3.getString(1);
            String string4 = gVar.toString();
            kotlin.jvm.internal.o.f(string4, "toString(...)");
            wVar.D3(string3, "main_page_column_right_more", wk5.i0.r(string4, ",", ";", false));
        }
    }

    public final void r(TextView textView, View view, ug2.j0 j0Var, boolean z16) {
        di5.l lVar = j0Var.f372857f;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(z16));
        }
        WxRecyclerView wxRecyclerView = this.f114886p;
        if (wxRecyclerView != null) {
            wxRecyclerView.setVisibility(0);
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/SpecialColumnListConvert", "performExpand", "(Landroid/widget/TextView;Landroid/view/View;Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/convertdata/SpecialColumnListConvertData;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/SpecialColumnListConvert", "performExpand", "(Landroid/widget/TextView;Landroid/view/View;Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/convertdata/SpecialColumnListConvertData;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textView.setText(j0Var.f372855d.f406998f);
    }
}
