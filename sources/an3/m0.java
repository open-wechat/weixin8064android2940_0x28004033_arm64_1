package an3;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class m0 implements k0 {

    /* renamed from: a */
    public final String f4698a;

    /* renamed from: b */
    public final v f4699b;

    /* renamed from: c */
    public long f4700c;

    /* renamed from: d */
    public long f4701d;

    /* renamed from: e */
    public long f4702e;

    /* renamed from: f */
    public l0 f4703f;

    public m0(String session, v vVar) {
        kotlin.jvm.internal.o.g(session, "session");
        this.f4698a = session;
        this.f4699b = vVar;
    }

    @Override // an3.v
    public void a(DialogInterface dialogInterface, int i16) {
        v vVar = this.f4699b;
        if (vVar != null) {
            vVar.a(dialogInterface, i16);
        }
    }

    @Override // an3.v
    public void onCancel(DialogInterface dialogInterface) {
        v vVar = this.f4699b;
        if (vVar != null) {
            vVar.onCancel(dialogInterface);
        }
    }

    @Override // an3.v
    public void onShow(DialogInterface dialogInterface) {
        v vVar = this.f4699b;
        if (vVar != null) {
            vVar.onShow(dialogInterface);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        l0 l0Var = this.f4703f;
        if (l0Var != null) {
            l0Var.f4693f = jCurrentTimeMillis - this.f4700c;
        }
        Object[] objArr = new Object[2];
        objArr[0] = this.f4698a;
        objArr[1] = l0Var != null ? Long.valueOf(l0Var.f4693f) : null;
        m2.j("MicroMsg.ScanBoxDialogViewListenerImpl", "onShow session: %s, cost: %s", objArr);
        l0 l0Var2 = this.f4703f;
        if (l0Var2 != null) {
            l0Var2.a();
        }
    }
}
