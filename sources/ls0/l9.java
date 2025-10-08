package ls0;

import com.tencent.maas.camstudio.MJCamPreviewSettings;
import com.tencent.maas.camstudio.MJCamSession;

/* loaded from: classes15.dex */
public final class l9 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q9 f299800d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f299801e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJCamPreviewSettings f299802f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9(q9 q9Var, di5.l lVar, MJCamPreviewSettings mJCamPreviewSettings) {
        super(2);
        this.f299800d = q9Var;
        this.f299801e = lVar;
        this.f299802f = mJCamPreviewSettings;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        MJCamSession camSession = (MJCamSession) obj;
        di5.l cb6 = (di5.l) obj2;
        kotlin.jvm.internal.o.g(camSession, "camSession");
        kotlin.jvm.internal.o.g(cb6, "cb");
        q9.b(this.f299800d, this.f299801e);
        camSession.W(this.f299802f, new v8(cb6));
        return oh5.f0.f319900a;
    }
}
