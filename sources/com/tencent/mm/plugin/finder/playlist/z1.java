package com.tencent.mm.plugin.finder.playlist;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.a3;
import dz0.w6;

/* loaded from: classes2.dex */
public final class z1 extends c75.r {

    /* renamed from: m */
    public static final float f115599m;

    /* renamed from: n */
    public static final int f115600n;

    /* renamed from: e */
    public final boolean f115601e;

    /* renamed from: f */
    public final boolean f115602f;

    /* renamed from: g */
    public final boolean f115603g;

    /* renamed from: h */
    public final boolean f115604h;

    /* renamed from: i */
    public final to2.i2 f115605i;

    static {
        f115599m = ((Number) a20.f118939a.n0().p()).intValue() == 1 ? a3.f181960a.getResources().getInteger(R.integer.w) : a3.f181960a.getResources().getInteger(R.integer.v);
        f115600n = 1;
    }

    public z1(boolean z16, boolean z17, boolean z18, boolean z19, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 1) != 0 ? false : z16;
        z17 = (i16 & 2) != 0 ? false : z17;
        z18 = (i16 & 4) != 0 ? false : z18;
        z19 = (i16 & 8) != 0 ? false : z19;
        this.f115601e = z16;
        this.f115602f = z17;
        this.f115603g = z18;
        this.f115604h = z19;
        androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(w6.class).a(to2.i2.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        this.f115605i = (to2.i2) c1VarA;
    }

    @Override // c75.r
    public int e() {
        return R.layout.b4w;
    }

    /* JADX WARN: Removed duplicated region for block: B:196:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x030d  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r27, c75.c r28, int r29, int r30, boolean r31, java.util.List r32) {
        /*
            Method dump skipped, instructions count: 1418
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.playlist.z1.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n(c75.s0 r18, com.tencent.mm.plugin.finder.model.BaseFinderFeed r19) {
        /*
            Method dump skipped, instructions count: 674
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.playlist.z1.n(c75.s0, com.tencent.mm.plugin.finder.model.BaseFinderFeed):void");
    }
}
