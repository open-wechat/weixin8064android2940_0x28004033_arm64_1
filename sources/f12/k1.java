package f12;

import android.os.Message;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.n3;
import x52.nl;

/* loaded from: classes12.dex */
public final class k1 implements n3 {

    /* renamed from: d */
    public final /* synthetic */ s1 f225538d;

    public k1(s1 s1Var) {
        this.f225538d = s1Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        kotlin.jvm.internal.o.g(it, "it");
        if (it.what != 999) {
            return true;
        }
        Object obj = it.obj;
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "";
        }
        s1 s1Var = this.f225538d;
        s1Var.getClass();
        nl nlVar = nl.f420402a;
        if (((Number) ((o32.g) ((oh5.n) nl.O0).getValue()).p()).intValue() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveDNSParseService", "startAllLiveDNSParse: switch is off, source=".concat(str), null);
        } else {
            s1Var.f225579e = SystemClock.elapsedRealtime();
            ah0.v.N("FinderLiveDNSParseService", new r1(str, s1Var));
        }
        s1Var.Ca("handlerLoop");
        return true;
    }
}
