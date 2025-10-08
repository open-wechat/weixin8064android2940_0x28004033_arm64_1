package a10;

import com.tencent.mm.autogen.mmdata.rpt.FlutterEngineCreateInfoStruct;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f356d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(s0 s0Var) {
        super(1);
        this.f356d = s0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        bd0.a it = (bd0.a) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f356d.getClass();
        FlutterEngineCreateInfoStruct flutterEngineCreateInfoStruct = new FlutterEngineCreateInfoStruct();
        flutterEngineCreateInfoStruct.f55311d = flutterEngineCreateInfoStruct.b("EngineId", it.f14194a, true);
        flutterEngineCreateInfoStruct.f55312e = it.f14196c ? 1L : 0L;
        flutterEngineCreateInfoStruct.f55313f = it.f14195b;
        flutterEngineCreateInfoStruct.f55314g = it.f14197d;
        flutterEngineCreateInfoStruct.f55315h = it.f14198e;
        flutterEngineCreateInfoStruct.f55316i = it.f14199f;
        flutterEngineCreateInfoStruct.f55317j = flutterEngineCreateInfoStruct.b("Route", it.f14200g, true);
        flutterEngineCreateInfoStruct.f55318k = it.f14201h;
        flutterEngineCreateInfoStruct.f55319l = it.f14203j;
        flutterEngineCreateInfoStruct.f55320m = it.f14202i ? 1L : 0L;
        flutterEngineCreateInfoStruct.f55321n = it.f14204k;
        m2.j("MicroMsg.FlutterEngineService", "reportEngineCreate: " + flutterEngineCreateInfoStruct.n(), null);
        oh5.g gVar = s0.f383t;
        if (((Boolean) ((oh5.n) s0.f383t).getValue()).booleanValue()) {
            flutterEngineCreateInfoStruct.k();
        }
        return oh5.f0.f319900a;
    }
}
