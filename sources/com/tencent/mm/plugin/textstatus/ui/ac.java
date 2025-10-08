package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class ac extends vb {

    /* renamed from: b */
    public final RefreshLoadMoreLayout f163778b;

    /* renamed from: c */
    public final ArrayList f163779c;

    /* renamed from: d */
    public final ArrayList f163780d;

    /* renamed from: e */
    public int f163781e;

    /* renamed from: f */
    public int f163782f;

    /* renamed from: g */
    public b64.g f163783g;

    /* renamed from: h */
    public b64.d f163784h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac(WxRecyclerAdapter adapter, RefreshLoadMoreLayout refreahLayout) {
        super(adapter);
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(refreahLayout, "refreahLayout");
        this.f163778b = refreahLayout;
        ArrayList arrayList = new ArrayList();
        this.f163779c = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f163780d = arrayList2;
        arrayList.clear();
        arrayList2.clear();
        r44.f0 f0Var = r44.f0.f341985a;
        arrayList.addAll(f0Var.D());
        arrayList2.addAll(f0Var.e());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusLikeListActivity", "NotificationMsgLoader init: unReadLikeSize=" + arrayList.size() + ", unReadCommentSize=" + arrayList2.size(), null);
        this.f163781e = 0;
        this.f163782f = 0;
        View viewInflate = com.tencent.mm.ui.ad.b(adapter.Y().getContext()).inflate(R.layout.czq, (ViewGroup) adapter.Y(), false);
        ((TextView) viewInflate.findViewById(R.id.gbq)).setText(R.string.frz);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(viewInflate, "textstatus_notif_more_button");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(viewInflate, 8, 28809);
        int iC = f0Var.O().c();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusLikeListActivity", "readCount:" + iC + ' ', null);
        if (iC > 0) {
            viewInflate.setOnClickListener(new zb(this, adapter, c75.n0.L(adapter, viewInflate, Integer.MAX_VALUE, false, 4, null)));
        }
    }

    @Override // com.tencent.mm.plugin.textstatus.ui.vb
    public boolean a() {
        return this.f163781e < this.f163779c.size() || this.f163782f < this.f163780d.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00f0 A[EDGE_INSN: B:134:0x00f0->B:131:0x00f0 BREAK  A[LOOP:0: B:73:0x0002->B:130:0x00ec], SYNTHETIC] */
    @Override // com.tencent.mm.plugin.textstatus.ui.vb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b() {
        /*
            Method dump skipped, instructions count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.ac.b():void");
    }

    @Override // com.tencent.mm.plugin.textstatus.ui.vb
    public void c() {
    }
}
