package com.tencent.mm.plugin.textstatus.convert.album;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v2;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;
import oh5.h;
import oh5.n;

/* loaded from: classes10.dex */
public final class g extends r {

    /* renamed from: e, reason: collision with root package name */
    public GridLayoutManager f163315e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f163316f = h.a(f.f163314d);

    /* renamed from: g, reason: collision with root package name */
    public final e f163317g = new e();

    @Override // c75.r
    public int e() {
        return R.layout.czm;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01ad  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r17, c75.c r18, int r19, int r20, boolean r21, java.util.List r22) {
        /*
            Method dump skipped, instructions count: 656
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.convert.album.g.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
        ((RecyclerView) holder.n(R.id.m8t)).setRecycledViewPool((v2) ((n) this.f163316f).getValue());
    }
}
