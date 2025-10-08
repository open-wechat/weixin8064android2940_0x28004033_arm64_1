package nb4;

import java.nio.IntBuffer;
import oh5.f0;

/* loaded from: classes13.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f309673d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar) {
        super(1);
        this.f309673d = iVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IntBuffer it = (IntBuffer) obj;
        kotlin.jvm.internal.o.g(it, "it");
        di5.l lVar = this.f309673d.f309685j;
        if (lVar != null) {
            lVar.invoke(it);
        }
        return f0.f319900a;
    }
}
