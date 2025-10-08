package com.tencent.mm.pluginsdk.ui.otherway;

import android.content.Context;
import android.content.pm.PackageManager;
import com.tencent.mm.pluginsdk.model.d2;
import com.tencent.mm.pluginsdk.model.k2;
import com.tencent.mm.pluginsdk.model.l2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class s0 extends t implements l2 {

    /* renamed from: n */
    public final String f180561n;

    /* renamed from: o */
    public WxRecyclerAdapter f180562o;

    /* renamed from: p */
    public k2 f180563p;

    /* renamed from: q */
    public final c75.u f180564q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(Context context, d2 params) {
        super(context, params);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(params, "params");
        this.f180561n = "MicroMsg.OtherOpenWayAdapterBuilder";
        this.f180564q = new r0(params, this);
    }

    @Override // com.tencent.mm.pluginsdk.ui.otherway.t, bq4.a
    public void a(ArrayList openWayList) throws PackageManager.NameNotFoundException {
        WxRecyclerAdapter wxRecyclerAdapter;
        kotlin.jvm.internal.o.g(openWayList, "openWayList");
        super.a(openWayList);
        if (!(!openWayList.isEmpty()) || (wxRecyclerAdapter = this.f180562o) == null) {
            return;
        }
        wxRecyclerAdapter.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.pluginsdk.ui.otherway.t
    public String g() {
        return this.f180561n;
    }

    public void l() {
        ArrayList arrayList = this.f180569e;
        if (arrayList != null) {
            this.f180570f = d0.f180499a.d(arrayList, this.f180568d);
        }
        WxRecyclerAdapter wxRecyclerAdapter = this.f180562o;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.A0(f());
        }
        WxRecyclerAdapter wxRecyclerAdapter2 = this.f180562o;
        if (wxRecyclerAdapter2 != null) {
            wxRecyclerAdapter2.notifyDataSetChanged();
        }
    }
}
