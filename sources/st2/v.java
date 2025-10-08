package st2;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes10.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ z f358943d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(z zVar) {
        super(0);
        this.f358943d = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        z zVar = this.f358943d;
        m2.j(zVar.f358956m, "normal fade end", null);
        zVar.f358957n = false;
        di5.a aVar = zVar.f358954h;
        if (aVar != null) {
            aVar.invoke();
        }
        return f0.f319900a;
    }
}
