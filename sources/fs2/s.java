package fs2;

import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public abstract class s extends c {

    /* renamed from: n, reason: collision with root package name */
    public final t f233105n;

    /* renamed from: o, reason: collision with root package name */
    public u f233106o;

    /* renamed from: p, reason: collision with root package name */
    public final WeakReference f233107p;

    public s(t tVar) {
        this.f233105n = tVar;
        this.f233107p = new WeakReference(tVar.f233121m);
        if (tVar.f233124p) {
            return;
        }
        tVar.f233121m = null;
    }

    @Override // fs2.c
    public boolean i() {
        WeakReference weakReference = this.f233107p;
        t tVar = this.f233105n;
        if (!x8.K0(tVar.f233111c)) {
            try {
                tVar.f233111c = new String(tVar.f233111c.getBytes("UTF8"), "UTF8");
            } catch (UnsupportedEncodingException unused) {
            }
        }
        u uVar = new u(tVar);
        this.f233106o = uVar;
        try {
            try {
                uVar.f233127b = this;
                p(uVar);
                this.f233106o.f233128c = 0;
                q3 q3Var = tVar.f233122n;
                if (q3Var == null) {
                    es2.x xVar = (es2.x) weakReference.get();
                    if (xVar != null) {
                        xVar.H0(this.f233106o);
                    }
                } else {
                    q3Var.post(new r(this));
                }
                return true;
            } catch (Exception e16) {
                if (e16 instanceof InterruptedException) {
                    this.f233106o.f233128c = 1;
                } else {
                    this.f233106o.f233128c = -1;
                }
                throw e16;
            }
        } catch (Throwable th6) {
            q3 q3Var2 = tVar.f233122n;
            if (q3Var2 == null) {
                es2.x xVar2 = (es2.x) weakReference.get();
                if (xVar2 != null) {
                    xVar2.H0(this.f233106o);
                }
            } else {
                q3Var2.post(new r(this));
            }
            throw th6;
        }
    }

    @Override // fs2.c
    public void n() {
        this.f233038e = true;
        this.f233105n.f233121m = null;
    }

    public void p(u uVar) {
        uVar.f233129d = q.b(this.f233105n.f233111c, false);
        uVar.f233128c = -5;
    }
}
