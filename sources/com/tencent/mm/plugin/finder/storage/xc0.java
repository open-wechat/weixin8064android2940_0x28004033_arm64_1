package com.tencent.mm.plugin.finder.storage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public class xc0 extends jd0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f120653a;

    /* renamed from: b, reason: collision with root package name */
    public final ql2.b f120654b;

    /* renamed from: c, reason: collision with root package name */
    public final int f120655c;

    static {
        new vc0(null);
    }

    public xc0(int i16, ql2.b itemViewConfig) {
        kotlin.jvm.internal.o.g(itemViewConfig, "itemViewConfig");
        this.f120653a = i16;
        this.f120654b = itemViewConfig;
        this.f120655c = 2;
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public c75.s b(di5.l lVar) {
        return new FinderStaggeredConfig$getItemConvertFactory$1(this, lVar);
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public androidx.recyclerview.widget.m2 c() {
        return new wc0();
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public RecyclerView.LayoutManager d(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        FinderStaggeredGridLayoutManager finderStaggeredGridLayoutManager = new FinderStaggeredGridLayoutManager(g(), 1);
        finderStaggeredGridLayoutManager.setItemPrefetchEnabled(true);
        return finderStaggeredGridLayoutManager;
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public androidx.recyclerview.widget.v2 e(MMActivity context) {
        kotlin.jvm.internal.o.g(context, "context");
        return ((to2.d1) d05.z.f207384a.a(context).a(to2.d1.class)).f366189f;
    }

    public final c75.r f(int i16, di5.l lVar) {
        c75.r rVar;
        if (!(i16 == 3002 || i16 == 4) && i16 != 9) {
            if (i16 == 3001 || i16 == 2) {
                return new com.tencent.mm.plugin.finder.convert.cg(this.f120653a, this.f120654b, null, null, 12, null);
            }
            if (i16 == -3) {
                return new com.tencent.mm.plugin.finder.convert.xi();
            }
            if (i16 == -5) {
                return new com.tencent.mm.plugin.finder.convert.ug();
            }
            if (i16 == -7) {
                return new com.tencent.mm.plugin.finder.convert.wg();
            }
            if (i16 == -21) {
                return new com.tencent.mm.plugin.finder.convert.c7();
            }
            if (i16 == -22) {
                return new com.tencent.mm.plugin.finder.convert.z(null, 1, null);
            }
            if (i16 == -23) {
                return new com.tencent.mm.plugin.finder.convert.q(this.f120653a, this.f120654b, null, null, 12, null);
            }
            if (i16 == 10002) {
                return new com.tencent.mm.plugin.finder.convert.hn(this.f120653a, this.f120654b, null, null, 12, null);
            }
            if (i16 == 1) {
                return new com.tencent.mm.plugin.finder.convert.l2();
            }
            if (i16 == com.tencent.mm.plugin.finder.playlist.a2.class.getName().hashCode()) {
                return new com.tencent.mm.plugin.finder.playlist.z1(false, false, false, false, 15, null);
            }
            if (lVar != null && (rVar = (c75.r) lVar.invoke(Integer.valueOf(i16))) != null) {
                return rVar;
            }
            j42.k.a("FinderStaggeredConfig", i16);
            return new com.tencent.mm.plugin.finder.convert.l2();
        }
        return new com.tencent.mm.plugin.finder.convert.mj(this.f120653a, this.f120654b, null, null, 12, null);
    }

    public int g() {
        return this.f120655c;
    }

    public xc0(int i16, ql2.b bVar, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 1) != 0 ? -1 : i16;
        if ((i17 & 2) != 0) {
            bVar = new ql2.b();
            bVar.f338000a = false;
        }
        this(i16, bVar);
    }
}
