package com.tencent.mm.plugin.finder.storage;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class m20 extends xc0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f120012d;

    /* renamed from: e, reason: collision with root package name */
    public final xm2.j7 f120013e;

    public m20(Context context, ql2.b bVar, int i16, xm2.j7 j7Var, int i17, kotlin.jvm.internal.i iVar) {
        if ((i17 & 2) != 0) {
            bVar = new ql2.b();
            bVar.f338000a = false;
        }
        this(context, bVar, (i17 & 4) != 0 ? -1 : i16, (i17 & 8) != 0 ? null : j7Var);
    }

    @Override // com.tencent.mm.plugin.finder.storage.xc0, com.tencent.mm.plugin.finder.storage.jd0
    public c75.s b(final di5.l lVar) {
        return new c75.s() { // from class: com.tencent.mm.plugin.finder.storage.FinderConfigForNewLiveCardStyle$getItemConvertFactory$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return this.this$0.h(type, lVar, null);
            }
        };
    }

    public final c75.r h(int i16, di5.l lVar, di5.q qVar) {
        c75.r rVar;
        if (i16 == -12) {
            return new com.tencent.mm.plugin.finder.convert.cq();
        }
        if (i16 == -7) {
            return new com.tencent.mm.plugin.finder.convert.wg();
        }
        if (i16 == -5) {
            return new com.tencent.mm.plugin.finder.convert.ug();
        }
        if (i16 == -3) {
            return new com.tencent.mm.plugin.finder.convert.xi();
        }
        ql2.b bVar = this.f120654b;
        int i17 = this.f120653a;
        if (i16 != 2) {
            if (i16 != 4) {
                if (i16 == 9) {
                    return new j20(this, qVar, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.f36490c9), new k20(this));
                }
                if (i16 != 3001) {
                    if (i16 != 3002) {
                        if (lVar != null && (rVar = (c75.r) lVar.invoke(Integer.valueOf(i16))) != null) {
                            return rVar;
                        }
                        j42.k.a("FinderStaggeredConfig", i16);
                        return new com.tencent.mm.plugin.finder.convert.l2();
                    }
                }
            }
            xm2.j7 j7Var = this.f120013e;
            return j7Var != null ? new h20(qVar, i17, bVar, j7Var) : new i20(qVar, i17, bVar);
        }
        return new l20(qVar, i17, bVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m20(Context baseContext, ql2.b itemViewConfig, int i16, xm2.j7 j7Var) {
        super(i16, itemViewConfig);
        kotlin.jvm.internal.o.g(baseContext, "baseContext");
        kotlin.jvm.internal.o.g(itemViewConfig, "itemViewConfig");
        this.f120012d = baseContext;
        this.f120013e = j7Var;
    }
}
