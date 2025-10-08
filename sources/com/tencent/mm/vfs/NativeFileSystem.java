package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Map;

/* loaded from: classes10.dex */
public class NativeFileSystem extends AbstractFileSystem {
    public static final Parcelable.Creator<NativeFileSystem> CREATOR = new y3();

    /* renamed from: e, reason: collision with root package name */
    public final f1 f199423e;

    /* renamed from: f, reason: collision with root package name */
    public final h4 f199424f;

    public NativeFileSystem(String str) {
        String strK = e8.k(str, true, false);
        f1 f1Var = new f1(strK);
        this.f199423e = f1Var;
        if (strK.isEmpty()) {
            this.f199424f = new h4(this, strK);
        } else {
            this.f199424f = f1Var.f199608b != null ? null : new h4(this, strK);
        }
    }

    public static FileNotFoundException c(Exception exc) {
        if (exc instanceof FileNotFoundException) {
            return (FileNotFoundException) exc;
        }
        if (exc instanceof RuntimeException) {
            throw ((RuntimeException) exc);
        }
        FileNotFoundException fileNotFoundException = new FileNotFoundException(exc.getMessage());
        fileNotFoundException.initCause(exc);
        return fileNotFoundException;
    }

    public static int d(String str) {
        if ("r".equals(str)) {
            return 268435456;
        }
        if ("w".equals(str) || "wt".equals(str)) {
            return 738197504;
        }
        if ("wa".equals(str)) {
            return 704643072;
        }
        if ("rw".equals(str)) {
            return 939524096;
        }
        if ("rwt".equals(str)) {
            return 1006632960;
        }
        throw new IllegalArgumentException("Invalid mode: " + str);
    }

    public static boolean f(File file) {
        File[] fileArrListFiles = file.listFiles();
        boolean zF = true;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                zF &= file2.isDirectory() ? f(file2) : file2.delete();
            }
        }
        return file.delete() & zF;
    }

    @Override // com.tencent.mm.vfs.a0
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public q2 b(Map map) {
        h4 h4Var = this.f199424f;
        if (h4Var != null) {
            return h4Var;
        }
        String strA = this.f199423e.a(map);
        return strA == null ? NullFileSystem.f() : new h4(this, strA);
    }

    public boolean equals(Object obj) {
        if (obj instanceof NativeFileSystem) {
            if (this.f199423e.equals(((NativeFileSystem) obj).f199423e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return NativeFileSystem.class.hashCode() ^ this.f199423e.hashCode();
    }

    public String toString() {
        return this.f199423e.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        e8.t(parcel, NativeFileSystem.class, 2);
        parcel.writeString(this.f199423e.f199607a);
    }

    public NativeFileSystem(Parcel parcel) {
        e8.a(parcel, NativeFileSystem.class, 2);
        String string = parcel.readString();
        String strK = string == null ? "" : e8.k(string, true, false);
        f1 f1Var = new f1(strK);
        this.f199423e = f1Var;
        if (strK.isEmpty()) {
            this.f199424f = new h4(this, strK);
        } else {
            this.f199424f = f1Var.f199608b != null ? null : new h4(this, strK);
        }
    }
}
