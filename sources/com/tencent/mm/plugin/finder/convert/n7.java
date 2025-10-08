package com.tencent.mm.plugin.finder.convert;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class n7 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final di5.a f98392e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.a f98393f;

    /* renamed from: g, reason: collision with root package name */
    public final di5.a f98394g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f98395h;

    public /* synthetic */ n7(di5.a aVar, di5.a aVar2, di5.a aVar3, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        this(aVar, (i16 & 2) != 0 ? null : aVar2, (i16 & 4) != 0 ? null : aVar3, (i16 & 8) != 0 ? false : z16);
    }

    @Override // c75.r
    public int e() {
        return this.f98395h ? R.layout.b__ : R.layout.b_9;
    }

    /* JADX WARN: Removed duplicated region for block: B:298:0x0d81  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r40, c75.c r41, int r42, int r43, boolean r44, java.util.List r45) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 3568
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.n7.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        holder.itemView.setOnClickListener(new d7(holder, this));
    }

    public n7(di5.a aVar, di5.a aVar2, di5.a aVar3, boolean z16) {
        this.f98392e = aVar;
        this.f98393f = aVar2;
        this.f98394g = aVar3;
        this.f98395h = z16;
    }
}
