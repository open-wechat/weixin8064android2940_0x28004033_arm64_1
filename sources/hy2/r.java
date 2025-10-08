package hy2;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import v55.d1;

/* loaded from: classes9.dex */
public class r extends com.tencent.mm.sdk.event.n {

    /* renamed from: e */
    public static final String f265668e = vj0.b.e() + "_temp.hp";

    /* renamed from: f */
    public static final d1 f265669f = new s();

    /* renamed from: d */
    public ly2.a f265670d;

    public r() {
        super(0);
        this.f265670d = null;
    }

    public void b(String file) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        m2.s("Tinker.HotPatchApplyService", "hp_apply from file %s", file);
        if (w6.k(file)) {
            kotlin.jvm.internal.o.g(file, "file");
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(new File(file)));
            try {
                long j16 = dataInputStream.readLong();
                ai5.b.a(dataInputStream, null);
                if (j16 == 96093072812398L) {
                    ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).fa();
                    String strI = new File("/data/local/tmp/testtpc.apk").exists() ? "/data/local/tmp/testtpc.apk" : ly2.e.i(a3.f181960a);
                    r7 r7Var = q7.f199827a;
                    r6 r6VarI0 = vj0.b.i0("TPCFile");
                    z7 z7VarA = z7.a(file);
                    String str = z7VarA.f199965f;
                    if (str != null) {
                        String strK = e8.k(str, false, false);
                        if (!z7VarA.f199965f.equals(strK)) {
                            z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                        }
                    }
                    String strSubstring = z7VarA.f199965f;
                    int iLastIndexOf = strSubstring.lastIndexOf("/");
                    if (iLastIndexOf >= 0) {
                        strSubstring = strSubstring.substring(iLastIndexOf + 1);
                    }
                    final r6 r6Var = new r6(r6VarI0, strSubstring);
                    ((rd5.t0) rd5.t0.f344539d).p(new v(this, strI, file, r6Var.o(), new eu.m0() { // from class: hy2.r$$a
                        @Override // eu.m0
                        public final void a(int i16) {
                            if (i16 == 0) {
                                eu.o0 o0Var = (eu.o0) bv4.n0.c(eu.o0.class);
                                String strO = r6Var.o();
                                ((du.i0) o0Var).getClass();
                                if (!ky2.o.f294569a) {
                                    throw new RuntimeException("upgrade patch but tinker is not installed");
                                }
                                af5.d.a(com.tencent.mm.app.z.f51270a.getApplication(), strO);
                            } else {
                                m2.e("Tinker.HotPatchApplyService", "TCPFile Fail:%d", Integer.valueOf(i16));
                            }
                            r7 r7Var2 = q7.f199827a;
                            r6[] r6VarArrE = vj0.b.i0("TPCFileTemp").E();
                            if (r6VarArrE != null) {
                                for (r6 r6Var2 : r6VarArrE) {
                                    r6Var2.l();
                                }
                            }
                        }
                    }));
                    return;
                }
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    ai5.b.a(dataInputStream, th6);
                    throw th7;
                }
            }
        }
        ((du.i0) ((eu.o0) bv4.n0.c(eu.o0.class))).getClass();
        if (!ky2.o.f294569a) {
            throw new RuntimeException("upgrade patch but tinker is not installed");
        }
        af5.d.a(com.tencent.mm.app.z.f51270a.getApplication(), file);
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00c4  */
    @Override // com.tencent.mm.sdk.event.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean callback(com.tencent.mm.sdk.event.IEvent r13) throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hy2.r.callback(com.tencent.mm.sdk.event.IEvent):boolean");
    }
}
