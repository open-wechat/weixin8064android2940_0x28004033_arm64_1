package com.tencent.mm.plugin.mv.ui.view;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes9.dex */
public final class f2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h2 f143023d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(h2 h2Var) {
        super(0);
        this.f143023d = h2Var;
    }

    @Override // di5.a
    public Object invoke() {
        final h2 h2Var = this.f143023d;
        return new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.mv.ui.view.MusicMvListDialog$adapter$2$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new e2(h2Var);
            }
        }, h2Var.f143036e, true);
    }
}
