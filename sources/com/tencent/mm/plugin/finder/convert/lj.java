package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;

/* loaded from: classes2.dex */
public abstract class lj extends ri {

    /* renamed from: q, reason: collision with root package name */
    public final xm2.j7 f98278q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f98279r;

    /* JADX WARN: Illegal instructions before constructor call */
    public lj(int i16, ql2.b bVar, xm2.j7 j7Var, di5.r rVar, int i17, kotlin.jvm.internal.i iVar) {
        int i18 = (i17 & 1) != 0 ? -1 : i16;
        ql2.b itemViewConfig = (i17 & 2) != 0 ? new ql2.b() : bVar;
        rVar = (i17 & 8) != 0 ? null : rVar;
        kotlin.jvm.internal.o.g(itemViewConfig, "itemViewConfig");
        super(R.layout.aid, itemViewConfig, i18, rVar, null, 16, null);
        this.f98278q = j7Var;
        this.f98279r = oh5.h.a(kj.f98199d);
    }

    @Override // c75.r
    public void l(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) holder.n(R.id.e_k);
        if (finderVideoLayout != null) {
            finderVideoLayout.R();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x033d  */
    @Override // com.tencent.mm.plugin.finder.convert.ri
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r29, com.tencent.mm.plugin.finder.model.BaseFinderFeed r30, int r31, int r32, boolean r33, java.util.List r34) {
        /*
            Method dump skipped, instructions count: 952
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.lj.h(c75.s0, com.tencent.mm.plugin.finder.model.BaseFinderFeed, int, int, boolean, java.util.List):void");
    }
}
