package com.tencent.mm.plugin.finder.ui.fav;

import com.tencent.mm.plugin.finder.convert.cg;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.plugin.finder.convert.mj;
import com.tencent.mm.plugin.finder.convert.ug;
import com.tencent.mm.plugin.finder.convert.wg;
import com.tencent.mm.plugin.finder.convert.xi;
import com.tencent.mm.plugin.finder.storage.xc0;

/* loaded from: classes2.dex */
public class p extends xc0 {

    /* renamed from: d, reason: collision with root package name */
    public final di5.r f121516d;

    public p(di5.r rVar) {
        super(-1, null, 2, null);
        this.f121516d = rVar;
    }

    @Override // com.tencent.mm.plugin.finder.storage.xc0, com.tencent.mm.plugin.finder.storage.jd0
    public c75.s b(final di5.l lVar) {
        return new c75.s() { // from class: com.tencent.mm.plugin.finder.ui.fav.FinderGlobalFavStaggeredConfig$getItemConvertFactory$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                c75.r rVar;
                if (type == -7) {
                    return new wg();
                }
                if (type == -5) {
                    return new ug();
                }
                if (type == -3) {
                    return new xi();
                }
                if (type != 2) {
                    if (type != 4) {
                        if (type == 9) {
                            p pVar = this.this$0;
                            return new mj(pVar.f120653a, pVar.f120654b, null, null, 12, null);
                        }
                        if (type != 3001) {
                            if (type != 3002) {
                                di5.l lVar2 = lVar;
                                return (lVar2 == null || (rVar = (c75.r) lVar2.invoke(Integer.valueOf(type))) == null) ? new l2() : rVar;
                            }
                        }
                    }
                    p pVar2 = this.this$0;
                    return new mj(pVar2.f120653a, pVar2.f120654b, pVar2.f121516d, null, 8, null);
                }
                p pVar3 = this.this$0;
                return new cg(pVar3.f120653a, pVar3.f120654b, pVar3.f121516d, null, 8, null);
            }
        };
    }
}
