package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class AccessLogFileSystem extends AbstractFileSystem {
    public static final Parcelable.Creator<AccessLogFileSystem> CREATOR = new f();

    /* renamed from: e, reason: collision with root package name */
    public final FileSystem f199374e;

    /* renamed from: f, reason: collision with root package name */
    public final int f199375f;

    /* renamed from: g, reason: collision with root package name */
    public final f1 f199376g;

    public AccessLogFileSystem(FileSystem fileSystem, int i16, String str) {
        this.f199374e = fileSystem;
        this.f199375f = i16;
        this.f199376g = str == null ? null : new f1(str);
    }

    @Override // com.tencent.mm.vfs.a0
    public Object b(Map map) throws NumberFormatException {
        int i16 = this.f199375f;
        f1 f1Var = this.f199376g;
        if (f1Var != null) {
            String strA = f1Var.a(map);
            Pattern pattern = e8.f199603a;
            if (strA != null) {
                try {
                    i16 = Integer.parseInt(strA);
                } catch (NumberFormatException unused) {
                }
            }
        }
        q2 q2Var = (q2) this.f199374e.b(map);
        return i16 == 0 ? q2Var : new g(this, q2Var, i16, map);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AccessLogFileSystem)) {
            return false;
        }
        AccessLogFileSystem accessLogFileSystem = (AccessLogFileSystem) obj;
        return this.f199374e.equals(accessLogFileSystem.f199374e) && this.f199375f == accessLogFileSystem.f199375f && e8.e(this.f199376g, accessLogFileSystem.f199376g);
    }

    public int hashCode() {
        int iHashCode = AccessLogFileSystem.class.hashCode();
        Object[] objArr = {this.f199374e, Integer.valueOf(this.f199375f), this.f199376g};
        Pattern pattern = e8.f199603a;
        return iHashCode ^ Arrays.deepHashCode(objArr);
    }

    public String toString() {
        return String.format("log(%04x) <- %s", Integer.valueOf(this.f199375f), this.f199374e);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        e8.t(parcel, AccessLogFileSystem.class, 2);
        parcel.writeParcelable(this.f199374e, i16);
        parcel.writeInt(this.f199375f);
        f1 f1Var = this.f199376g;
        parcel.writeString(f1Var == null ? null : f1Var.f199607a);
    }

    public AccessLogFileSystem(Parcel parcel) {
        e8.a(parcel, AccessLogFileSystem.class, 2);
        FileSystem fileSystem = (FileSystem) parcel.readParcelable(getClass().getClassLoader());
        this.f199374e = fileSystem;
        if (fileSystem != null) {
            this.f199375f = parcel.readInt();
            String string = parcel.readString();
            this.f199376g = string == null ? null : new f1(string);
            return;
        }
        throw new IllegalArgumentException("Wrong wrapped filesystem.");
    }
}
