package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.widget;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.c2;
import c75.r;
import c75.s;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.v4;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.o;
import wq4.al2;
import wq4.jp1;

/* loaded from: classes3.dex */
public class l implements b {

    /* renamed from: n, reason: collision with root package name */
    public static final HashMap f115129n = new HashMap();

    /* renamed from: o, reason: collision with root package name */
    public static final HashMap f115130o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final s0 f115131a;

    /* renamed from: b, reason: collision with root package name */
    public final ci2.a f115132b;

    /* renamed from: c, reason: collision with root package name */
    public vg2.b f115133c;

    /* renamed from: d, reason: collision with root package name */
    public long f115134d;

    /* renamed from: e, reason: collision with root package name */
    public long f115135e;

    /* renamed from: f, reason: collision with root package name */
    public String f115136f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f115137g;

    /* renamed from: h, reason: collision with root package name */
    public final Context f115138h;

    /* renamed from: i, reason: collision with root package name */
    public final View f115139i;

    /* renamed from: j, reason: collision with root package name */
    public final al2 f115140j;

    /* renamed from: k, reason: collision with root package name */
    public final sg2.e f115141k;

    /* renamed from: l, reason: collision with root package name */
    public final WxRecyclerView f115142l;

    /* renamed from: m, reason: collision with root package name */
    public final int f115143m;

    public l(s0 holder, ci2.a convertOutsideOperator) {
        o.g(holder, "holder");
        o.g(convertOutsideOperator, "convertOutsideOperator");
        this.f115131a = holder;
        this.f115132b = convertOutsideOperator;
        this.f115136f = "";
        this.f115137g = new ArrayList();
        Context context = holder.f20431e;
        o.f(context, "getContext(...)");
        this.f115138h = context;
        View itemView = holder.itemView;
        o.f(itemView, "itemView");
        this.f115139i = itemView;
        al2 al2Var = ((bi2.b) convertOutsideOperator).f16308a.f16366p;
        if (al2Var == null) {
            o.o("contextObj");
            throw null;
        }
        this.f115140j = al2Var;
        o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        this.f115141k = new sg2.e(al2Var, (MMActivity) context, null, 0, null);
        View viewFindViewById = itemView.findViewById(R.id.flb);
        o.f(viewFindViewById, "findViewById(...)");
        WxRecyclerView wxRecyclerView = (WxRecyclerView) viewFindViewById;
        this.f115142l = wxRecyclerView;
        this.f115143m = (nk.b(context).x - is4.a.b(context, 72)) / 4;
        if (wxRecyclerView.getAdapter() == null) {
            wxRecyclerView.setAdapter(new c(new s() { // from class: com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.widget.LiveSquareShoppingWidget$createConvertFactory$1
                @Override // c75.s
                public r getItemConvert(int type) {
                    l lVar = this.this$0;
                    return new v4(lVar.f115143m, lVar);
                }
            }, new ArrayList()));
            wxRecyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
            wxRecyclerView.N(new h(this));
        }
        wxRecyclerView.setVisibility(0);
        c75.o.b(wxRecyclerView, new d(this), e.f115113d);
        c2 adapter = wxRecyclerView.getAdapter();
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        if (wxRecyclerAdapter == null) {
            return;
        }
        wxRecyclerAdapter.f20416o = new f(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x010a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object[], kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.widget.l r24, kotlin.coroutines.Continuation r25) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.widget.l.a(com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.widget.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void b(ArrayList dataList, boolean z16) {
        List data;
        o.g(dataList, "dataList");
        WxRecyclerView wxRecyclerView = this.f115142l;
        c2 adapter = wxRecyclerView.getAdapter();
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        if (wxRecyclerAdapter == null || (data = wxRecyclerAdapter.getData()) == null) {
            return;
        }
        data.clear();
        data.addAll(dataList);
        c2 adapter2 = wxRecyclerView.getAdapter();
        if (adapter2 != null) {
            adapter2.notifyDataSetChanged();
        }
    }

    public void c(long j16, int i16) {
        FinderItem feedObject;
        jp1 liveInfo;
        HashMap map = f115130o;
        vg2.b bVar = this.f115133c;
        long j17 = (bVar == null || (feedObject = bVar.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null) ? 0L : liveInfo.getLong(0);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j17);
        sb6.append('_');
        sb6.append(j16);
        map.put(sb6.toString(), Integer.valueOf(i16));
    }
}
