package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class MigrationFileSystem extends AbstractFileSystem {
    public static final Parcelable.Creator<MigrationFileSystem> CREATOR = new s3();

    /* renamed from: e, reason: collision with root package name */
    public final FileSystem f199402e;

    /* renamed from: f, reason: collision with root package name */
    public final i1 f199403f;

    /* renamed from: g, reason: collision with root package name */
    public final f1 f199404g;

    /* renamed from: h, reason: collision with root package name */
    public final f1 f199405h;

    /* renamed from: i, reason: collision with root package name */
    public final f1 f199406i;

    /* renamed from: m, reason: collision with root package name */
    public final f1 f199407m;

    /* renamed from: n, reason: collision with root package name */
    public final f1 f199408n;

    public MigrationFileSystem(boolean z16, boolean z17, FileSystem fileSystem, a0... a0VarArr) {
        this(z16 ? "" : null, z17 ? "" : null, fileSystem, a0VarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0066  */
    @Override // com.tencent.mm.vfs.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(java.util.Map r18) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.MigrationFileSystem.b(java.util.Map):java.lang.Object");
    }

    @Override // com.tencent.mm.vfs.AbstractFileSystem, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof MigrationFileSystem)) {
            return false;
        }
        MigrationFileSystem migrationFileSystem = (MigrationFileSystem) obj;
        return this.f199402e.equals(migrationFileSystem.f199402e) && this.f199403f.equals(migrationFileSystem.f199403f) && this.f199404g.equals(migrationFileSystem.f199404g) && this.f199405h.equals(migrationFileSystem.f199405h) && this.f199406i.equals(migrationFileSystem.f199406i) && this.f199407m.equals(migrationFileSystem.f199407m);
    }

    public int hashCode() {
        int iHashCode = MigrationFileSystem.class.hashCode();
        Object[] objArr = {this.f199402e, this.f199403f, this.f199404g, this.f199405h, this.f199406i, this.f199407m};
        Pattern pattern = e8.f199603a;
        return iHashCode ^ Arrays.deepHashCode(objArr);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder(512);
        sb6.append("migrate(...) ");
        sb6.append(this.f199402e);
        i1 i1Var = this.f199403f;
        i1Var.getClass();
        for (a0 a0Var : i1Var.f199676a) {
            sb6.append('\n');
            sb6.append("  <- ");
            sb6.append(a0Var);
        }
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        e8.t(parcel, MigrationFileSystem.class, 8);
        parcel.writeParcelable(this.f199402e, i16);
        this.f199403f.b(parcel);
        parcel.writeString(this.f199404g.f199607a);
        parcel.writeString(this.f199405h.f199607a);
        parcel.writeString(this.f199406i.f199607a);
        parcel.writeString(this.f199407m.f199607a);
        parcel.writeString(this.f199408n.f199607a);
    }

    public MigrationFileSystem(String str, String str2, FileSystem fileSystem, a0... a0VarArr) {
        this(str, str2, null, null, null, fileSystem, a0VarArr);
    }

    public MigrationFileSystem(String str, String str2, String str3, String str4, String str5, FileSystem fileSystem, a0... a0VarArr) {
        if (fileSystem != null) {
            this.f199404g = new f1(str);
            this.f199405h = new f1(str2);
            this.f199406i = new f1(str3);
            this.f199407m = new f1(str4);
            this.f199408n = new f1(str5);
            this.f199402e = fileSystem;
            this.f199403f = new i1(a0VarArr);
            return;
        }
        throw new IllegalArgumentException("destination == null");
    }

    public MigrationFileSystem(Parcel parcel) {
        e8.a(parcel, MigrationFileSystem.class, 8);
        this.f199402e = (FileSystem) parcel.readParcelable(getClass().getClassLoader());
        this.f199403f = new i1(parcel);
        this.f199404g = new f1(parcel.readString());
        this.f199405h = new f1(parcel.readString());
        this.f199406i = new f1(parcel.readString());
        this.f199407m = new f1(parcel.readString());
        this.f199408n = new f1(parcel.readString());
    }
}
