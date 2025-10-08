package p5;

import android.os.Parcel;
import android.util.SparseIntArray;

/* loaded from: classes11.dex */
public class d extends c {

    /* renamed from: d */
    public final SparseIntArray f324404d;

    /* renamed from: e */
    public final Parcel f324405e;

    /* renamed from: f */
    public final int f324406f;

    /* renamed from: g */
    public final int f324407g;

    /* renamed from: h */
    public final String f324408h;

    /* renamed from: i */
    public int f324409i;

    /* renamed from: j */
    public int f324410j;

    /* renamed from: k */
    public int f324411k;

    public d(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new t0.b(), new t0.b(), new t0.b());
    }

    @Override // p5.c
    public c a() {
        Parcel parcel = this.f324405e;
        int iDataPosition = parcel.dataPosition();
        int i16 = this.f324410j;
        if (i16 == this.f324406f) {
            i16 = this.f324407g;
        }
        return new d(parcel, iDataPosition, i16, this.f324408h + "  ", this.f324401a, this.f324402b, this.f324403c);
    }

    @Override // p5.c
    public boolean e(int i16) {
        while (this.f324410j < this.f324407g) {
            int i17 = this.f324411k;
            if (i17 == i16) {
                return true;
            }
            if (String.valueOf(i17).compareTo(String.valueOf(i16)) > 0) {
                return false;
            }
            int i18 = this.f324410j;
            Parcel parcel = this.f324405e;
            parcel.setDataPosition(i18);
            int i19 = parcel.readInt();
            this.f324411k = parcel.readInt();
            this.f324410j += i19;
        }
        return this.f324411k == i16;
    }

    @Override // p5.c
    public void i(int i16) {
        int i17 = this.f324409i;
        SparseIntArray sparseIntArray = this.f324404d;
        Parcel parcel = this.f324405e;
        if (i17 >= 0) {
            int i18 = sparseIntArray.get(i17);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i18);
            parcel.writeInt(iDataPosition - i18);
            parcel.setDataPosition(iDataPosition);
        }
        this.f324409i = i16;
        sparseIntArray.put(i16, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i16);
    }

    public d(Parcel parcel, int i16, int i17, String str, t0.b bVar, t0.b bVar2, t0.b bVar3) {
        super(bVar, bVar2, bVar3);
        this.f324404d = new SparseIntArray();
        this.f324409i = -1;
        this.f324411k = -1;
        this.f324405e = parcel;
        this.f324406f = i16;
        this.f324407g = i17;
        this.f324410j = i16;
        this.f324408h = str;
    }
}
