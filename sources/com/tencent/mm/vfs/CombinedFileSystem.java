package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.ParcelFormatException;
import android.os.Parcelable;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class CombinedFileSystem extends AbstractFileSystem {
    public static final Parcelable.Creator<CombinedFileSystem> CREATOR = new x();

    /* renamed from: e, reason: collision with root package name */
    public final FileSystem[] f199384e;

    /* renamed from: f, reason: collision with root package name */
    public final y[] f199385f;

    public CombinedFileSystem(Parcel parcel, x xVar) {
        e8.a(parcel, CombinedFileSystem.class, 1);
        int i16 = parcel.readInt();
        this.f199384e = new FileSystem[i16];
        for (int i17 = 0; i17 < i16; i17++) {
            FileSystem fileSystem = (FileSystem) parcel.readParcelable(getClass().getClassLoader());
            if (fileSystem == null) {
                throw new ParcelFormatException();
            }
            this.f199384e[i17] = fileSystem;
        }
        int i18 = parcel.readInt();
        this.f199385f = new y[i18];
        for (int i19 = 0; i19 < i18; i19++) {
            String string = parcel.readString();
            this.f199385f[i19] = new y(string == null ? null : Pattern.compile(string), parcel.readInt());
        }
    }

    @Override // com.tencent.mm.vfs.a0
    public Object b(Map map) {
        FileSystem[] fileSystemArr = this.f199384e;
        int length = fileSystemArr.length;
        q2[] q2VarArr = new q2[length];
        int iP = 0;
        for (int i16 = 0; i16 < length; i16++) {
            q2 q2Var = (q2) fileSystemArr[i16].b(map);
            iP |= q2Var.p();
            q2VarArr[i16] = q2Var;
        }
        return new z(this, q2VarArr, iP);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("CombinedFS [");
        for (FileSystem fileSystem : this.f199384e) {
            sb6.append(fileSystem.toString());
            sb6.append(", ");
        }
        sb6.setLength(sb6.length() - 2);
        sb6.append(']');
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        e8.t(parcel, CombinedFileSystem.class, 1);
        FileSystem[] fileSystemArr = this.f199384e;
        parcel.writeInt(fileSystemArr.length);
        for (FileSystem fileSystem : fileSystemArr) {
            parcel.writeParcelable(fileSystem, i16);
        }
        y[] yVarArr = this.f199385f;
        parcel.writeInt(yVarArr.length);
        for (y yVar : yVarArr) {
            Pattern pattern = yVar.f199930a;
            parcel.writeString(pattern == null ? null : pattern.pattern());
            parcel.writeInt(yVar.f199931b);
        }
    }
}
