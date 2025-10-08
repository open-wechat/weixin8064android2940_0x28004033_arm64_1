package ee5;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes11.dex */
public final class t implements Handler.Callback {

    /* renamed from: f */
    public final s f220804f;

    /* renamed from: n */
    public r[] f220809n;

    /* renamed from: d */
    public final Handler f220802d = yd5.d.a("SerialQueueLeader", this);

    /* renamed from: e */
    public final AtomicBoolean f220803e = new AtomicBoolean(false);

    /* renamed from: g */
    public boolean f220805g = false;

    /* renamed from: h */
    public final HashSet f220806h = new HashSet();

    /* renamed from: i */
    public final LinkedList f220807i = new LinkedList();

    /* renamed from: m */
    public final LinkedList f220808m = new LinkedList();

    public t(s sVar) {
        this.f220804f = sVar;
    }

    public void a() {
        synchronized (this) {
            this.f220802d.removeMessages(1);
            Iterator it = this.f220807i.iterator();
            while (it.hasNext()) {
                v vVar = (v) it.next();
                if (!vVar.isCancelled()) {
                    vVar.cancel(false);
                }
            }
            this.f220807i.clear();
            Iterator it5 = this.f220806h.iterator();
            while (it5.hasNext()) {
                v vVar2 = (v) it5.next();
                if (!vVar2.isCancelled()) {
                    vVar2.cancel(false);
                }
            }
            this.f220806h.clear();
        }
    }

    public boolean b(p pVar) {
        synchronized (this) {
            Iterator it = this.f220806h.iterator();
            while (it.hasNext()) {
                if (pVar.a((v) it.next())) {
                    return true;
                }
            }
            Iterator it5 = this.f220807i.iterator();
            while (it5.hasNext()) {
                if (pVar.a((v) it5.next())) {
                    return true;
                }
            }
            return false;
        }
    }

    public List c() {
        LinkedList linkedList;
        LinkedList linkedList2 = new LinkedList();
        synchronized (this) {
            linkedList = new LinkedList(this.f220807i);
            linkedList.addAll(this.f220806h);
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            linkedList2.add(((v) it.next()).getKey());
        }
        return linkedList2;
    }

    public void d(long j16, v vVar) {
        synchronized (this) {
            if (this.f220803e.get()) {
                return;
            }
            if (vVar == null) {
                return;
            }
            if (vVar.isCancelled()) {
                return;
            }
            if (j16 > 0) {
                Message messageObtainMessage = this.f220802d.obtainMessage();
                messageObtainMessage.obj = vVar;
                messageObtainMessage.what = 1;
                synchronized (this) {
                    this.f220806h.add(vVar);
                    this.f220802d.sendMessageAtTime(messageObtainMessage, SystemClock.uptimeMillis() + j16);
                }
                return;
            }
            boolean zIsEmpty = this.f220807i.isEmpty();
            if (!zIsEmpty || this.f220805g) {
                if (zIsEmpty || j16 == Long.MIN_VALUE) {
                    this.f220807i.addFirst(vVar);
                } else {
                    this.f220807i.addLast(vVar);
                }
                return;
            }
            this.f220805g = true;
            s sVar = this.f220804f;
            Objects.requireNonNull(sVar);
            vVar.f220811z = (d) sVar;
            ((ce5.b) vVar.f210814r).c(vVar);
        }
    }

    public final void e() {
        int size;
        synchronized (this) {
            size = this.f220808m.size();
            if (size > 0) {
                if (this.f220809n == null) {
                    this.f220809n = new r[size];
                }
                this.f220809n = (r[]) this.f220808m.toArray(this.f220809n);
            }
        }
        if (size <= 0) {
            return;
        }
        r[] rVarArr = this.f220809n;
        r rVar = rVarArr[0];
        rVarArr[0] = null;
        try {
            throw null;
        } catch (Throwable th6) {
            synchronized (this) {
                this.f220808m.remove((Object) null);
                throw th6;
            }
        }
    }

    public boolean g() {
        if (!this.f220803e.compareAndSet(false, true)) {
            return false;
        }
        synchronized (this) {
            a();
            this.f220805g = false;
        }
        return true;
    }

    public void h(q qVar) {
        Objects.requireNonNull(qVar);
        synchronized (this) {
            Iterator it = this.f220806h.iterator();
            while (it.hasNext()) {
                v vVar = (v) it.next();
                if (qVar.a(vVar)) {
                    this.f220802d.removeMessages(1, vVar);
                    if (!vVar.isCancelled()) {
                        vVar.cancel(false);
                    }
                    it.remove();
                }
            }
            Iterator it5 = this.f220807i.iterator();
            while (it5.hasNext()) {
                v vVar2 = (v) it5.next();
                if (qVar.a(vVar2)) {
                    if (!vVar2.isCancelled()) {
                        vVar2.cancel(false);
                    }
                    it5.remove();
                }
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            return false;
        }
        synchronized (this) {
            if (!this.f220806h.remove(message.obj)) {
                return false;
            }
            d(0L, (v) message.obj);
            return true;
        }
    }
}
