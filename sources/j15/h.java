package j15;

import com.tencent.mm.ui.halfscreen.HalfScreenTransparentActivity;
import oh5.f0;

/* loaded from: classes9.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HalfScreenTransparentActivity f276086d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(HalfScreenTransparentActivity halfScreenTransparentActivity) {
        super(0);
        this.f276086d = halfScreenTransparentActivity;
    }

    @Override // di5.a
    public Object invoke() {
        this.f276086d.finish();
        return f0.f319900a;
    }
}
