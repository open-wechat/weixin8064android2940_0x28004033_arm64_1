package ls0;

import com.tencent.maas.camstudio.MJCamPreviewSettings;
import com.tencent.maas.camstudio.MJCamSession;

/* loaded from: classes15.dex */
public final class k9 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q9 f299768d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJCamPreviewSettings f299769e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9(q9 q9Var, MJCamPreviewSettings mJCamPreviewSettings) {
        super(2);
        this.f299768d = q9Var;
        this.f299769e = mJCamPreviewSettings;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        MJCamSession camSession = (MJCamSession) obj;
        di5.l cb6 = (di5.l) obj2;
        kotlin.jvm.internal.o.g(camSession, "camSession");
        kotlin.jvm.internal.o.g(cb6, "cb");
        q9.b(this.f299768d, null);
        camSession.W(this.f299769e, new v8(cb6));
        return oh5.f0.f319900a;
    }
}
