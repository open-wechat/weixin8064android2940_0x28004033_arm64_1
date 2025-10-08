package o80;

import com.tencent.mm.modelsimple.d1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import java.lang.ref.WeakReference;
import rg0.j1;

/* loaded from: classes7.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public static final k f317304a = new k();

    /* renamed from: b, reason: collision with root package name */
    public static WeakReference f317305b;

    public final void a(i8 i8Var, String str, String str2) {
        StringBuilder sb6 = new StringBuilder("doRequestRevokeNetScene() called with: msgId:");
        sb6.append(i8Var != null ? Long.valueOf(i8Var.getMsgId()) : null);
        sb6.append(" msgSvrId:");
        sb6.append(i8Var != null ? Long.valueOf(i8Var.P0()) : null);
        sb6.append(" type:");
        sb6.append(i8Var != null ? Integer.valueOf(i8Var.getType()) : null);
        sb6.append(" status:");
        sb6.append(i8Var != null ? Integer.valueOf(i8Var.S0()) : null);
        sb6.append(" revokeTicket = ");
        sb6.append(str2);
        m2.j("MMRevoke.RevokeMsgHandler", sb6.toString(), null);
        d1 d1Var = new d1(i8Var, str, str2);
        j1.d().a(594, new i(d1Var));
        j1.d().g(d1Var);
    }
}
