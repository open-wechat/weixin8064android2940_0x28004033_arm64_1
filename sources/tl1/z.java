package tl1;

/* loaded from: classes4.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f365435a;

    /* renamed from: b, reason: collision with root package name */
    public final int f365436b;

    /* renamed from: c, reason: collision with root package name */
    public final int f365437c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f365438d = oh5.h.a(new w(this));

    public z(byte[] bArr, int i16, int i17) {
        this.f365435a = bArr;
        this.f365436b = i16;
        this.f365437c = i17;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02de A[EDGE_INSN: B:151:0x02de->B:120:0x02de BREAK  A[LOOP:0: B:108:0x02b9->B:155:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[LOOP:0: B:108:0x02b9->B:155:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 881
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tl1.z.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("SyncTask(dataBytes=");
        byte[] bArr = this.f365435a;
        sb6.append(bArr != null ? Integer.valueOf(bArr.length) : null);
        sb6.append(", bizBit=");
        sb6.append(this.f365436b);
        sb6.append(", syncScene=");
        sb6.append(this.f365437c);
        sb6.append(" @");
        sb6.append(hashCode());
        sb6.append(')');
        return sb6.toString();
    }
}
