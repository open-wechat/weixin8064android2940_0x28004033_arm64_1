package ff4;

import com.tencent.mm.storage.y2;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import rg0.j1;
import wq4.qi3;

/* loaded from: classes6.dex */
public final class f extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ qi3 f228726d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(qi3 qi3Var) {
        super(0);
        this.f228726d = qi3Var;
    }

    @Override // di5.a
    public Object invoke() {
        byte[] byteArray = this.f228726d.toByteArray();
        o.f(byteArray, "toByteArray(...)");
        j1.u().d().x(y2.USERINFO_WECOIN_PAGE_INFO_RESPONSE_STRING_SYNC, new String(byteArray, wk5.c.f393262c));
        return f0.f319900a;
    }
}
