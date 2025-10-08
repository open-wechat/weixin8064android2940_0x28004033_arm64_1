package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class QuotaFileSystem extends AbstractFileSystem {
    public static final Parcelable.Creator<QuotaFileSystem> CREATOR = new r4();

    /* renamed from: e, reason: collision with root package name */
    public final FileSystem f199426e;

    /* renamed from: f, reason: collision with root package name */
    public final long f199427f;

    /* renamed from: g, reason: collision with root package name */
    public final long f199428g;

    /* renamed from: h, reason: collision with root package name */
    public final long f199429h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f199430i;

    /* renamed from: m, reason: collision with root package name */
    public final f1 f199431m;

    public QuotaFileSystem(FileSystem fileSystem, long j16, long j17, long j18, boolean z16, String str) {
        this.f199426e = fileSystem;
        this.f199427f = j16;
        this.f199428g = j17;
        this.f199429h = j18;
        this.f199430i = z16;
        this.f199431m = str == null ? null : new f1(str);
        if (j17 < j16) {
            throw new IllegalArgumentException("Cleaning threshold must not less than target size.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v6, types: [int] */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // com.tencent.mm.vfs.a0
    public Object b(Map map) throws NumberFormatException {
        String[] strArrSplit;
        long jL = this.f199427f;
        long jL2 = this.f199428g;
        long jM = this.f199429h;
        ?? r66 = this.f199430i;
        f1 f1Var = this.f199431m;
        boolean z16 = r66;
        if (f1Var != null) {
            String strA = f1Var.a(map);
            if (strA == null) {
                Pattern pattern = e8.f199603a;
                strArrSplit = new String[0];
            } else {
                strArrSplit = e8.f199604b.split(strA);
            }
            int length = strArrSplit.length;
            z16 = r66;
            if (length != 0) {
                boolean z17 = r66;
                if (length != 1) {
                    boolean z18 = r66;
                    if (length != 2) {
                        boolean z19 = r66;
                        if (length != 3) {
                            String str = strArrSplit[3];
                            if (str != null) {
                                try {
                                    r66 = Integer.parseInt(str);
                                } catch (NumberFormatException unused) {
                                }
                            }
                            z19 = r66 != 0;
                        }
                        jM = e8.m(strArrSplit[2], jM);
                        z18 = z19;
                    }
                    jL2 = e8.l(strArrSplit[1], jL2);
                    z17 = z18;
                }
                jL = e8.l(strArrSplit[0], jL);
                z16 = z17;
            }
        }
        return new u4(this, (q2) this.f199426e.b(map), jL, jL2, jM, z16, map);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof QuotaFileSystem)) {
            return false;
        }
        QuotaFileSystem quotaFileSystem = (QuotaFileSystem) obj;
        return this.f199426e.equals(quotaFileSystem.f199426e) && this.f199427f == quotaFileSystem.f199427f && this.f199428g == quotaFileSystem.f199428g && this.f199430i == quotaFileSystem.f199430i;
    }

    public int hashCode() {
        int iHashCode = QuotaFileSystem.class.hashCode();
        Object[] objArr = {this.f199426e, Long.valueOf(this.f199427f), Long.valueOf(this.f199428g), Long.valueOf(this.f199429h), Boolean.valueOf(this.f199430i)};
        Pattern pattern = e8.f199603a;
        return iHashCode ^ Arrays.deepHashCode(objArr);
    }

    public String toString() {
        String string;
        StringBuilder sb6 = new StringBuilder("quota(");
        f1 f1Var = this.f199431m;
        if (f1Var == null) {
            string = e8.f(this.f199427f) + " / " + e8.f(this.f199428g);
        } else {
            string = f1Var.toString();
        }
        sb6.append(string);
        sb6.append(") <- ");
        sb6.append(this.f199426e);
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        e8.t(parcel, QuotaFileSystem.class, 3);
        parcel.writeParcelable(this.f199426e, i16);
        parcel.writeLong(this.f199427f);
        parcel.writeLong(this.f199428g);
        parcel.writeLong(this.f199429h);
        parcel.writeByte(this.f199430i ? (byte) 1 : (byte) 0);
    }

    public QuotaFileSystem(Parcel parcel) {
        e8.a(parcel, QuotaFileSystem.class, 3);
        FileSystem fileSystem = (FileSystem) parcel.readParcelable(getClass().getClassLoader());
        this.f199426e = fileSystem;
        if (fileSystem != null) {
            long j16 = parcel.readLong();
            this.f199427f = j16;
            long j17 = parcel.readLong();
            this.f199428g = j17;
            this.f199429h = parcel.readLong();
            this.f199430i = parcel.readByte() != 0;
            String string = parcel.readString();
            this.f199431m = string == null ? null : new f1(string);
            if (j17 < j16) {
                throw new IllegalArgumentException("Cleaning threshold must not less than target size.");
            }
            return;
        }
        throw new IllegalArgumentException("Wrong wrapped filesystem.");
    }
}
