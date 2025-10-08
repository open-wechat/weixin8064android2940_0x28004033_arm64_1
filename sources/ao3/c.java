package ao3;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import xn3.a0;

/* loaded from: classes13.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f8270d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f8271e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar, a0 a0Var) {
        super(1);
        this.f8270d = fVar;
        this.f8271e = a0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m2.j("MicroMsg.AiScanImageGetProductTask", "addScanProductResultForFullImage success: %s", Boolean.valueOf(zBooleanValue));
        f fVar = this.f8270d;
        if (zBooleanValue) {
            f.a(fVar, this.f8271e);
        } else {
            fVar.f8276e.g(fVar);
        }
        return f0.f319900a;
    }
}
