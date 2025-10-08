package com.tencent.mm.plugin.finder.feed.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class pn extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OccupyFinderUI39 f104640d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pn(OccupyFinderUI39 occupyFinderUI39) {
        super(0);
        this.f104640d = occupyFinderUI39;
    }

    @Override // di5.a
    public Object invoke() {
        return (RecyclerView) this.f104640d.findViewById(R.id.pnz);
    }
}
