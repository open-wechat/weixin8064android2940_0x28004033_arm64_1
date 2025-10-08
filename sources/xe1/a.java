package xe1;

import bf1.t;
import com.tencent.mm.plugin.appbrand.skyline.nativeview.r0;

/* loaded from: classes8.dex */
public final class a extends com.tencent.mm.plugin.appbrand.extendplugin.h {

    /* renamed from: e, reason: collision with root package name */
    public static final a f422837e = new a();

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.tencent.mm.plugin.appbrand.extendplugin.h, lf.c
    public lf.b M5(String type) {
        kotlin.jvm.internal.o.g(type, "type");
        switch (type.hashCode()) {
            case -1960115589:
                if (type.equals("voiproom")) {
                    return new z71.j();
                }
                break;
            case -1190716580:
                if (type.equals("nativeView")) {
                    return new r0();
                }
                break;
            case 112202875:
                if (type.equals("video")) {
                    t tVar = new t();
                    n nVar = n.f422849a;
                    p003if.f fVar = new p003if.f(((Boolean) ((oh5.n) n.f422862n).getValue()).booleanValue(), tVar);
                    tVar.f15038a = fVar;
                    fVar.F(new bf1.a());
                    return fVar;
                }
                break;
            case 113005369:
                if (type.equals("webgl")) {
                    return new s41.h();
                }
                break;
        }
        return super.M5(type);
    }
}
