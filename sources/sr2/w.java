package sr2;

import io.flutter.embedding.engine.FlutterEngine;
import java.util.Map;
import nt0.w1;
import oh5.f0;

/* loaded from: classes5.dex */
public final class w extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f358372d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f358373e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(String str, boolean z16) {
        super(2);
        this.f358372d = str;
        this.f358373e = z16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Map paramsBuilder = (Map) obj2;
        kotlin.jvm.internal.o.g((FlutterEngine) obj, "<anonymous parameter 0>");
        kotlin.jvm.internal.o.g(paramsBuilder, "paramsBuilder");
        paramsBuilder.put("TalkerUsername", this.f358372d);
        String strS = w1.s();
        kotlin.jvm.internal.o.f(strS, "getUsernameFromUserInfo(...)");
        paramsBuilder.put("MyUserName", strS);
        paramsBuilder.put("IsVideoMode", Boolean.valueOf(this.f358373e));
        paramsBuilder.put("HadShowAudioMenu", Boolean.TRUE);
        return f0.f319900a;
    }
}
