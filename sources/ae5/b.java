package ae5;

/* loaded from: classes11.dex */
public abstract class b extends be5.a {

    /* renamed from: b, reason: collision with root package name */
    public final int f2756b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2757c;

    public b(int i16, int i17) {
        this.f2756b = i16;
        this.f2757c = i17;
    }

    @Override // be5.b
    public synchronized boolean b(h hVar) {
        boolean z16;
        int i16 = hVar.f2762b.f2760c.get();
        int iIntValue = this.f2756b;
        Object obj = hVar.f2762b.f2758a.get("LIMIT");
        if (obj != null) {
            iIntValue = ((Integer) obj).intValue();
        }
        z16 = iIntValue > i16;
        if (!z16 && iIntValue >= this.f2756b) {
            hVar.f2762b.f2758a.put("LIMIT", Integer.valueOf(this.f2757c));
        }
        return z16;
    }

    @Override // be5.a, be5.b
    public synchronized void c(h hVar) {
        super.c(hVar);
        Object obj = hVar.f2762b.f2758a.get("LIMIT");
        if ((obj == null ? 0 : ((Integer) obj).intValue()) <= this.f2757c) {
            hVar.f2762b.f2758a.put("LIMIT", Integer.valueOf(this.f2756b));
        }
    }
}
