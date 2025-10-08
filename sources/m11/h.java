package m11;

import com.tencent.mm.plugin.appbrand.launching.y5;
import di5.p;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes8.dex */
public final class h extends q implements p {

    /* renamed from: d */
    public final /* synthetic */ i f301955d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar) {
        super(2);
        this.f301955d = iVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y5 error = (y5) obj;
        o.g(error, "error");
        i iVar = this.f301955d;
        iVar.a(6, "onError(" + error + ", " + ((String) obj2) + ')');
        switch (error.ordinal()) {
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                o11.f fVar = o11.f.INSTANCE;
                boolean z16 = iVar.f301959d;
                int i16 = z16 ? 50 : 49;
                int i17 = iVar.f301958c;
                fVar.b(i17, i16);
                if (y5.f80530h == error) {
                    fVar.b(i17, z16 ? 59 : 58);
                    break;
                }
                break;
            default:
                i.b(iVar, false);
                break;
        }
        iVar.f301957b.invoke(Boolean.FALSE);
        return f0.f319900a;
    }
}
