package pv4;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.shareutil.ShareSecurityCheck;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import dr4.l$$a;
import dr4.p;
import dr4.q;
import hr4.u;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.o;
import mv4.h;

/* loaded from: classes9.dex */
public class a {
    public void a(d dVar) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String str;
        qv4.b bVar = dVar.f331161r;
        if (bVar != null) {
            p pVar = (p) bVar;
            File file = dVar.f331153g;
            u.b("MicroMsg.recovery.operator", "#onComplete, file = " + file, new Object[0]);
            u.b("MicroMsg.recovery.operator", "download tinker path success", new Object[0]);
            boolean zExists = file.exists();
            f4.a aVar = pVar.f215695d;
            AtomicInteger atomicInteger = pVar.f215692a;
            if (!zExists) {
                atomicInteger.set(2);
                aVar.accept(Integer.valueOf(atomicInteger.get()));
                return;
            }
            atomicInteger.set(0);
            if (pVar.f215693b) {
                String file2 = file.getAbsolutePath();
                boolean zIsFile = new File(file2).isFile();
                Context context = pVar.f215694c;
                if (zIsFile) {
                    o.g(file2, "file");
                    DataInputStream dataInputStream = new DataInputStream(new FileInputStream(new File(file2)));
                    try {
                        long j16 = dataInputStream.readLong();
                        ai5.b.a(dataInputStream, null);
                        if (j16 == 96093072812398L) {
                            u.b("MicroMsg.recovery.operator", "[+] It's a compressed file, %s", file2);
                            String dir = new File(context.getCacheDir(), "recovery/TPCFileTemp").getAbsolutePath();
                            o.g(dir, "dir");
                            h.f307349b = dir;
                            mv4.d.f307344a = new q();
                            try {
                                str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.sourceDir;
                            } catch (Exception e16) {
                                m2.n("RecoveryPatchUncompress", e16, "", new Object[0]);
                                str = null;
                            }
                            if (str != null) {
                                String outPatchFilePath = file2.concat(".zip");
                                l$$a l__a = new l$$a();
                                o.g(outPatchFilePath, "outPatchFilePath");
                                int iA = mv4.f.f307345a.a(str, file2, outPatchFilePath, l__a);
                                if (iA == 0) {
                                    file2 = outPatchFilePath;
                                } else {
                                    u.d("MicroMsg.recovery.operator", "Process tinker compressed file fail: %d", Integer.valueOf(iA));
                                    file2 = null;
                                }
                                File[] fileArrListFiles = new File(new File(context.getCacheDir(), "recovery/TPCFileTemp").getAbsolutePath()).listFiles();
                                if (fileArrListFiles != null) {
                                    for (File file3 : fileArrListFiles) {
                                        file3.delete();
                                    }
                                }
                            } else {
                                u.d("MicroMsg.recovery.operator", "Get base apk failed", new Object[0]);
                                file2 = null;
                            }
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
                u.b("MicroMsg.recovery.operator", "Processed patch file: %s", file2);
                if (file2 == null) {
                    atomicInteger.set(30);
                } else {
                    int iCheckSignatureAndTinkerID = ShareTinkerInternals.checkSignatureAndTinkerID(context, new File(file2), new ShareSecurityCheck(context));
                    if (iCheckSignatureAndTinkerID == 0) {
                        u.b("MicroMsg.recovery.operator", "[+] Success to check signature of tinker patch: %s.", file2);
                        af5.d.a(context, file2);
                        u.b("MicroMsg.recovery.operator", "[+] Apply patch triggered.", new Object[0]);
                    } else {
                        u.d("MicroMsg.recovery.operator", "[!] Failed to check signature of tinker patch, ret = %s", Integer.valueOf(iCheckSignatureAndTinkerID));
                        atomicInteger.set(31);
                    }
                }
            }
            aVar.accept(Integer.valueOf(atomicInteger.get()));
        }
    }

    public void b(d dVar, int i16, String str) {
        qv4.b bVar = dVar.f331161r;
        if (bVar != null) {
            p pVar = (p) bVar;
            u.d("MicroMsg.recovery.operator", "#onFailed, code = " + i16 + ", msg = " + str, new Object[0]);
            int i17 = i16 == 1001 ? 3 : (i16 < 1101 || i16 > 1106) ? 2 : (i16 - 1101) + 4;
            AtomicInteger atomicInteger = pVar.f215692a;
            atomicInteger.set(i17);
            pVar.f215695d.accept(Integer.valueOf(atomicInteger.get()));
        }
    }
}
