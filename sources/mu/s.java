package mu;

import com.tencent.mm.sdk.platformtools.m2;
import nk0.x;
import oh5.f0;

/* loaded from: classes8.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f306915d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f306916e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(x xVar, v vVar) {
        super(0);
        this.f306915d = xVar;
        this.f306916e = vVar;
    }

    @Override // di5.a
    public Object invoke() {
        x xVar = this.f306915d;
        if (xVar.f312500g > 0) {
            m2.j("MicroMsg.MagicSclEcsTLFlutterPluginBase", "saveCardHeight " + xVar, null);
            this.f306916e.t(xVar.f312494a, xVar.f312500g);
        }
        return f0.f319900a;
    }
}
