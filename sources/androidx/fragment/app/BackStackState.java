package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* loaded from: classes12.dex */
final class BackStackState implements Parcelable {
    public static final Parcelable.Creator<BackStackState> CREATOR = new b();

    /* renamed from: d */
    public final int[] f6866d;

    /* renamed from: e */
    public final ArrayList f6867e;

    /* renamed from: f */
    public final int[] f6868f;

    /* renamed from: g */
    public final int[] f6869g;

    /* renamed from: h */
    public final int f6870h;

    /* renamed from: i */
    public final String f6871i;

    /* renamed from: m */
    public final int f6872m;

    /* renamed from: n */
    public final int f6873n;

    /* renamed from: o */
    public final CharSequence f6874o;

    /* renamed from: p */
    public final int f6875p;

    /* renamed from: q */
    public final CharSequence f6876q;

    /* renamed from: r */
    public final ArrayList f6877r;

    /* renamed from: s */
    public final ArrayList f6878s;

    /* renamed from: t */
    public final boolean f6879t;

    public BackStackState(a aVar) {
        int size = aVar.f7020a.size();
        this.f6866d = new int[size * 5];
        if (!aVar.f7026g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f6867e = new ArrayList(size);
        this.f6868f = new int[size];
        this.f6869g = new int[size];
        int i16 = 0;
        int i17 = 0;
        while (i16 < size) {
            h2 h2Var = (h2) aVar.f7020a.get(i16);
            int i18 = i17 + 1;
            this.f6866d[i17] = h2Var.f7004a;
            ArrayList arrayList = this.f6867e;
            Fragment fragment = h2Var.f7005b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.f6866d;
            int i19 = i18 + 1;
            iArr[i18] = h2Var.f7006c;
            int i26 = i19 + 1;
            iArr[i19] = h2Var.f7007d;
            int i27 = i26 + 1;
            iArr[i26] = h2Var.f7008e;
            iArr[i27] = h2Var.f7009f;
            this.f6868f[i16] = h2Var.f7010g.ordinal();
            this.f6869g[i16] = h2Var.f7011h.ordinal();
            i16++;
            i17 = i27 + 1;
        }
        this.f6870h = aVar.f7025f;
        this.f6871i = aVar.f7028i;
        this.f6872m = aVar.f6927s;
        this.f6873n = aVar.f7029j;
        this.f6874o = aVar.f7030k;
        this.f6875p = aVar.f7031l;
        this.f6876q = aVar.f7032m;
        this.f6877r = aVar.f7033n;
        this.f6878s = aVar.f7034o;
        this.f6879t = aVar.f7035p;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeIntArray(this.f6866d);
        parcel.writeStringList(this.f6867e);
        parcel.writeIntArray(this.f6868f);
        parcel.writeIntArray(this.f6869g);
        parcel.writeInt(this.f6870h);
        parcel.writeString(this.f6871i);
        parcel.writeInt(this.f6872m);
        parcel.writeInt(this.f6873n);
        TextUtils.writeToParcel(this.f6874o, parcel, 0);
        parcel.writeInt(this.f6875p);
        TextUtils.writeToParcel(this.f6876q, parcel, 0);
        parcel.writeStringList(this.f6877r);
        parcel.writeStringList(this.f6878s);
        parcel.writeInt(this.f6879t ? 1 : 0);
    }

    public BackStackState(Parcel parcel) {
        this.f6866d = parcel.createIntArray();
        this.f6867e = parcel.createStringArrayList();
        this.f6868f = parcel.createIntArray();
        this.f6869g = parcel.createIntArray();
        this.f6870h = parcel.readInt();
        this.f6871i = parcel.readString();
        this.f6872m = parcel.readInt();
        this.f6873n = parcel.readInt();
        this.f6874o = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f6875p = parcel.readInt();
        this.f6876q = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f6877r = parcel.createStringArrayList();
        this.f6878s = parcel.createStringArrayList();
        this.f6879t = parcel.readInt() != 0;
    }
}
