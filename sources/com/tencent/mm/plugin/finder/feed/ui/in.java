package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes3.dex */
public final class in extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OccupyFinderUI39 f104417d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public in(OccupyFinderUI39 occupyFinderUI39) {
        super(0);
        this.f104417d = occupyFinderUI39;
    }

    @Override // di5.a
    public Object invoke() {
        return (MMEditText) this.f104417d.findViewById(R.id.pny);
    }
}
