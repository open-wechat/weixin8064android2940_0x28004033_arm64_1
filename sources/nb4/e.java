package nb4;

import java.util.Iterator;
import oh5.f0;

/* loaded from: classes13.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f309669d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f309670e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(i iVar, boolean z16) {
        super(0);
        this.f309669d = iVar;
        this.f309670e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        r rVar = this.f309669d.f309680e;
        boolean z16 = this.f309670e;
        rVar.f309721d = z16;
        Iterator it = rVar.f309722e.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(z16);
        }
        return f0.f319900a;
    }
}
