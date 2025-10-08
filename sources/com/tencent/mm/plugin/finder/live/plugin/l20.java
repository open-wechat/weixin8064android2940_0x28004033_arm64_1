package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import wq4.ag2;
import wq4.ew0;
import wq4.nu0;

/* loaded from: classes3.dex */
public final class l20 implements ul0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f107256d;

    /* renamed from: e, reason: collision with root package name */
    public final tb2.e f107257e;

    /* renamed from: f, reason: collision with root package name */
    public final aj0.c f107258f;

    /* renamed from: g, reason: collision with root package name */
    public final di5.l f107259g;

    /* renamed from: h, reason: collision with root package name */
    public final qd2.t f107260h;

    /* renamed from: i, reason: collision with root package name */
    public final String f107261i;

    /* renamed from: m, reason: collision with root package name */
    public final ViewGroup f107262m;

    static {
        new h20(null);
    }

    public l20(Context context, tb2.e buContext, aj0.c statusMonitor, di5.l lVar, qd2.t tVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107256d = context;
        this.f107257e = buContext;
        this.f107258f = statusMonitor;
        this.f107259g = lVar;
        this.f107260h = tVar;
        this.f107261i = "FinderLivePayVideoListBubble";
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.f45033dg1, (ViewGroup) null);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.f107262m = (ViewGroup) viewInflate;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public qd2.t A() {
        return this.f107260h;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void B(Bundle bundle, Object obj, long j16) {
        String string = bundle != null ? bundle.getString("ACTION_POST_PORTRAIT", "") : null;
        if (kotlin.jvm.internal.o.b(string != null ? string : "", "FinderLivePayVideoListBubble_POST_PAY_VIDEOS_PORTRAIT")) {
            Bundle bundle2 = obj instanceof Bundle ? (Bundle) obj : null;
            if (bundle2 != null) {
                ag2 ag2Var = new ag2();
                ag2Var.parseFrom(bundle2.getByteArray("FinderLivePayVideoListBubble_PAY_VIDEOS_PORTRAIT_DATA"));
                Context context = this.f107256d;
                kotlin.jvm.internal.o.g(context, "context");
                ((com.tencent.mm.plugin.finder.assist.j0) ((dz0.na) bv4.n0.c(dz0.na.class))).Wd(context, null, null, ag2Var, true);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void U() {
    }

    public final void a(qd2.c0 c0Var) {
        String string;
        String string2;
        ViewGroup viewGroup = this.f107262m;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        TextView textView = (TextView) viewGroup.findViewById(R.id.pxl);
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        TextView textView2 = (TextView) viewGroup.findViewById(R.id.q0_);
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        TextView textView3 = (TextView) viewGroup.findViewById(R.id.hiz);
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById = viewGroup.findViewById(R.id.eqy);
        kotlin.jvm.internal.o.d(textView);
        com.tencent.mm.ui.sj.a(textView);
        kotlin.jvm.internal.o.d(textView3);
        com.tencent.mm.ui.sj.a(textView3);
        int integer = c0Var.f335572v.getInteger(2);
        String str = "";
        Context context = this.f107256d;
        ag2 ag2Var = c0Var.f335572v;
        if (integer == 1) {
            Object[] objArr = new Object[1];
            nu0 nu0Var = (nu0) ag2Var.getCustom(0);
            if (nu0Var != null && (string = nu0Var.getString(1)) != null) {
                str = string;
            }
            objArr[0] = str;
            textView.setText(context.getString(R.string.f47632fy4, objArr));
            Object[] objArr2 = new Object[2];
            nu0 nu0Var2 = (nu0) ag2Var.getCustom(0);
            objArr2[0] = Integer.valueOf(nu0Var2 != null ? nu0Var2.getInteger(4) : 0);
            nu0 nu0Var3 = (nu0) ag2Var.getCustom(0);
            objArr2[1] = Integer.valueOf(nu0Var3 != null ? nu0Var3.getInteger(5) : 0);
            textView2.setText(context.getString(R.string.fbb, objArr2));
        } else if (integer == 2) {
            Object[] objArr3 = new Object[1];
            ew0 ew0Var = (ew0) ag2Var.getCustom(1);
            if (ew0Var != null && (string2 = ew0Var.getString(1)) != null) {
                str = string2;
            }
            objArr3[0] = str;
            textView.setText(context.getString(R.string.gvd, objArr3));
            Object[] objArr4 = new Object[2];
            ew0 ew0Var2 = (ew0) ag2Var.getCustom(1);
            objArr4[0] = Integer.valueOf(ew0Var2 != null ? ew0Var2.getInteger(4) : 0);
            ew0 ew0Var3 = (ew0) ag2Var.getCustom(1);
            objArr4[1] = Integer.valueOf(ew0Var3 != null ? ew0Var3.getInteger(5) : 0);
            textView2.setText(context.getString(R.string.gjp, objArr4));
        }
        textView3.setOnClickListener(new i20(this, c0Var));
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        viewGroup.setOnClickListener(new j20(this, c0Var));
        if (md2.k4.f304092a.C1(this.f107257e)) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLivePayVideoListBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromotePayVideoListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/plugin/FinderLivePayVideoListBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromotePayVideoListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLivePayVideoListBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromotePayVideoListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/plugin/FinderLivePayVideoListBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromotePayVideoListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setOnClickListener(new k20(this, c0Var));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int b0() {
        return R.id.eqy;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void c0(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.c0) {
            a((qd2.c0) data);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void g0() {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public View getView() {
        ViewGroup viewGroup = this.f107262m;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void j(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.c0) {
            qd2.c0 c0Var = (qd2.c0) data;
            a(c0Var);
            w62.c.c(w62.c.f389175a, this.f107257e, 1, 15, ah0.v.t(md2.k4.f304092a.f0(c0Var.f335572v)), 0, null, 0, 1, null, 0, j61.w0.CTRL_INDEX, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int m0() {
        return R.id.hhj;
    }
}
