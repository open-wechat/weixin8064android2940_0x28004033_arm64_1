package com.tencent.mm.console;

import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;

/* loaded from: classes6.dex */
public class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f61712d;

    public b1(com.tencent.mm.ui.widget.dialog.r3 r3Var) {
        this.f61712d = r3Var;
    }

    @Override // java.lang.Runnable
    public void run() throws ExecutionException, InterruptedException {
        File file = new File("/sdcard/Documents/com.tencent.wechat");
        if (file.exists()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "pkg_dir path exist, deleting: " + file.getAbsolutePath(), null);
            w6.g(file.getAbsolutePath(), true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "deleteDir done", null);
        }
        File file2 = new File(file, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS);
        File file3 = new File(file2, "data");
        File file4 = new File(file2, "obb");
        File file5 = new File(file3, "MicroMsg");
        file2.mkdirs();
        file3.mkdirs();
        file4.mkdirs();
        file5.mkdirs();
        File file6 = new File(file, "ce");
        File file7 = new File(file6, "files");
        File file8 = new File(file6, "MicroMsg");
        file7.mkdirs();
        file8.mkdirs();
        new File(file, "de").mkdirs();
        String str = com.tencent.mm.sdk.platformtools.a3.f181960a.getFilesDir() + "/KeyInfo.bin";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "Start copy KeyInfo.bin", null);
        w6.c(str, file7.getAbsolutePath() + "/KeyInfo.bin");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "Copy KeyInfo.bin done", null);
        z7 z7VarA = z7.a(rg0.j1.u().h());
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!z7VarA.f199965f.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        String strSubstring = z7VarA.f199965f;
        int iLastIndexOf = strSubstring.lastIndexOf("/");
        if (iLastIndexOf >= 0) {
            strSubstring = strSubstring.substring(iLastIndexOf + 1);
        }
        final File file9 = new File(file8, strSubstring);
        z7 z7VarA2 = z7.a(rg0.j1.u().e());
        String str3 = z7VarA2.f199965f;
        if (str3 != null) {
            String strK2 = e8.k(str3, false, false);
            if (!z7VarA2.f199965f.equals(strK2)) {
                z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
            }
        }
        String strSubstring2 = z7VarA2.f199965f;
        int iLastIndexOf2 = strSubstring2.lastIndexOf("/");
        if (iLastIndexOf2 >= 0) {
            strSubstring2 = strSubstring2.substring(iLastIndexOf2 + 1);
        }
        final File file10 = new File(file5, strSubstring2);
        file9.mkdirs();
        file10.mkdirs();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "Start copy data account", null);
        String[] strArr = {"account.mapping", "EnMicroMsg.db", "EnMicroMsg.db-wal", "image2", "video", "voice2", "attachment", "record"};
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < 8; i16++) {
            final String str4 = strArr[i16];
            arrayList.add(((rd5.t0) rd5.t0.f344539d).p(new Runnable() { // from class: com.tencent.mm.console.b1$$a
                @Override // java.lang.Runnable
                public final void run() {
                    String strH = rg0.j1.u().h();
                    String str5 = str4;
                    String absolutePath = new File(strH, str5).getAbsolutePath();
                    if (new File(absolutePath).exists()) {
                        String absolutePath2 = new File(file9.getAbsolutePath(), str5).getAbsolutePath();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "copy data_account from = " + absolutePath + ", to = " + absolutePath2, null);
                        if (new File(absolutePath).isDirectory()) {
                            try {
                                wm5.b.b(new File(absolutePath), new File(absolutePath2));
                            } catch (IOException e16) {
                                throw new RuntimeException(e16);
                            }
                        } else {
                            try {
                                wm5.b.c(new File(absolutePath), new File(absolutePath2));
                            } catch (IOException e17) {
                                throw new RuntimeException(e17);
                            }
                        }
                    }
                    String absolutePath3 = new File(rg0.j1.u().e(), str5).getAbsolutePath();
                    if (new File(absolutePath3).exists()) {
                        String absolutePath4 = new File(file10.getAbsolutePath(), str5).getAbsolutePath();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "copy sdcard_account from = " + absolutePath3 + ", to = " + absolutePath4, null);
                        if (new File(absolutePath3).isDirectory()) {
                            try {
                                wm5.b.b(new File(absolutePath3), new File(absolutePath4));
                            } catch (IOException e18) {
                                throw new RuntimeException(e18);
                            }
                        } else {
                            try {
                                wm5.b.c(new File(absolutePath3), new File(absolutePath4));
                            } catch (IOException e19) {
                                throw new RuntimeException(e19);
                            }
                        }
                    }
                }
            }));
        }
        arrayList.add(((rd5.t0) rd5.t0.f344539d).p(new c1(this, "Download", file5)));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "beofre copy", null);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                ((de5.c) it.next()).get();
            } catch (InterruptedException e16) {
                throw new RuntimeException(e16);
            } catch (ExecutionException e17) {
                throw new RuntimeException(e17);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "copy done", null);
        ((rd5.t0) rd5.t0.f344539d).B(new d1(this));
    }
}
