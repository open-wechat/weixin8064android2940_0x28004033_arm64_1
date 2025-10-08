package androidx.compose.ui.platform;

import android.os.Parcel;
import android.util.Base64;

/* loaded from: classes12.dex */
public final class n2 {

    /* renamed from: a, reason: collision with root package name */
    public final Parcel f6345a;

    public n2(String string) {
        kotlin.jvm.internal.o.g(string, "string");
        Parcel parcelObtain = Parcel.obtain();
        kotlin.jvm.internal.o.f(parcelObtain, "obtain()");
        this.f6345a = parcelObtain;
        byte[] bArrDecode = Base64.decode(string, 0);
        parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
        parcelObtain.setDataPosition(0);
    }

    public final int a() {
        return this.f6345a.dataAvail();
    }

    public final float b() {
        return this.f6345a.readFloat();
    }

    public final long c() {
        byte b16 = this.f6345a.readByte();
        long j16 = b16 == 1 ? 4294967296L : b16 == 2 ? 8589934592L : 0L;
        return i3.v.a(j16, 0L) ? i3.t.f266517c : i3.u.d(j16, b());
    }
}
