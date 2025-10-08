package com.tencent.mm.vfs;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class u3 extends m0 {

    /* renamed from: e */
    public final List f199880e;

    /* renamed from: f */
    public final boolean f199881f;

    /* renamed from: g */
    public final boolean f199882g;

    /* renamed from: h */
    public final boolean f199883h;

    /* renamed from: i */
    public final /* synthetic */ MigrationFileSystem f199884i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(MigrationFileSystem migrationFileSystem, List list, boolean z16, boolean z17, boolean z18, Map map) {
        super(migrationFileSystem, map);
        this.f199884i = migrationFileSystem;
        this.f199880e = list;
        this.f199881f = z16;
        this.f199882g = z17;
        this.f199883h = z18;
    }

    @Override // com.tencent.mm.vfs.m0, com.tencent.mm.vfs.q2
    public boolean B(String str) {
        Iterator it = this.f199880e.iterator();
        while (it.hasNext()) {
            if (((q2) it.next()).B(str)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.mm.vfs.m0
    public List H() {
        return this.f199880e;
    }

    @Override // com.tencent.mm.vfs.m0
    public q2 I(String str, int i16) {
        List<q2> list = this.f199880e;
        if (i16 == 1 || i16 == 3) {
            for (q2 q2Var : list) {
                if (q2Var.B(str)) {
                    return q2Var;
                }
            }
        }
        return (q2) list.get(0);
    }

    @Override // com.tencent.mm.vfs.m0, com.tencent.mm.vfs.q2
    public InputStream a(String str) throws FileNotFoundException {
        Iterator it = this.f199880e.iterator();
        FileNotFoundException fileNotFoundException = null;
        while (it.hasNext()) {
            try {
                return ((q2) it.next()).a(str);
            } catch (FileNotFoundException e16) {
                if (fileNotFoundException == null) {
                    fileNotFoundException = e16;
                }
            }
        }
        if (fileNotFoundException != null) {
            throw fileNotFoundException;
        }
        throw new FileNotFoundException(str + " not found on any file systems.");
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof u3)) {
            return false;
        }
        u3 u3Var = (u3) obj;
        return this.f199880e.equals(u3Var.f199880e) && this.f199881f == u3Var.f199881f && this.f199882g == u3Var.f199882g;
    }

    public int hashCode() {
        int iHashCode = u3.class.hashCode();
        Object[] objArr = {this.f199880e, Boolean.valueOf(this.f199881f), Boolean.valueOf(this.f199882g)};
        Pattern pattern = e8.f199603a;
        return iHashCode ^ Arrays.deepHashCode(objArr);
    }

    @Override // com.tencent.mm.vfs.m0, com.tencent.mm.vfs.q2
    public x1 m(String str) {
        Iterator it = this.f199880e.iterator();
        while (it.hasNext()) {
            x1 x1VarM = ((q2) it.next()).m(str);
            if (x1VarM != null) {
                return x1VarM;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:224:0x011d A[Catch: Exception -> 0x0175, TRY_ENTER, TryCatch #7 {Exception -> 0x0175, blocks: (B:178:0x00a1, B:180:0x00a5, B:181:0x00ab, B:183:0x00b1, B:185:0x00b8, B:188:0x00c1, B:190:0x00c9, B:192:0x00cf, B:194:0x00d6, B:195:0x00d9, B:199:0x00e5, B:202:0x00ed, B:210:0x00fc, B:212:0x0101, B:214:0x010b, B:224:0x011d, B:226:0x014f, B:230:0x0165, B:234:0x016d, B:229:0x0160, B:206:0x00f5, B:217:0x0112, B:240:0x0187, B:241:0x018f, B:243:0x0195), top: B:290:0x00a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0177 A[SYNTHETIC] */
    @Override // com.tencent.mm.vfs.m0, com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void r(android.os.CancellationSignal r47) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 694
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.u3.r(android.os.CancellationSignal):void");
    }

    @Override // com.tencent.mm.vfs.a
    public String toString() {
        StringBuilder sb6 = new StringBuilder(512);
        sb6.append("migrate(");
        sb6.append(this.f199881f ? 'P' : '-');
        sb6.append(") ");
        List list = this.f199880e;
        sb6.append(list.get(0));
        for (q2 q2Var : list.subList(1, list.size())) {
            sb6.append("\n  <- ");
            sb6.append(q2Var);
        }
        return sb6.toString();
    }

    @Override // com.tencent.mm.vfs.m0, com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public ReadableByteChannel u(String str) throws FileNotFoundException {
        Iterator it = this.f199880e.iterator();
        FileNotFoundException fileNotFoundException = null;
        while (it.hasNext()) {
            try {
                return ((q2) it.next()).u(str);
            } catch (FileNotFoundException e16) {
                if (fileNotFoundException == null) {
                    fileNotFoundException = e16;
                }
            }
        }
        if (fileNotFoundException != null) {
            throw fileNotFoundException;
        }
        throw new FileNotFoundException(str + " not found on any file systems.");
    }

    @Override // com.tencent.mm.vfs.q2
    public FileSystem x() {
        return this.f199884i;
    }
}
