package o71;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import c71.q1;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes8.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f317010d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Uri f317011e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(q1 q1Var, Uri uri) {
        super(1);
        this.f317010d = q1Var;
        this.f317011e = uri;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [h9.k] */
    @Override // di5.l
    public Object invoke(Object obj) throws PackageManager.NameNotFoundException {
        h9.q qVar;
        h9.j jVarW3;
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (c.f317009b) {
            q1 q1Var = this.f317010d;
            h9.q qVarCreateDataSource = (q1Var == null || (jVarW3 = q1Var.W3()) == null) ? null : jVarW3.createDataSource();
            if (qVarCreateDataSource == null) {
                return null;
            }
            qVar = qVarCreateDataSource;
        } else {
            Context context = a3.f181960a;
            q71.a aVar = z.f317062a;
            String strA = m71.e0.a(context);
            h9.a0 a0Var = new h9.a0();
            qVar = new h9.q(context.getApplicationContext(), aVar, c.f317009b ? new a(strA, null, aVar, 8000, 8000, true, a0Var) : new h9.s(strA, null, aVar, 8000, 8000, true, a0Var));
        }
        return new n71.a(qVar, this.f317011e, null, 4, null);
    }
}
