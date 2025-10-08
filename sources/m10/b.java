package m10;

import com.tencent.mm.feature.forward.ui.ForwardMsgPreviewFragment;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class b extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ForwardMsgPreviewFragment f301928d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ForwardMsgPreviewFragment forwardMsgPreviewFragment) {
        super(0);
        this.f301928d = forwardMsgPreviewFragment;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = ForwardMsgPreviewFragment.f63181w;
        return Integer.valueOf((int) (this.f301928d.Y() * 0.9d));
    }
}
