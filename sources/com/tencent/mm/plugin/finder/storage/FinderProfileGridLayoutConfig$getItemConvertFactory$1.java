package com.tencent.mm.plugin.finder.storage;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\u0006"}, d2 = {"com/tencent/mm/plugin/finder/storage/FinderProfileGridLayoutConfig$getItemConvertFactory$1", "Lc75/s;", "", "type", "Lc75/r;", "getItemConvert", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileGridLayoutConfig$getItemConvertFactory$1 implements c75.s {
    final /* synthetic */ di5.l $extraMap;
    final /* synthetic */ f70 this$0;

    public FinderProfileGridLayoutConfig$getItemConvertFactory$1(f70 f70Var, di5.l lVar) {
        this.this$0 = f70Var;
        this.$extraMap = lVar;
    }

    @Override // c75.s
    public c75.r getItemConvert(int type) {
        c75.r rVar;
        if (type == -5) {
            return new com.tencent.mm.plugin.finder.convert.ug();
        }
        if (type == -3) {
            return new com.tencent.mm.plugin.finder.convert.xi();
        }
        if (type != 2) {
            if (type != 4) {
                if (type != 3001) {
                    if (type != 3002) {
                        di5.l lVar = this.$extraMap;
                        if (lVar != null && (rVar = (c75.r) lVar.invoke(Integer.valueOf(type))) != null) {
                            return rVar;
                        }
                        this.this$0.getClass();
                        j42.k.a("FinderProfileGridLayoutConfig", type);
                        return new com.tencent.mm.plugin.finder.convert.l2();
                    }
                }
            }
            f70 f70Var = this.this$0;
            return new com.tencent.mm.plugin.finder.convert.sr(f70Var.f119647b, f70Var.f119649d, f70Var.f119648c);
        }
        f70 f70Var2 = this.this$0;
        return new com.tencent.mm.plugin.finder.convert.sr(f70Var2.f119647b, f70Var2.f119649d, f70Var2.f119648c);
    }
}
