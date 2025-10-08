package wb;

import java.util.ConcurrentModificationException;

/* loaded from: classes11.dex */
public abstract class o {

    /* renamed from: d, reason: collision with root package name */
    public final b f390297d;

    /* renamed from: e, reason: collision with root package name */
    public int f390298e;

    /* renamed from: f, reason: collision with root package name */
    public int f390299f;

    public o(b bVar) {
        this.f390297d = bVar;
        this.f390298e = bVar.f390277d;
        this.f390299f = bVar.d();
    }

    public boolean hasNext() {
        return nextIndex() >= 0;
    }

    public abstract int nextIndex();

    public void remove() {
        int i16 = this.f390298e;
        b bVar = this.f390297d;
        if (i16 != bVar.f390277d) {
            throw new ConcurrentModificationException();
        }
        int i17 = bVar.f390279f;
        if (i17 < 0) {
            throw new IllegalStateException("Unpaired stop/startCompactingOnRemove");
        }
        bVar.f390279f = i17 - bVar.d();
        try {
            bVar.l(this.f390299f);
            int i18 = bVar.f390279f;
            if (i18 >= 0) {
                throw new IllegalStateException("Unpaired stop/startCompactingOnRemove");
            }
            bVar.f390279f = i18 + bVar.d();
            this.f390298e--;
        } catch (Throwable th6) {
            int i19 = bVar.f390279f;
            if (i19 >= 0) {
                throw new IllegalStateException("Unpaired stop/startCompactingOnRemove");
            }
            bVar.f390279f = i19 + bVar.d();
            throw th6;
        }
    }
}
