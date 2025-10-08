package ls0;

import com.tencent.maas.camstudio.MJCamFilterDesc;
import com.tencent.maas.camstudio.MJCamoSession;

/* loaded from: classes15.dex */
public final class aa extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final aa f299440d = new aa();

    public aa() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        MJCamoSession camoSession = (MJCamoSession) obj;
        di5.l cb6 = (di5.l) obj2;
        kotlin.jvm.internal.o.g(camoSession, "camoSession");
        kotlin.jvm.internal.o.g(cb6, "cb");
        camoSession.c0(new MJCamFilterDesc(), new xa(cb6));
        return oh5.f0.f319900a;
    }
}
