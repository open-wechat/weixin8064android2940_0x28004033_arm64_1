package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes.dex */
public final class g20 implements ul0 {

    /* renamed from: m */
    public static final c20 f106696m = new c20(null);

    /* renamed from: d */
    public final Context f106697d;

    /* renamed from: e */
    public final tb2.e f106698e;

    /* renamed from: f */
    public final aj0.c f106699f;

    /* renamed from: g */
    public final qd2.t f106700g;

    /* renamed from: h */
    public final String f106701h;

    /* renamed from: i */
    public final ViewGroup f106702i;

    public g20(Context context, tb2.e buContext, aj0.c statusMonitor, di5.l lVar, qd2.t tVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f106697d = context;
        this.f106698e = buContext;
        this.f106699f = statusMonitor;
        this.f106700g = tVar;
        this.f106701h = "FinderLiveOtherBubble";
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.aws, (ViewGroup) null);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.f106702i = (ViewGroup) viewInflate;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public qd2.t A() {
        return this.f106700g;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void B(Bundle bundle, Object obj, long j16) {
        String string = bundle != null ? bundle.getString("ACTION_POST_PORTRAIT", "") : null;
        if (kotlin.jvm.internal.o.b(string != null ? string : "", "POST_PORTRAIT")) {
            Bundle bundle2 = obj instanceof Bundle ? (Bundle) obj : null;
            if (bundle2 != null) {
                FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
                finderJumpInfo.parseFrom(bundle2.getByteArray("POST_PORTRAIT_DATA"));
                f106696m.a(this.f106697d, new qd2.b0(finderJumpInfo, bundle2.getInt("POST_PORTRAIT_DATA_TYPE")));
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void U() {
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(qd2.b0 r17) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.g20.a(qd2.b0):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int b0() {
        return R.id.eqy;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void c0(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.b0) {
            a((qd2.b0) data);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void g0() {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public View getView() {
        ViewGroup viewGroup = this.f106702i;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void j(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.b0) {
            qd2.b0 b0Var = (qd2.b0) data;
            a(b0Var);
            Integer numG = b0Var.g();
            if (numG != null) {
                int iIntValue = numG.intValue();
                w62.c cVar = w62.c.f389175a;
                tb2.e eVar = this.f106698e;
                String jump_id = b0Var.f335569v.getJump_id();
                if (jump_id == null) {
                    jump_id = "";
                }
                w62.c.c(cVar, eVar, 1, iIntValue, jump_id, 0, null, 0, 0, null, 0, 1008, null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int m0() {
        return R.id.hhj;
    }
}
