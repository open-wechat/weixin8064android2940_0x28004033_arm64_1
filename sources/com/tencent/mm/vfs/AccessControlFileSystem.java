package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.stubs.logger.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class AccessControlFileSystem extends AbstractFileSystem {
    public static final Parcelable.Creator<AccessControlFileSystem> CREATOR;

    /* renamed from: h */
    public static final short[] f199366h;

    /* renamed from: i */
    public static final int f199367i;

    /* renamed from: m */
    public static final ThreadLocal f199368m;

    /* renamed from: n */
    public static final char[] f199369n;

    /* renamed from: o */
    public static final byte[] f199370o;

    /* renamed from: e */
    public final FileSystem f199371e;

    /* renamed from: f */
    public final byte[] f199372f;

    /* renamed from: g */
    public final f1 f199373g;

    static {
        short[] sArr = {1, 2, Short.MAX_VALUE, 8, 16, 32, 584, 130, 258, 520};
        f199366h = sArr;
        int length = sArr.length;
        f199367i = length;
        CREATOR = new b();
        f199368m = new ThreadLocal();
        f199369n = new char[]{'-', 'l', 't', 'x'};
        f199370o = new byte[length];
    }

    public AccessControlFileSystem(FileSystem fileSystem, String str) {
        this.f199371e = fileSystem;
        f1 f1Var = new f1(str);
        String strA = f1Var.a(Collections.emptyMap());
        if (strA == null) {
            this.f199372f = new byte[f199367i];
            this.f199373g = f1Var;
            return;
        }
        byte[] bArrD = d(strA);
        this.f199372f = bArrD;
        if (bArrD == null) {
            throw new IllegalArgumentException("Unrecognized access control list: ".concat(strA));
        }
        this.f199373g = null;
    }

    public static void c(int i16, z7 z7Var) {
        ThreadLocal threadLocal = f199368m;
        d dVar = (d) threadLocal.get();
        if (dVar == null) {
            z2 z2VarO = a3.f199467a.o(z7Var, null);
            threadLocal.set(new d(i16, z2VarO.f199952a, z2VarO.f199953b));
        } else {
            StringWriter stringWriter = new StringWriter(1024);
            dVar.f199577d.printStackTrace(new PrintWriter(stringWriter));
            throw new AssertionError("Acquired token not released:\n" + stringWriter);
        }
    }

    public static byte[] d(String str) {
        int i16 = f199367i;
        byte[] bArr = new byte[i16];
        for (int i17 = 0; i17 < Math.min(str.length(), i16); i17++) {
            char cCharAt = str.charAt(i17);
            if (cCharAt == '-') {
                bArr[i17] = 0;
            } else if (cCharAt == 'L') {
                bArr[i17] = 1;
            } else if (cCharAt == 'T') {
                bArr[i17] = 2;
            } else {
                if (cCharAt != 'X') {
                    if (cCharAt != 'l') {
                        if (cCharAt != 't') {
                            if (cCharAt != 'x') {
                                Log.e("VFS.AccessControlFileSystem", "Unrecognized access policy: " + str.charAt(i17) + ", from " + str);
                                return null;
                            }
                        }
                        bArr[i17] = 2;
                    }
                    bArr[i17] = 1;
                }
                bArr[i17] = 3;
            }
        }
        return bArr;
    }

    public static void e(int i16) {
        ThreadLocal threadLocal = f199368m;
        d dVar = (d) threadLocal.get();
        if (dVar == null) {
            throw new AssertionError("Token not acquired.");
        }
        if (dVar.f199574a != i16) {
            throw new AssertionError("Previous token access not matched.");
        }
        threadLocal.remove();
    }

    @Override // com.tencent.mm.vfs.a0
    public Object b(Map map) {
        byte[] bArrD;
        String strA;
        f1 f1Var = this.f199373g;
        if (f1Var == null || (strA = f1Var.a(map)) == null || (bArrD = d(strA)) == null) {
            bArrD = this.f199372f;
        }
        q2 q2Var = (q2) this.f199371e.b(map);
        return (q2Var == NullFileSystem.f() || Arrays.equals(bArrD, f199370o)) ? q2Var : new c(this, q2Var, bArrD, map);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AccessControlFileSystem)) {
            return false;
        }
        AccessControlFileSystem accessControlFileSystem = (AccessControlFileSystem) obj;
        return this.f199371e.equals(accessControlFileSystem.f199371e) && Arrays.equals(this.f199372f, accessControlFileSystem.f199372f) && e8.e(this.f199373g, accessControlFileSystem.f199373g);
    }

    public int hashCode() {
        int iHashCode = AccessControlFileSystem.class.hashCode();
        Object[] objArr = {this.f199371e, this.f199372f, this.f199373g};
        Pattern pattern = e8.f199603a;
        return iHashCode ^ Arrays.deepHashCode(objArr);
    }

    public String toString() {
        String string;
        Object[] objArr = new Object[2];
        if (this.f199373g == null) {
            int i16 = f199367i;
            StringBuilder sb6 = new StringBuilder(i16);
            for (int i17 = 0; i17 < i16; i17++) {
                sb6.append(f199369n[this.f199372f[i17]]);
            }
            string = sb6.toString();
        } else {
            string = "...";
        }
        objArr[0] = string;
        objArr[1] = this.f199371e;
        return String.format("ac(%s) <- %s", objArr);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        e8.t(parcel, AccessControlFileSystem.class, 1);
        parcel.writeParcelable(this.f199371e, i16);
        parcel.writeByteArray(this.f199372f);
        f1 f1Var = this.f199373g;
        parcel.writeString(f1Var == null ? null : f1Var.f199607a);
    }

    public AccessControlFileSystem(Parcel parcel) {
        e8.a(parcel, AccessControlFileSystem.class, 1);
        FileSystem fileSystem = (FileSystem) parcel.readParcelable(getClass().getClassLoader());
        this.f199371e = fileSystem;
        if (fileSystem != null) {
            byte[] bArr = new byte[f199367i];
            this.f199372f = bArr;
            parcel.readByteArray(bArr);
            String string = parcel.readString();
            this.f199373g = string == null ? null : new f1(string);
            return;
        }
        throw new IllegalArgumentException("Wrong wrapped filesystem.");
    }
}
