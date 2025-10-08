package un5;

/* loaded from: classes14.dex */
public final class c implements rn5.i {

    /* renamed from: d, reason: collision with root package name */
    public final d f374446d;

    public c(d dVar) {
        this.f374446d = dVar;
    }

    @Override // tn5.b
    public void call(Object obj) {
        boolean z16;
        rn5.r rVar = (rn5.r) obj;
        if (!this.f374446d.compareAndSet(null, rVar)) {
            rVar.onError(new IllegalStateException("Only one subscriber allowed!"));
            return;
        }
        rVar.e(new co5.b(new b(this)));
        synchronized (this.f374446d.f374450d) {
            d dVar = this.f374446d;
            if (dVar.f374451e) {
                z16 = false;
            } else {
                z16 = true;
                dVar.f374451e = true;
            }
        }
        if (!z16) {
            return;
        }
        j jVar = j.f374470a;
        while (true) {
            Object objPoll = this.f374446d.f374452f.poll();
            if (objPoll != null) {
                jVar.a((rn5.m) this.f374446d.get(), objPoll);
            } else {
                synchronized (this.f374446d.f374450d) {
                    if (this.f374446d.f374452f.isEmpty()) {
                        this.f374446d.f374451e = false;
                        return;
                    }
                }
            }
        }
    }
}
