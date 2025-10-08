package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class ExpireFileSystem extends AbstractFileSystem {
    public static final Parcelable.Creator<ExpireFileSystem> CREATOR = new o1();

    /* renamed from: e, reason: collision with root package name */
    public final FileSystem f199395e;

    /* renamed from: f, reason: collision with root package name */
    public final long f199396f;

    /* renamed from: g, reason: collision with root package name */
    public final f1 f199397g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f199398h;

    public ExpireFileSystem(FileSystem fileSystem, long j16) {
        this.f199395e = fileSystem;
        this.f199396f = j16;
        this.f199397g = null;
        this.f199398h = false;
    }

    @Override // com.tencent.mm.vfs.a0
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public q2 b(Map map) throws NumberFormatException {
        q2 q2Var = (q2) this.f199395e.b(map);
        long jM = this.f199396f;
        f1 f1Var = this.f199397g;
        if (f1Var != null) {
            jM = e8.m(f1Var.a(map), jM);
        }
        return new p1(this, q2Var, jM, map);
    }

    @Override // com.tencent.mm.vfs.AbstractFileSystem, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ExpireFileSystem)) {
            return false;
        }
        ExpireFileSystem expireFileSystem = (ExpireFileSystem) obj;
        return this.f199396f == expireFileSystem.f199396f && this.f199398h == expireFileSystem.f199398h && this.f199395e.equals(expireFileSystem.f199395e) && e8.e(this.f199397g, expireFileSystem.f199397g);
    }

    public int hashCode() {
        int iHashCode = ExpireFileSystem.class.hashCode();
        Object[] objArr = {this.f199395e, Long.valueOf(this.f199396f), this.f199397g, Boolean.valueOf(this.f199398h)};
        Pattern pattern = e8.f199603a;
        return iHashCode ^ Arrays.deepHashCode(objArr);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("expire(");
        f1 f1Var = this.f199397g;
        sb6.append(f1Var == null ? e8.g(this.f199396f) : f1Var.toString());
        sb6.append(this.f199398h ? ", D" : "");
        sb6.append(") <- ");
        sb6.append(this.f199395e);
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        e8.t(parcel, ExpireFileSystem.class, 3);
        parcel.writeParcelable(this.f199395e, i16);
        parcel.writeLong(this.f199396f);
        f1 f1Var = this.f199397g;
        parcel.writeString(f1Var == null ? null : f1Var.f199607a);
        parcel.writeByte(this.f199398h ? (byte) 1 : (byte) 0);
    }

    public ExpireFileSystem(FileSystem fileSystem, long j16, String str) {
        this.f199395e = fileSystem;
        this.f199396f = j16;
        this.f199397g = str == null ? null : new f1(str);
        this.f199398h = false;
    }

    public ExpireFileSystem(Parcel parcel) {
        e8.a(parcel, ExpireFileSystem.class, 3);
        FileSystem fileSystem = (FileSystem) parcel.readParcelable(getClass().getClassLoader());
        this.f199395e = fileSystem;
        if (fileSystem != null) {
            this.f199396f = parcel.readLong();
            String string = parcel.readString();
            this.f199397g = string == null ? null : new f1(string);
            this.f199398h = parcel.readByte() != 0;
            return;
        }
        throw new IllegalArgumentException("Wrong wrapped filesystem.");
    }
}
