package ls0;

import com.tencent.maas.camstudio.MJCamoSession;

/* loaded from: classes15.dex */
public final class ta extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final ta f300028d = new ta();

    public ta() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        MJCamoSession camoSession = (MJCamoSession) obj;
        di5.l cb6 = (di5.l) obj2;
        kotlin.jvm.internal.o.g(camoSession, "camoSession");
        kotlin.jvm.internal.o.g(cb6, "cb");
        camoSession.P(new xa(cb6));
        return oh5.f0.f319900a;
    }
}
