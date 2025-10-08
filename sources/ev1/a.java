package ev1;

import com.tencent.mm.plugin.emojicapture.ui.capture.CaptureContainer;
import java.io.IOException;

/* loaded from: classes10.dex */
public final class a extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CaptureContainer f224155d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(CaptureContainer captureContainer) {
        super(1);
        this.f224155d = captureContainer;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws IOException {
        fn0.b it = (fn0.b) obj;
        kotlin.jvm.internal.o.g(it, "it");
        CaptureContainer.a(this.f224155d, it);
        return oh5.f0.f319900a;
    }
}
