package t54;

import com.tencent.mm.sdk.platformtools.m2;
import s44.s0;

/* loaded from: classes9.dex */
public class a0 extends r {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(String userName, s0 statusUpdate, String statusId) {
        super(statusUpdate, userName, statusId);
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(statusUpdate, "statusUpdate");
        kotlin.jvm.internal.o.g(statusId, "statusId");
    }

    @Override // t54.r
    public void b() {
        StringBuilder sb6 = new StringBuilder("StatusCardListener onChange username=");
        String str = this.f361650a;
        sb6.append(str);
        sb6.append(", statusId=");
        String str2 = this.f361651b;
        sb6.append(str2);
        m2.j("MicroMsg.TextStatus.StatusCardListener", sb6.toString(), null);
        Object obj = a().get();
        s0 s0Var = obj instanceof s0 ? (s0) obj : null;
        if (s0Var == null) {
            return;
        }
        if (str2 == null || str2.length() == 0) {
            s0Var.o2(str);
        } else {
            s0Var.f3(str2);
        }
    }

    public /* synthetic */ a0(String str, s0 s0Var, String str2, int i16, kotlin.jvm.internal.i iVar) {
        this(str, s0Var, (i16 & 4) != 0 ? "" : str2);
    }
}
