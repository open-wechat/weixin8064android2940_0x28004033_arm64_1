package com.tencent.mm.plugin.finder.feed.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class ao extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OccupyFinderUI40 f103948d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao(OccupyFinderUI40 occupyFinderUI40) {
        super(0);
        this.f103948d = occupyFinderUI40;
    }

    @Override // di5.a
    public Object invoke() {
        return (RecyclerView) this.f103948d.findViewById(R.id.pnz);
    }
}
