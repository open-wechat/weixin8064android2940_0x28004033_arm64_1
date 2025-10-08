package com.tencent.mm.vfs;

import android.os.Parcel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class i1 {

    /* renamed from: a */
    public final a0[] f199676a;

    public i1(a0... a0VarArr) {
        a0[] a0VarArr2 = new a0[a0VarArr.length];
        this.f199676a = a0VarArr2;
        System.arraycopy(a0VarArr, 0, a0VarArr2, 0, a0VarArr.length);
        for (a0 a0Var : a0VarArr2) {
            if (!(a0Var instanceof FileSystem) && !(a0Var instanceof h1)) {
                throw new IllegalArgumentException("Invalid type of FileSystem: " + a0Var.getClass());
            }
        }
    }

    public List a(Map map) {
        a0[] a0VarArr = this.f199676a;
        ArrayList arrayList = new ArrayList(a0VarArr.length);
        for (a0 a0Var : a0VarArr) {
            if (a0Var instanceof FileSystem) {
                q2 q2Var = (q2) ((FileSystem) a0Var).b(map);
                if (q2Var != NullFileSystem.f()) {
                    arrayList.add(q2Var);
                }
            } else if (a0Var instanceof h1) {
                Iterator it = ((h1) a0Var).b(map).iterator();
                while (it.hasNext()) {
                    arrayList.add((q2) it.next());
                }
            }
        }
        return arrayList;
    }

    public void b(Parcel parcel) {
        a0[] a0VarArr = this.f199676a;
        parcel.writeInt(a0VarArr.length);
        for (a0 a0Var : a0VarArr) {
            if (a0Var instanceof FileSystem) {
                parcel.writeByte((byte) 0);
                parcel.writeParcelable((FileSystem) a0Var, 0);
            } else if (a0Var instanceof h1) {
                parcel.writeByte((byte) 1);
                ((h1) a0Var).d(parcel);
            }
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof i1) {
            if (Arrays.equals(this.f199676a, ((i1) obj).f199676a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return i1.class.hashCode() ^ Arrays.hashCode(this.f199676a);
    }

    public String toString() {
        return Arrays.toString(this.f199676a);
    }

    public i1(Collection collection) {
        a0[] a0VarArr = (a0[]) collection.toArray(new a0[0]);
        this.f199676a = a0VarArr;
        for (a0 a0Var : a0VarArr) {
            if (!(a0Var instanceof FileSystem) && !(a0Var instanceof h1)) {
                throw new IllegalArgumentException("Invalid type of FileSystem: " + a0Var.getClass());
            }
        }
    }

    public i1(Parcel parcel) {
        int i16 = parcel.readInt();
        this.f199676a = new a0[i16];
        for (int i17 = 0; i17 < i16; i17++) {
            byte b16 = parcel.readByte();
            if (b16 == 0) {
                this.f199676a[i17] = (a0) parcel.readParcelable(i1.class.getClassLoader());
            } else if (b16 == 1) {
                this.f199676a[i17] = new h1(parcel);
            }
        }
    }
}
