package mi2;

import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.xc0;

/* loaded from: classes10.dex */
public final class j extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k f305483d;

    /* renamed from: e */
    public final /* synthetic */ String f305484e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, String str) {
        super(0);
        this.f305483d = kVar;
        this.f305484e = str;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f305483d;
        li2.e eVar = kVar.f305491g;
        if (eVar != null) {
            eVar.e();
        }
        kVar.f305486b = 0;
        String str = this.f305484e;
        o.g(str, "<set-?>");
        kVar.f305493i = str;
        kVar.f305492h.clear();
        if (str.length() > 0) {
            k.a(kVar);
        } else {
            kVar.f305488d.v(0, 0, new xc0(), 0, 0);
        }
        return f0.f319900a;
    }
}
