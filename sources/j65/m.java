package j65;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes10.dex */
public class m implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public final Iterator f277707d;

    /* renamed from: e, reason: collision with root package name */
    public final j f277708e;

    /* renamed from: f, reason: collision with root package name */
    public k f277709f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f277710g;

    /* renamed from: h, reason: collision with root package name */
    public Object f277711h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f277712i;

    public m(Iterator it, j jVar, k kVar, boolean z16) {
        this.f277707d = it;
        this.f277708e = jVar;
        this.f277709f = kVar;
        this.f277710g = z16;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f277712i) {
            return true;
        }
        do {
            Iterator it = this.f277707d;
            if (!it.hasNext()) {
                k kVar = this.f277709f;
                if (kVar == null) {
                    return false;
                }
                kVar.e();
                this.f277709f = null;
                return false;
            }
            Object objD = this.f277708e.d(it.next());
            this.f277711h = objD;
            if (objD != null) {
                break;
            }
        } while (!this.f277710g);
        this.f277712i = true;
        return true;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.f277712i && !hasNext()) {
            throw new NoSuchElementException();
        }
        Object obj = this.f277711h;
        this.f277711h = null;
        this.f277712i = false;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove");
    }
}
