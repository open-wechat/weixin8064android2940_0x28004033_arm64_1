package ob4;

import com.tencent.mm.sdk.platformtools.m2;
import java.nio.IntBuffer;
import oh5.f0;

/* loaded from: classes5.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f317712d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f317713e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, di5.p pVar) {
        super(1);
        this.f317712d = lVar;
        this.f317713e = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IntBuffer it = (IntBuffer) obj;
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("MicroMsg.VLogDecoder", "on Snapshot callback, frameCount:" + this.f317712d.f317718e, null);
        di5.p pVar = this.f317713e;
        if (pVar != null) {
            pVar.invoke(it, Integer.valueOf(this.f317712d.f317718e));
        }
        return f0.f319900a;
    }
}
