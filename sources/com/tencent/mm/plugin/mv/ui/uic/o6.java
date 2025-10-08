package com.tencent.mm.plugin.mv.ui.uic;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes9.dex */
public final class o6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ t6 f142530d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o6(t6 t6Var) {
        super(0);
        this.f142530d = t6Var;
    }

    @Override // di5.a
    public Object invoke() {
        final t6 t6Var = this.f142530d;
        return new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.mv.ui.uic.MusicMvPreviewTrackUIC$adapter$2$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                t6 t6Var2 = t6Var;
                return new n6(t6Var2, t6Var2);
            }
        }, t6Var.f142645e, false);
    }
}
