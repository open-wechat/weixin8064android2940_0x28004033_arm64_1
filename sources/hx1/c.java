package hx1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import wq4.pm3;
import wq4.qm3;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final ReentrantLock f265556a;

    /* renamed from: b, reason: collision with root package name */
    public final Condition f265557b;

    /* renamed from: c, reason: collision with root package name */
    public final Condition f265558c;

    public c() {
        qm3 qm3VarA = a();
        if (qm3VarA == null) {
            qm3 qm3Var = new qm3();
            qm3Var.f408391e = 10;
            b(qm3Var);
        } else if (qm3VarA.f408391e <= 0) {
            qm3VarA.f408391e = 10;
            b(qm3VarA);
        }
        ReentrantLock reentrantLock = new ReentrantLock(true);
        this.f265556a = reentrantLock;
        this.f265557b = reentrantLock.newCondition();
        this.f265558c = reentrantLock.newCondition();
    }

    public static qm3 a() {
        byte[] bArrA = gx1.c.a("key_hellhound_msgQ");
        if (bArrA != null && bArrA.length > 0) {
            qm3 qm3Var = new qm3();
            try {
                qm3Var.parseFrom(bArrA);
                return qm3Var;
            } catch (IOException e16) {
                m2.n("HABBYGE-MALI.HellMsgQDao", e16, "HellMsgQDao, _read, crash: %s", e16.getMessage());
            }
        }
        return null;
    }

    public static void b(qm3 qm3Var) {
        if (qm3Var == null) {
            return;
        }
        try {
            gx1.c.d("key_hellhound_msgQ", qm3Var.toByteArray());
        } catch (IOException e16) {
            m2.n("HABBYGE-MALI.HellMsgQDao", e16, "HellMsgQDao, _write, crash: %s", e16.getMessage());
        }
    }

    public void c(b bVar) throws InterruptedException {
        if (bVar == null) {
            return;
        }
        ReentrantLock reentrantLock = this.f265556a;
        reentrantLock.lockInterruptibly();
        while (true) {
            try {
                qm3 qm3VarA = a();
                if ((qm3VarA == null ? 0 : qm3VarA.f408390d.size()) != 10) {
                    break;
                } else {
                    this.f265558c.await();
                }
            } finally {
                reentrantLock.unlock();
            }
        }
        qm3 qm3VarA2 = a();
        if (qm3VarA2 == null) {
            qm3VarA2 = new qm3();
        }
        qm3VarA2.f408390d.offerLast(f.b(bVar));
        b(qm3VarA2);
        this.f265557b.signal();
    }

    public b d() throws InterruptedException {
        ReentrantLock reentrantLock = this.f265556a;
        reentrantLock.lockInterruptibly();
        while (true) {
            try {
                qm3 qm3VarA = a();
                if ((qm3VarA == null ? 0 : qm3VarA.f408390d.size()) != 0) {
                    break;
                }
                this.f265557b.await();
            } finally {
                reentrantLock.unlock();
            }
        }
        qm3 qm3VarA2 = a();
        if (qm3VarA2 == null) {
            qm3VarA2 = new qm3();
            b(qm3VarA2);
        }
        pm3 pm3Var = (pm3) qm3VarA2.f408390d.pollFirst();
        b(qm3VarA2);
        this.f265558c.signal();
        return f.a(pm3Var);
    }
}
