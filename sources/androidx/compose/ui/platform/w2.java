package androidx.compose.ui.platform;

import android.os.Parcel;

/* loaded from: classes12.dex */
public final class w2 {

    /* renamed from: a, reason: collision with root package name */
    public Parcel f6477a;

    public w2() {
        Parcel parcelObtain = Parcel.obtain();
        kotlin.jvm.internal.o.f(parcelObtain, "obtain()");
        this.f6477a = parcelObtain;
    }

    public final void a(byte b16) {
        this.f6477a.writeByte(b16);
    }

    public final void b(float f16) {
        this.f6477a.writeFloat(f16);
    }

    public final void c(long j16) {
        long jB = i3.t.b(j16);
        byte b16 = 0;
        if (!i3.v.a(jB, 0L)) {
            if (i3.v.a(jB, 4294967296L)) {
                b16 = 1;
            } else if (i3.v.a(jB, 8589934592L)) {
                b16 = 2;
            }
        }
        a(b16);
        if (i3.v.a(i3.t.b(j16), 0L)) {
            return;
        }
        b(i3.t.c(j16));
    }
}
