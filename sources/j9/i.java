package j9;

/* loaded from: classes14.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public int f278598a;

    /* renamed from: b, reason: collision with root package name */
    public long[] f278599b = new long[32];

    public long a(int i16) {
        if (i16 >= 0 && i16 < this.f278598a) {
            return this.f278599b[i16];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i16 + ", size is " + this.f278598a);
    }
}
