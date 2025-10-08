package com.tencent.mm.plugin.finder.ui.fav;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.plugin.finder.convert.dn;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.plugin.finder.convert.wg;

/* loaded from: classes2.dex */
public final class w extends p {
    @Override // com.tencent.mm.plugin.finder.ui.fav.p, com.tencent.mm.plugin.finder.storage.xc0, com.tencent.mm.plugin.finder.storage.jd0
    public c75.s b(final di5.l lVar) {
        return new c75.s() { // from class: com.tencent.mm.plugin.finder.ui.fav.FinderGlobalMixFavConfig$getItemConvertFactory$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                c75.r rVar;
                if (type == -7) {
                    return new wg();
                }
                if (type != 10002) {
                    di5.l lVar2 = lVar;
                    return (lVar2 == null || (rVar = (c75.r) lVar2.invoke(Integer.valueOf(type))) == null) ? new l2() : rVar;
                }
                w wVar = this.this$0;
                return new dn(wVar.f120653a, wVar.f120654b, wVar.f121516d, null, 8, null);
            }
        };
    }

    @Override // com.tencent.mm.plugin.finder.storage.xc0, com.tencent.mm.plugin.finder.storage.jd0
    public m2 c() {
        return new v();
    }

    @Override // com.tencent.mm.plugin.finder.storage.xc0, com.tencent.mm.plugin.finder.storage.jd0
    public RecyclerView.LayoutManager d(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new LinearLayoutManager(context);
    }
}
