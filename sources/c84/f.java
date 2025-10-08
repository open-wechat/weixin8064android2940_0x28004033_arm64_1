package c84;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes9.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r f20868d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(r rVar) {
        super(0);
        this.f20868d = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        r rVar = this.f20868d;
        String str = rVar.f20904l;
        StringBuilder sb6 = new StringBuilder("seekend, callback:");
        sb6.append(rVar.f20893a);
        sb6.append(", null?");
        sb6.append(rVar.f20893a == null);
        m2.j(str, sb6.toString(), null);
        a84.a aVar = rVar.f20893a;
        if (aVar != null) {
            a84.a.a(aVar, 10, null, 2, null);
        }
        return f0.f319900a;
    }
}
