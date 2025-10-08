package s91;

import com.tencent.mm.plugin.appbrand.launch.magicbrush_frame.WAMagicBrushFrameLaunchParams;
import com.tencent.mm.plugin.magicbrush.p4;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import t91.i;
import t91.z;

/* loaded from: classes8.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f354085d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f354086e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f354087f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f354088g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(i iVar, String str, h0 h0Var, String str2) {
        super(0);
        this.f354085d = iVar;
        this.f354086e = str;
        this.f354087f = h0Var;
        this.f354088g = str2;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.appbrand.launch.magicbrush_frame.h0 h0Var = com.tencent.mm.plugin.appbrand.launch.magicbrush_frame.h0.f79415a;
        WAMagicBrushFrameLaunchParams wAMagicBrushFrameLaunchParams = new WAMagicBrushFrameLaunchParams();
        wAMagicBrushFrameLaunchParams.f79370e = this.f354086e;
        wAMagicBrushFrameLaunchParams.f79371f = ((com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.b) this.f354087f.f292782d).f77340d;
        wAMagicBrushFrameLaunchParams.f79373h = this.f354088g;
        i iVar = this.f354085d;
        wAMagicBrushFrameLaunchParams.f79381i = ((z) iVar).c();
        wAMagicBrushFrameLaunchParams.f79382m = p4.f139364h;
        o.e(iVar, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.magicbrush_frame.mb_host.MBFrameBizHostImpl");
        h0Var.a(wAMagicBrushFrameLaunchParams, (z) iVar);
        return f0.f319900a;
    }
}
