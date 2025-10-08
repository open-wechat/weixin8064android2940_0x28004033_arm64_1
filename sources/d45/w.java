package d45;

import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.Map;
import sn0.g0;

/* loaded from: classes7.dex */
public final class w implements fs4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f208164a;

    public w(String str) {
        this.f208164a = str;
    }

    @Override // fs4.a
    public void a(long j16, Map params) {
        kotlin.jvm.internal.o.g(params, "params");
        i8 i8VarN = g0.U0.n(this.f208164a, j16);
        if (i8VarN != null) {
            y.f208167d.e(i8VarN, params, i8VarN.S0() == 2);
        }
        y yVar = y.f208167d;
        synchronized (yVar.f233191c) {
            ((ArrayList) yVar.f233191c).remove(Long.valueOf(j16));
        }
    }
}
