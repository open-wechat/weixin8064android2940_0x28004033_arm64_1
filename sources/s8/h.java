package s8;

import android.os.Parcel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes15.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final long f353731a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f353732b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f353733c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f353734d;

    /* renamed from: e, reason: collision with root package name */
    public final long f353735e;

    /* renamed from: f, reason: collision with root package name */
    public final List f353736f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f353737g;

    /* renamed from: h, reason: collision with root package name */
    public final long f353738h;

    /* renamed from: i, reason: collision with root package name */
    public final int f353739i;

    /* renamed from: j, reason: collision with root package name */
    public final int f353740j;

    /* renamed from: k, reason: collision with root package name */
    public final int f353741k;

    public h(long j16, boolean z16, boolean z17, boolean z18, List list, long j17, boolean z19, long j18, int i16, int i17, int i18) {
        this.f353731a = j16;
        this.f353732b = z16;
        this.f353733c = z17;
        this.f353734d = z18;
        this.f353736f = Collections.unmodifiableList(list);
        this.f353735e = j17;
        this.f353737g = z19;
        this.f353738h = j18;
        this.f353739i = i16;
        this.f353740j = i17;
        this.f353741k = i18;
    }

    public h(Parcel parcel) {
        this.f353731a = parcel.readLong();
        this.f353732b = parcel.readByte() == 1;
        this.f353733c = parcel.readByte() == 1;
        this.f353734d = parcel.readByte() == 1;
        int i16 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i16);
        for (int i17 = 0; i17 < i16; i17++) {
            arrayList.add(new g(parcel.readInt(), parcel.readLong()));
        }
        this.f353736f = Collections.unmodifiableList(arrayList);
        this.f353735e = parcel.readLong();
        this.f353737g = parcel.readByte() == 1;
        this.f353738h = parcel.readLong();
        this.f353739i = parcel.readInt();
        this.f353740j = parcel.readInt();
        this.f353741k = parcel.readInt();
    }
}
