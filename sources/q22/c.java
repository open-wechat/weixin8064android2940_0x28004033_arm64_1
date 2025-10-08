package q22;

import b32.g;
import b32.h;
import b32.s1;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import pp2.xa;
import wq4.ns0;
import wq4.ta2;

/* loaded from: classes2.dex */
public final class c implements xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f332547d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f332548e;

    public c(boolean z16, String str) {
        this.f332547d = z16;
        this.f332548e = str;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        ta2 req = (ta2) obj;
        o.g(req, "req");
        o.g(ret, "ret");
        StringBuilder sb6 = new StringBuilder("modMaterialPoiSwitchCallback, isEnable:");
        boolean z16 = this.f332547d;
        sb6.append(z16);
        sb6.append(" ret ");
        sb6.append(ret.getInteger(1));
        sb6.append(' ');
        m2.j("Finder.FinderPoiHelper", sb6.toString(), null);
        if (ret.getInteger(1) == 0) {
            g gVar = h.f11556a;
            s1 s1VarB = gVar.b(this.f332548e);
            long j16 = s1VarB != null ? s1VarB.field_additionalFlag : 0L;
            long j17 = z16 ? j16 | 1024 : (-1025) & j16;
            if (s1VarB != null) {
                s1VarB.field_additionalFlag = j17;
                gVar.o(s1VarB);
            }
        }
    }
}
