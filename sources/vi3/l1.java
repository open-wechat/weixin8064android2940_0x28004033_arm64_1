package vi3;

import com.tencent.mm.plugin.recordvideo.plugin.professional.ProfessionalCameraKitPluginLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class l1 extends vh5.d {

    /* renamed from: d */
    public Object f382607d;

    /* renamed from: e */
    public Object f382608e;

    /* renamed from: f */
    public /* synthetic */ Object f382609f;

    /* renamed from: g */
    public final /* synthetic */ ProfessionalCameraKitPluginLayout f382610g;

    /* renamed from: h */
    public int f382611h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout, Continuation continuation) {
        super(continuation);
        this.f382610g = professionalCameraKitPluginLayout;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f382609f = obj;
        this.f382611h |= Integer.MIN_VALUE;
        return ProfessionalCameraKitPluginLayout.G(this.f382610g, this);
    }
}
