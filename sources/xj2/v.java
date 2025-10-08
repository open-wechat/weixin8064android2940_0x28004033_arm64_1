package xj2;

import com.tencent.mm.R;
import java.util.Arrays;
import md2.k4;
import wq4.uz1;

/* loaded from: classes3.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f424240d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(y yVar) {
        super(0);
        this.f424240d = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        y yVar = this.f424240d;
        uz1 uz1Var = (uz1) ((zd2.x0) yVar.c(zd2.x0.class)).f444317q.getCustom(44);
        long j16 = uz1Var != null ? uz1Var.getLong(1) : 0L;
        if (j16 <= 0) {
            return "";
        }
        String string = yVar.f424185b.getString(R.string.dtv);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{k4.f304092a.T(j16, 4)}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return str;
    }
}
