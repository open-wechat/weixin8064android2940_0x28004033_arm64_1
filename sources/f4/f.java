package f4;

/* loaded from: classes12.dex */
public class f implements e {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f225780a;

    /* renamed from: b, reason: collision with root package name */
    public int f225781b;

    public f(int i16) {
        if (i16 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f225780a = new Object[i16];
    }

    public Object a() {
        int i16 = this.f225781b;
        if (i16 <= 0) {
            return null;
        }
        int i17 = i16 - 1;
        Object[] objArr = this.f225780a;
        Object obj = objArr[i17];
        objArr[i17] = null;
        this.f225781b = i16 - 1;
        return obj;
    }

    public boolean b(Object obj) {
        int i16;
        Object[] objArr;
        boolean z16;
        int i17 = 0;
        while (true) {
            i16 = this.f225781b;
            objArr = this.f225780a;
            if (i17 >= i16) {
                z16 = false;
                break;
            }
            if (objArr[i17] == obj) {
                z16 = true;
                break;
            }
            i17++;
        }
        if (z16) {
            throw new IllegalStateException("Already in the pool!");
        }
        if (i16 >= objArr.length) {
            return false;
        }
        objArr[i16] = obj;
        this.f225781b = i16 + 1;
        return true;
    }
}
