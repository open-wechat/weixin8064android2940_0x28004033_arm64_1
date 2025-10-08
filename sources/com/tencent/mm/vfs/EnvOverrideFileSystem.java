package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public class EnvOverrideFileSystem implements FileSystem {
    public static final Parcelable.Creator<EnvOverrideFileSystem> CREATOR = new j1();

    /* renamed from: d, reason: collision with root package name */
    public final FileSystem f199392d;

    /* renamed from: e, reason: collision with root package name */
    public final String f199393e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f199394f;

    public EnvOverrideFileSystem(FileSystem fileSystem, Map map) {
        this.f199392d = fileSystem;
        this.f199393e = null;
        this.f199394f = l1.a(map);
    }

    @Override // com.tencent.mm.vfs.a0
    public Object b(Map map) {
        FileSystem fileSystem = this.f199392d;
        if (fileSystem == null) {
            fileSystem = (FileSystem) ((r5) a3.f199467a.a()).c().get(this.f199393e);
        }
        if (fileSystem == null) {
            return NullFileSystem.f();
        }
        HashMap map2 = new HashMap(map);
        o5.c(map2, this.f199394f);
        return (q2) fileSystem.b(map2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0091 A[PHI: r5
  0x0091: PHI (r5v1 java.lang.Object) = (r5v0 java.lang.Object), (r5v4 java.lang.Object), (r5v5 java.lang.Object) binds: [B:38:0x0081, B:44:0x0090, B:43:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.tencent.mm.vfs.EnvOverrideFileSystem
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.tencent.mm.vfs.EnvOverrideFileSystem r10 = (com.tencent.mm.vfs.EnvOverrideFileSystem) r10
            com.tencent.mm.vfs.FileSystem r0 = r10.f199392d
            com.tencent.mm.vfs.FileSystem r2 = r9.f199392d
            boolean r0 = com.tencent.mm.vfs.e8.e(r2, r0)
            if (r0 == 0) goto Lab
            java.lang.String r0 = r9.f199393e
            java.lang.String r2 = r10.f199393e
            boolean r0 = com.tencent.mm.vfs.e8.e(r0, r2)
            if (r0 == 0) goto Lab
            java.util.Map r0 = r9.f199394f
            java.util.Map r10 = r10.f199394f
            r2 = 1
            if (r0 != r10) goto L26
        L23:
            r10 = r2
            goto La8
        L26:
            if (r0 == 0) goto La7
            if (r10 != 0) goto L2c
            goto La7
        L2c:
            java.util.HashMap r0 = (java.util.HashMap) r0
            int r3 = r0.size()
            java.util.HashMap r10 = (java.util.HashMap) r10
            int r4 = r10.size()
            if (r3 == r4) goto L3c
            goto La7
        L3c:
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L44:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L23
            java.lang.Object r3 = r0.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r3 = r3.getValue()
            java.lang.Object r5 = r10.get(r4)
            if (r3 != 0) goto L67
            boolean r4 = r10.containsKey(r4)
            if (r4 != 0) goto L67
            goto La7
        L67:
            if (r3 != r5) goto L6b
            r3 = r2
            goto La5
        L6b:
            boolean r4 = r3 instanceof java.lang.String[]
            r6 = 0
            if (r4 == 0) goto L7e
            r4 = r3
            java.lang.String[] r4 = (java.lang.String[]) r4
            int r7 = r4.length
            if (r7 == 0) goto L7d
            if (r7 == r2) goto L7a
            r4 = r2
            goto L7f
        L7a:
            r3 = r4[r1]
            goto L7e
        L7d:
            r3 = r6
        L7e:
            r4 = r1
        L7f:
            boolean r7 = r5 instanceof java.lang.String[]
            if (r7 == 0) goto L91
            r7 = r5
            java.lang.String[] r7 = (java.lang.String[]) r7
            int r8 = r7.length
            if (r8 == 0) goto L90
            if (r8 == r2) goto L8d
            r6 = r2
            goto L92
        L8d:
            r5 = r7[r1]
            goto L91
        L90:
            r5 = r6
        L91:
            r6 = r1
        L92:
            if (r4 == r6) goto L96
            r3 = r1
            goto La5
        L96:
            if (r4 == 0) goto La1
            java.lang.String[] r3 = (java.lang.String[]) r3
            java.lang.String[] r5 = (java.lang.String[]) r5
            boolean r3 = java.util.Arrays.equals(r3, r5)
            goto La5
        La1:
            boolean r3 = com.tencent.mm.vfs.e8.e(r3, r5)
        La5:
            if (r3 != 0) goto L44
        La7:
            r10 = r1
        La8:
            if (r10 == 0) goto Lab
            r1 = r2
        Lab:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.EnvOverrideFileSystem.equals(java.lang.Object):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int hashCode() {
        /*
            r8 = this;
            com.tencent.mm.vfs.FileSystem r0 = r8.f199392d
            java.lang.String r1 = r8.f199393e
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}
            java.util.regex.Pattern r1 = com.tencent.mm.vfs.e8.f199603a
            int r0 = java.util.Arrays.deepHashCode(r0)
            java.util.Map r1 = r8.f199394f
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
            r2 = 0
            r3 = r2
        L1a:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L59
            java.lang.Object r4 = r1.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L30
            r5 = r2
            goto L34
        L30:
            int r5 = r5.hashCode()
        L34:
            java.lang.Object r4 = r4.getValue()
            if (r4 != 0) goto L3b
            goto L44
        L3b:
            boolean r6 = r4 instanceof java.lang.String[]
            if (r6 == 0) goto L52
            java.lang.String[] r4 = (java.lang.String[]) r4
            int r6 = r4.length
            if (r6 != 0) goto L46
        L44:
            r4 = r2
            goto L56
        L46:
            int r6 = r4.length
            r7 = 1
            if (r6 != r7) goto L4d
            r4 = r4[r2]
            goto L52
        L4d:
            int r4 = java.util.Arrays.hashCode(r4)
            goto L56
        L52:
            int r4 = r4.hashCode()
        L56:
            r4 = r4 ^ r5
            int r3 = r3 + r4
            goto L1a
        L59:
            r0 = r0 ^ r3
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.EnvOverrideFileSystem.hashCode():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "env"
            r0.<init>(r1)
            java.util.Map r1 = r6.f199394f
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L13
            java.lang.String r1 = "{}"
            goto L7d
        L13:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r3 = 123(0x7b, float:1.72E-43)
            r2.append(r3)
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L25:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L6b
            java.lang.Object r3 = r1.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            java.lang.String r4 = (java.lang.String) r4
            r2.append(r4)
            java.lang.String r4 = ": "
            r2.append(r4)
            java.lang.Object r3 = r3.getValue()
            if (r3 != 0) goto L46
            goto L5b
        L46:
            boolean r4 = r3 instanceof java.lang.String[]
            if (r4 == 0) goto L5e
            java.lang.String[] r3 = (java.lang.String[]) r3
            int r4 = r3.length
            if (r4 == 0) goto L5b
            r5 = 1
            if (r4 == r5) goto L57
            java.lang.String r3 = java.util.Arrays.toString(r3)
            goto L62
        L57:
            r4 = 0
            r3 = r3[r4]
            goto L62
        L5b:
            java.lang.String r3 = "(deleted)"
            goto L62
        L5e:
            java.lang.String r3 = r3.toString()
        L62:
            r2.append(r3)
            java.lang.String r3 = "; "
            r2.append(r3)
            goto L25
        L6b:
            int r1 = r2.length()
            int r1 = r1 + (-2)
            r2.setLength(r1)
            r1 = 125(0x7d, float:1.75E-43)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
        L7d:
            r0.append(r1)
            java.lang.String r1 = " <- "
            r0.append(r1)
            com.tencent.mm.vfs.FileSystem r1 = r6.f199392d
            if (r1 != 0) goto L9d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "\""
            r1.<init>(r2)
            java.lang.String r3 = r6.f199393e
            r1.append(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            goto La1
        L9d:
            java.lang.String r1 = r1.toString()
        La1:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.EnvOverrideFileSystem.toString():java.lang.String");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        e8.t(parcel, EnvOverrideFileSystem.class, 1);
        parcel.writeParcelable(this.f199392d, i16);
        parcel.writeString(this.f199393e);
        Map map = this.f199394f;
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            parcel.writeString(str);
            if (value instanceof String[]) {
                String[] strArr = (String[]) value;
                if (strArr.length > 0) {
                    parcel.writeStringArray(strArr);
                }
            }
            if (value instanceof String) {
                parcel.writeStringArray(new String[]{(String) value});
            } else {
                parcel.writeStringArray(null);
            }
        }
    }

    public EnvOverrideFileSystem(String str, Map map) {
        this.f199392d = null;
        this.f199393e = str;
        this.f199394f = l1.a(map);
    }

    public EnvOverrideFileSystem(Parcel parcel) {
        e8.a(parcel, EnvOverrideFileSystem.class, 1);
        FileSystem fileSystem = (FileSystem) parcel.readParcelable(getClass().getClassLoader());
        this.f199392d = fileSystem;
        String string = parcel.readString();
        this.f199393e = string;
        if ((fileSystem == null) != (string == null)) {
            HashMap map = new HashMap();
            int i16 = parcel.readInt();
            while (true) {
                int i17 = i16 - 1;
                if (i16 > 0) {
                    String string2 = parcel.readString();
                    String[] strArrCreateStringArray = parcel.createStringArray();
                    if (strArrCreateStringArray != null && strArrCreateStringArray.length != 0) {
                        if (strArrCreateStringArray.length == 1) {
                            map.put(string2, strArrCreateStringArray[0]);
                        } else {
                            map.put(string2, strArrCreateStringArray);
                        }
                    } else {
                        map.put(string2, null);
                    }
                    i16 = i17;
                } else {
                    this.f199394f = map;
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException();
        }
    }
}
