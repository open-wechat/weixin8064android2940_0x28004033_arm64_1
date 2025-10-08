package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeSet;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class StatisticsFileSystem extends AbstractFileSystem {
    public static final Parcelable.Creator<StatisticsFileSystem> CREATOR = new y5();

    /* renamed from: e */
    public final FileSystem f199439e;

    /* renamed from: f */
    public final f1[] f199440f;

    /* renamed from: g */
    public final f1[] f199441g;

    /* renamed from: h */
    public final boolean f199442h;

    public StatisticsFileSystem(FileSystem fileSystem, boolean z16) {
        this.f199439e = fileSystem;
        this.f199440f = null;
        this.f199441g = null;
        this.f199442h = z16;
    }

    public static int c(String str) {
        int i16 = 1;
        if (str.startsWith("/")) {
            str = str.substring(1);
        }
        if (str.endsWith("/")) {
            str = str.substring(0, str.length() - 1);
        }
        if (str.isEmpty()) {
            return 0;
        }
        int length = str.length();
        for (int i17 = 0; i17 < length; i17++) {
            if (str.charAt(i17) == '/') {
                i16++;
            }
        }
        return i16;
    }

    @Override // com.tencent.mm.vfs.a0
    public Object b(Map map) {
        Collection collectionSingletonList;
        TreeSet treeSet;
        q2 q2Var = (q2) this.f199439e.b(map);
        if (q2Var == NullFileSystem.f()) {
            return q2Var;
        }
        f1[] f1VarArr = this.f199440f;
        if (f1VarArr == null) {
            collectionSingletonList = Collections.singletonList("");
        } else {
            TreeSet treeSet2 = new TreeSet();
            for (f1 f1Var : f1VarArr) {
                String[] strArrB = f1Var.b(map);
                if (strArrB != null) {
                    for (String strSubstring : strArrB) {
                        boolean z16 = !strSubstring.endsWith("\u0000");
                        if (!z16) {
                            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                        }
                        String strK = e8.k(strSubstring, true, true);
                        if (!z16) {
                            strK = strK + (char) 0;
                        }
                        treeSet2.add(strK);
                    }
                }
            }
            collectionSingletonList = treeSet2;
        }
        f1[] f1VarArr2 = this.f199441g;
        if (f1VarArr2 == null) {
            treeSet = null;
        } else {
            treeSet = new TreeSet();
            for (f1 f1Var2 : f1VarArr2) {
                String[] strArrB2 = f1Var2.b(map);
                if (strArrB2 != null) {
                    for (String str : strArrB2) {
                        treeSet.add(e8.k(str, true, true));
                    }
                }
            }
            Iterator it = treeSet.iterator();
            String str2 = null;
            while (it.hasNext()) {
                String str3 = (String) it.next();
                if (str2 != null && str3.startsWith(str2) && str3.charAt(str2.length()) == '/') {
                    it.remove();
                } else {
                    str2 = str3;
                }
            }
        }
        return new a6(this, q2Var, (String[]) collectionSingletonList.toArray(new String[0]), treeSet != null ? (String[]) treeSet.toArray(new String[0]) : null, map);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof StatisticsFileSystem)) {
            return false;
        }
        StatisticsFileSystem statisticsFileSystem = (StatisticsFileSystem) obj;
        return this.f199439e.equals(statisticsFileSystem.f199439e) && this.f199442h == statisticsFileSystem.f199442h && Arrays.equals(this.f199440f, statisticsFileSystem.f199440f) && Arrays.equals(this.f199441g, statisticsFileSystem.f199441g);
    }

    public int hashCode() {
        int iHashCode = StatisticsFileSystem.class.hashCode();
        Object[] objArr = {this.f199439e, this.f199440f, this.f199441g, Boolean.valueOf(this.f199442h)};
        Pattern pattern = e8.f199603a;
        return iHashCode ^ Arrays.deepHashCode(objArr);
    }

    public String toString() {
        return "stat <- " + this.f199439e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        e8.t(parcel, StatisticsFileSystem.class, 2);
        parcel.writeParcelable(this.f199439e, i16);
        f1[] f1VarArr = this.f199440f;
        if (f1VarArr == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(f1VarArr.length);
            for (f1 f1Var : f1VarArr) {
                parcel.writeString(f1Var.f199607a);
            }
        }
        f1[] f1VarArr2 = this.f199441g;
        if (f1VarArr2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(f1VarArr2.length);
            for (f1 f1Var2 : f1VarArr2) {
                parcel.writeString(f1Var2.f199607a);
            }
        }
        parcel.writeByte(this.f199442h ? (byte) 1 : (byte) 0);
    }

    public StatisticsFileSystem(FileSystem fileSystem, boolean z16, Collection collection, Collection collection2) {
        this.f199439e = fileSystem;
        this.f199442h = z16;
        int i16 = 0;
        if (collection != null && !collection.isEmpty()) {
            this.f199440f = new f1[collection.size()];
            Iterator it = collection.iterator();
            int i17 = 0;
            while (it.hasNext()) {
                this.f199440f[i17] = new f1((String) it.next());
                i17++;
            }
        } else {
            this.f199440f = null;
        }
        if (collection2 == null) {
            this.f199441g = null;
            return;
        }
        this.f199441g = new f1[collection2.size()];
        Iterator it5 = collection2.iterator();
        while (it5.hasNext()) {
            this.f199441g[i16] = new f1((String) it5.next());
            i16++;
        }
    }

    public StatisticsFileSystem(Parcel parcel) {
        e8.a(parcel, StatisticsFileSystem.class, 2);
        FileSystem fileSystem = (FileSystem) parcel.readParcelable(getClass().getClassLoader());
        this.f199439e = fileSystem;
        if (fileSystem != null) {
            int i16 = parcel.readInt();
            if (i16 == 0) {
                this.f199440f = null;
            } else {
                this.f199440f = new f1[i16];
                for (int i17 = 0; i17 < i16; i17++) {
                    this.f199440f[i17] = new f1(parcel.readString());
                }
            }
            int i18 = parcel.readInt();
            if (i18 == 0) {
                this.f199441g = null;
            } else {
                this.f199441g = new f1[i18];
                for (int i19 = 0; i19 < i18; i19++) {
                    this.f199441g[i19] = new f1(parcel.readString());
                }
            }
            this.f199442h = parcel.readByte() != 0;
            return;
        }
        throw new IllegalArgumentException("Wrong wrapped filesystem.");
    }
}
