package sr2;

import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import java.util.Map;
import kotlin.jvm.internal.h0;
import nt0.w1;
import oh5.f0;

/* loaded from: classes12.dex */
public final class v extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f358369d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f358370e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f358371f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(String str, boolean z16, h0 h0Var) {
        super(2);
        this.f358369d = str;
        this.f358370e = z16;
        this.f358371f = h0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        or2.f fVar;
        FlutterEngine engine = (FlutterEngine) obj;
        Map paramsBuilder = (Map) obj2;
        kotlin.jvm.internal.o.g(engine, "engine");
        kotlin.jvm.internal.o.g(paramsBuilder, "paramsBuilder");
        paramsBuilder.put("TalkerUsername", this.f358369d);
        String strS = w1.s();
        kotlin.jvm.internal.o.f(strS, "getUsernameFromUserInfo(...)");
        paramsBuilder.put("MyUserName", strS);
        paramsBuilder.put("IsVideoMode", Boolean.valueOf(this.f358370e));
        FlutterRenderer renderer = engine.getRenderer();
        kotlin.jvm.internal.o.f(renderer, "getRenderer(...)");
        rr2.f fVar2 = new rr2.f(renderer);
        h0 h0Var = this.f358371f;
        h0Var.f292782d = fVar2;
        or2.f fVar3 = fVar2.f348733e;
        long j16 = -1;
        paramsBuilder.put("LocalId", Long.valueOf(fVar3 != null ? fVar3.f321495a : -1L));
        rr2.f fVar4 = (rr2.f) h0Var.f292782d;
        if (fVar4 != null && (fVar = fVar4.f348734f) != null) {
            j16 = fVar.f321495a;
        }
        paramsBuilder.put("RemoteId", Long.valueOf(j16));
        Boolean bool = Boolean.TRUE;
        paramsBuilder.put("IsPreRender", bool);
        paramsBuilder.put("HadShowAudioMenu", bool);
        return f0.f319900a;
    }
}
