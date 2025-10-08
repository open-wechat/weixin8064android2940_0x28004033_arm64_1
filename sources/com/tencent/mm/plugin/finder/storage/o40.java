package com.tencent.mm.plugin.finder.storage;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class o40 extends xc0 {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f120128d;

    /* renamed from: e, reason: collision with root package name */
    public final String f120129e;

    public o40(int i16, ql2.b itemViewConfig, boolean z16, String authorFinderUsername, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 1) != 0 ? -1 : i16;
        if ((i17 & 2) != 0) {
            itemViewConfig = new ql2.b();
            itemViewConfig.f338000a = false;
        }
        z16 = (i17 & 4) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(itemViewConfig, "itemViewConfig");
        kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
        super(i16, itemViewConfig);
        this.f120128d = z16;
        this.f120129e = authorFinderUsername;
    }

    @Override // com.tencent.mm.plugin.finder.storage.xc0, com.tencent.mm.plugin.finder.storage.jd0
    public c75.s b(final di5.l lVar) {
        return new c75.s() { // from class: com.tencent.mm.plugin.finder.storage.FinderMemberTabConfig$getItemConvertFactory$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                c75.r rVar;
                o40 o40Var = this.this$0;
                di5.l lVar2 = lVar;
                o40Var.getClass();
                boolean z16 = type == 3002 || type == 4;
                int i16 = o40Var.f120653a;
                boolean z17 = o40Var.f120128d;
                ql2.b bVar = o40Var.f120654b;
                if (z16) {
                    return new com.tencent.mm.plugin.finder.convert.tm(i16, bVar, z17);
                }
                if (type == 3001 || type == 2) {
                    return new com.tencent.mm.plugin.finder.convert.sm(i16, bVar, z17);
                }
                if (type == -3) {
                    return new com.tencent.mm.plugin.finder.convert.xi();
                }
                if (type == -5) {
                    return new com.tencent.mm.plugin.finder.convert.ug();
                }
                if (type == -7) {
                    return new com.tencent.mm.plugin.finder.convert.wg();
                }
                if (type == -12) {
                    return new com.tencent.mm.plugin.finder.convert.cq();
                }
                if (type == 1) {
                    return new com.tencent.mm.plugin.finder.convert.l2();
                }
                if (type != -15 && type != -16) {
                    if (type == -20) {
                        return new com.tencent.mm.plugin.finder.convert.rm(i16, bVar);
                    }
                    if (type == com.tencent.mm.plugin.finder.playlist.e.class.hashCode()) {
                        return new com.tencent.mm.plugin.finder.convert.vm(o40Var.f120129e);
                    }
                    if (lVar2 != null && (rVar = (c75.r) lVar2.invoke(Integer.valueOf(type))) != null) {
                        return rVar;
                    }
                    j42.k.a("FinderStaggeredConfig", type);
                    return new com.tencent.mm.plugin.finder.convert.l2();
                }
                return new com.tencent.mm.plugin.finder.convert.zm(i16, -1, -1, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.f36550dv), false, true);
            }
        };
    }
}
