package dy4;

import com.tencent.mm.storage.i8;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f217022a = new b();

    public final boolean a(i8 msg) {
        bn4.a aVar;
        o.g(msg, "msg");
        boolean z16 = false;
        if (msg.S0() != 2 || msg.P0() <= 0) {
            return false;
        }
        qn4.c cVar = new qn4.c();
        String strJ = msg.j();
        if (strJ == null) {
            strJ = "";
        }
        cVar.fromXml(strJ);
        bn4.b bVarM = cVar.m();
        if (bVarM != null && (aVar = (bn4.a) bVarM.getCustom(bVarM.f17155e + 8)) != null && aVar.u() == msg.P0()) {
            z16 = true;
        }
        return !z16;
    }
}
