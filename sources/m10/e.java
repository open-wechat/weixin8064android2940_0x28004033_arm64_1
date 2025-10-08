package m10;

import com.tencent.mm.feature.forward.ui.ForwardMsgPreviewUI;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class e extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ForwardMsgPreviewUI f301931d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ForwardMsgPreviewUI forwardMsgPreviewUI) {
        super(0);
        this.f301931d = forwardMsgPreviewUI;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = ForwardMsgPreviewUI.f63183f;
        return new hl.b(this.f301931d.getContentView());
    }
}
