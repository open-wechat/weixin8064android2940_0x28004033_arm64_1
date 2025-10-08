package com.tencent.mm.ui.conversation;

/* loaded from: classes7.dex */
public class w7 implements Comparable {

    /* renamed from: f, reason: collision with root package name */
    public static final w7 f195272f = new w7(0, 0);

    /* renamed from: d, reason: collision with root package name */
    public long f195273d;

    /* renamed from: e, reason: collision with root package name */
    public int f195274e;

    public w7() {
        this.f195273d = 0L;
        this.f195274e = 0;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(w7 w7Var) {
        if (this == w7Var) {
            return 0;
        }
        if (w7Var != null && f195272f != w7Var) {
            int i16 = this.f195274e;
            int i17 = w7Var.f195274e;
            if (i16 == i17 && this.f195273d == w7Var.f195273d) {
                return 0;
            }
            if (i16 != i17) {
                return i16 - i17;
            }
            long j16 = this.f195273d - w7Var.f195273d;
            if (j16 < 0) {
                return -1;
            }
            if (j16 == 0) {
                return 0;
            }
        }
        return 1;
    }

    public int hashCode() {
        return (this.f195274e << 31) | ((int) this.f195273d);
    }

    public w7(long j16, int i16) {
        this.f195273d = j16;
        this.f195274e = i16;
    }
}
