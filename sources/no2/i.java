package no2;

import com.tencent.mm.plugin.finder.view.sidebar.DraggableConstraintLayout;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class i extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l f313007d;

    /* renamed from: e */
    public final /* synthetic */ boolean f313008e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar, boolean z16) {
        super(0);
        this.f313007d = lVar;
        this.f313008e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f313008e;
        l lVar = this.f313007d;
        lVar.c(z16);
        int i16 = lVar.f313021i;
        int i17 = DraggableConstraintLayout.L;
        lVar.f313019g.a(i16 == 2);
        return f0.f319900a;
    }
}
