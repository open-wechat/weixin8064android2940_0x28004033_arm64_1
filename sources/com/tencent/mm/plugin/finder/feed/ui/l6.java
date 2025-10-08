package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.plugin.finder.storage.FinderStaggeredConfig$getItemConvertFactory$1;
import com.tencent.mm.plugin.finder.storage.xc0;

/* loaded from: classes2.dex */
public final class l6 extends xc0 {

    /* renamed from: d */
    public final /* synthetic */ y6 f104499d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6(y6 y6Var) {
        super(0, null, 3, null);
        this.f104499d = y6Var;
    }

    @Override // com.tencent.mm.plugin.finder.storage.xc0, com.tencent.mm.plugin.finder.storage.jd0
    public c75.s b(di5.l lVar) {
        final FinderStaggeredConfig$getItemConvertFactory$1 finderStaggeredConfig$getItemConvertFactory$1 = new FinderStaggeredConfig$getItemConvertFactory$1(this, lVar);
        final y6 y6Var = this.f104499d;
        return new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.ui.FinderInteractionSearchUIContract$ViewCallback$config$1$getItemConvertFactory$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type != 2) {
                    if (type != 4) {
                        if (type != 3001) {
                            if (type != 3002) {
                                return finderStaggeredConfig$getItemConvertFactory$1.getItemConvert(type);
                            }
                        }
                    }
                    return new com.tencent.mm.plugin.finder.convert.zi(y6Var.f104913e.f104437o, this.f120654b);
                }
                return new com.tencent.mm.plugin.finder.convert.yi(y6Var.f104913e.f104437o, this.f120654b);
            }
        };
    }
}
