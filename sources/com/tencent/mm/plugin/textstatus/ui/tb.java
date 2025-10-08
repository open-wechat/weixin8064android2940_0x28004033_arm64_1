package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class tb extends vb {

    /* renamed from: b */
    public final RefreshLoadMoreLayout f164355b;

    /* renamed from: c */
    public final ArrayList f164356c;

    /* renamed from: d */
    public final ArrayList f164357d;

    /* renamed from: e */
    public int f164358e;

    /* renamed from: f */
    public int f164359f;

    /* renamed from: g */
    public b64.g f164360g;

    /* renamed from: h */
    public b64.d f164361h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb(WxRecyclerAdapter adapter, RefreshLoadMoreLayout refreahLayout) {
        super(adapter);
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(refreahLayout, "refreahLayout");
        this.f164355b = refreahLayout;
        ArrayList arrayList = new ArrayList();
        this.f164356c = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f164357d = arrayList2;
        arrayList.clear();
        arrayList2.clear();
        r44.f0 f0Var = r44.f0.f341985a;
        arrayList.addAll(f0Var.C());
        arrayList2.addAll(f0Var.y());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusLikeListActivity", "AllMsgLoader init: allLikeSize=" + arrayList.size() + ", allCommentSize=" + arrayList2.size(), null);
        this.f164358e = 0;
        this.f164359f = 0;
    }

    @Override // com.tencent.mm.plugin.textstatus.ui.vb
    public boolean a() {
        return this.f164358e < this.f164356c.size() || this.f164359f < this.f164357d.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x00eb A[EDGE_INSN: B:128:0x00eb->B:125:0x00eb BREAK  A[LOOP:0: B:70:0x0002->B:124:0x00e7], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x006c  */
    @Override // com.tencent.mm.plugin.textstatus.ui.vb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b() {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.tb.b():void");
    }

    @Override // com.tencent.mm.plugin.textstatus.ui.vb
    public void c() {
    }
}
