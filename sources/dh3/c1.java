package dh3;

import android.app.Activity;
import android.view.View;

/* loaded from: classes3.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f211523d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f211524e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(Activity activity, int i16) {
        super(0);
        this.f211523d = activity;
        this.f211524e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f211523d.findViewById(this.f211524e);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type T of com.tencent.mm.plugin.radar.ui.ViewBindKt.bind");
        return viewFindViewById;
    }
}
