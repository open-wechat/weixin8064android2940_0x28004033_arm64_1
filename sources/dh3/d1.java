package dh3;

import android.view.View;

/* loaded from: classes3.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f211525d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f211526e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(View view, int i16) {
        super(0);
        this.f211525d = view;
        this.f211526e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f211525d.findViewById(this.f211526e);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type T of com.tencent.mm.plugin.radar.ui.ViewBindKt.bind");
        return viewFindViewById;
    }
}
