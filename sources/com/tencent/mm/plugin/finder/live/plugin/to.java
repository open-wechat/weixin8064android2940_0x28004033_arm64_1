package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class to implements ul0 {

    /* renamed from: p, reason: collision with root package name */
    public static final qo f108437p = new qo(null);

    /* renamed from: d, reason: collision with root package name */
    public final Context f108438d;

    /* renamed from: e, reason: collision with root package name */
    public final tb2.e f108439e;

    /* renamed from: f, reason: collision with root package name */
    public final aj0.c f108440f;

    /* renamed from: g, reason: collision with root package name */
    public final di5.l f108441g;

    /* renamed from: h, reason: collision with root package name */
    public final qd2.t f108442h;

    /* renamed from: i, reason: collision with root package name */
    public final String f108443i;

    /* renamed from: m, reason: collision with root package name */
    public final String f108444m;

    /* renamed from: n, reason: collision with root package name */
    public final String f108445n;

    /* renamed from: o, reason: collision with root package name */
    public final ViewGroup f108446o;

    public to(Context context, tb2.e buContext, aj0.c statusMonitor, di5.l lVar, qd2.t tVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f108438d = context;
        this.f108439e = buContext;
        this.f108440f = statusMonitor;
        this.f108441g = lVar;
        this.f108442h = tVar;
        this.f108443i = "FinderLiveH5HalfBubble";
        this.f108444m = "PORTRAIT_ACTIONFinderLiveH5HalfBubble";
        this.f108445n = "PORTRAIT_ACTION_BUNDLE_OPEN_HALF_H5_INFO";
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.asj, (ViewGroup) null);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.f108446o = (ViewGroup) viewInflate;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public qd2.t A() {
        return this.f108442h;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void B(Bundle bundle, Object obj, long j16) {
        FinderJumpInfo finderJumpInfo = null;
        String string = bundle != null ? bundle.getString("ACTION_POST_PORTRAIT", "") : null;
        if (string == null) {
            string = "";
        }
        if (kotlin.jvm.internal.o.b(string, this.f108444m)) {
            FinderJumpInfo finderJumpInfo2 = new FinderJumpInfo();
            Bundle bundle2 = obj instanceof Bundle ? (Bundle) obj : null;
            byte[] byteArray = bundle2 != null ? bundle2.getByteArray(this.f108445n) : null;
            if (byteArray != null) {
                try {
                    finderJumpInfo2.parseFrom(byteArray);
                    finderJumpInfo = finderJumpInfo2;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            if (finderJumpInfo != null) {
                f108437p.a(this.f108438d, finderJumpInfo);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void U() {
    }

    public final void a(qd2.v vVar) {
        ViewGroup viewGroup = this.f108446o;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        TextView textView = (TextView) viewGroup.findViewById(R.id.f47);
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        String str = vVar.f335640w;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        TextView textView2 = (TextView) viewGroup.findViewById(R.id.f41219f44);
        String str2 = vVar.f335641x;
        textView2.setText(str2 != null ? str2 : "");
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        TextView textView3 = (TextView) viewGroup.findViewById(R.id.f41220f45);
        String str3 = vVar.f335643z;
        if (str3 == null || str3.length() == 0) {
            textView3.setVisibility(8);
        } else {
            textView3.setText(str3);
            textView3.setVisibility(0);
        }
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById = viewGroup.findViewById(R.id.eqy);
        gj0.c cVarA = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).a(new oe2.z3(vVar.f335642y, com.tencent.mm.plugin.finder.storage.f40.f119622f));
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById2 = viewGroup.findViewById(R.id.f46);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        cVarA.c((ImageView) viewFindViewById2);
        if (md2.k4.f304092a.C1(this.f108439e)) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveH5HalfBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromoteH5HalfItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveH5HalfBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromoteH5HalfItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveH5HalfBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromoteH5HalfItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveH5HalfBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromoteH5HalfItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setOnClickListener(new ro(this, vVar));
        }
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new so(this, vVar));
        } else {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int b0() {
        return R.id.eqy;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void c0(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.v) {
            a((qd2.v) data);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void g0() {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public View getView() {
        ViewGroup viewGroup = this.f108446o;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void j(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.v) {
            qd2.v vVar = (qd2.v) data;
            a(vVar);
            w62.c.c(w62.c.f389175a, this.f108439e, 1, 8, vVar.A, 0, null, 0, 0, null, 0, 1008, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int m0() {
        return R.id.f41218f43;
    }
}
