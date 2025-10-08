package j45;

import com.tencent.mm.ui.vas.VASCommonFragment;

/* loaded from: classes12.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VASCommonFragment f276802d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(VASCommonFragment vASCommonFragment) {
        super(0);
        this.f276802d = vASCommonFragment;
    }

    @Override // di5.a
    public Object invoke() {
        androidx.lifecycle.o lifecycle = super/*androidx.fragment.app.Fragment*/.getLifecycle();
        kotlin.jvm.internal.o.f(lifecycle, "access$getLifecycle$s561004393(...)");
        return new n45.e(lifecycle);
    }
}
