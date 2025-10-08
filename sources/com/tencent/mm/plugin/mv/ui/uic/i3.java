package com.tencent.mm.plugin.mv.ui.uic;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes10.dex */
public final class i3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h4 f142386d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(h4 h4Var) {
        super(0);
        this.f142386d = h4Var;
    }

    @Override // di5.a
    public Object invoke() {
        final h4 h4Var = this.f142386d;
        final h3 h3Var = h4Var.f142353o;
        return new WxRecyclerAdapter(new c75.s(h4Var, h3Var) { // from class: com.tencent.mm.plugin.mv.ui.uic.MusicMvMakerFixEditUIC$MusicMVVideoItemConverterFactory
            private final e3 sizeResolver;
            final /* synthetic */ h4 this$0;

            {
                kotlin.jvm.internal.o.g(h3Var, "sizeResolver");
                this.sizeResolver = h3Var;
            }

            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new db3.d(this.sizeResolver, new f3(this.this$0));
            }

            public final e3 getSizeResolver() {
                return this.sizeResolver;
            }
        }, h4Var.f142346e, true);
    }
}
