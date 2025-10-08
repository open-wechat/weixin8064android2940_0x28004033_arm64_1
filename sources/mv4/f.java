package mv4;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import kotlin.jvm.internal.o;
import ph5.n0;
import ph5.p0;

/* loaded from: classes10.dex */
public final class f {

    /* renamed from: a */
    public static final f f307345a = new f();

    public final int a(String apkFilePath, String cPatchPath, String outPatchFilePath, a patcher) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        int i16;
        int i17;
        String str;
        Iterable<b> iterable;
        Object next;
        o.g(apkFilePath, "apkFilePath");
        o.g(cPatchPath, "cPatchPath");
        o.g(outPatchFilePath, "outPatchFilePath");
        o.g(patcher, "patcher");
        File fileA = h.a();
        File fileA2 = h.a();
        File fileA3 = h.a();
        String msg = "apkFriendFile = " + ((Object) fileA.getAbsolutePath()) + ' ';
        o.g(msg, "msg");
        String str2 = "MicroMsg.PatchCompressor";
        d.f307344a.i("MicroMsg.PatchCompressor", msg);
        String msg2 = "patchFriendFile = " + ((Object) fileA2.getAbsolutePath()) + ' ';
        o.g(msg2, "msg");
        d.f307344a.i("MicroMsg.PatchCompressor", msg2);
        String msg3 = "hPatchFileNoMagic = " + ((Object) fileA3.getAbsolutePath()) + ' ';
        o.g(msg3, "msg");
        d.f307344a.i("MicroMsg.PatchCompressor", msg3);
        ZipFile zipFile = new ZipFile(new File(apkFilePath));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileA);
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                o.f(enumerationEntries, "zf.entries()");
                ArrayList list = Collections.list(enumerationEntries);
                o.f(list, "list(this)");
                Iterator it = list.iterator();
                while (true) {
                    i16 = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    InputStream inputStream = zipFile.getInputStream((ZipEntry) it.next());
                    o.f(inputStream, "zf.getInputStream(it)");
                    byte[] bArr = new byte[16384];
                    while (true) {
                        int i18 = inputStream.read(bArr);
                        if (i18 >= 0) {
                            fileOutputStream.write(bArr, 0, i18);
                        }
                    }
                    fileOutputStream.flush();
                }
                ai5.b.a(fileOutputStream, null);
                ai5.b.a(zipFile, null);
                String msg4 = o.m("apk mergeFile len: ", Long.valueOf(fileA.length()));
                o.g(msg4, "msg");
                d.f307344a.i("MicroMsg.ZipUncompress", msg4);
                DataInputStream dataInputStream = new DataInputStream(new FileInputStream(new File(cPatchPath)));
                try {
                    if (dataInputStream.readLong() != 96093072812398L) {
                        ai5.b.a(dataInputStream, null);
                    } else {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(fileA3);
                        try {
                            ai5.a.b(dataInputStream, fileOutputStream2, 0, 2, null);
                            fileOutputStream2.flush();
                            ai5.b.a(fileOutputStream2, null);
                            ai5.b.a(dataInputStream, null);
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                    String absolutePath = fileA.getAbsolutePath();
                    o.f(absolutePath, "apkFriendFile.absolutePath");
                    String absolutePath2 = fileA3.getAbsolutePath();
                    o.f(absolutePath2, "hPatchFileNoMagic.absolutePath");
                    String absolutePath3 = fileA2.getAbsolutePath();
                    o.f(absolutePath3, "patchFriendFile.absolutePath");
                    int iA = patcher.a(absolutePath, absolutePath2, absolutePath3);
                    String absolutePath4 = fileA2.getAbsolutePath();
                    o.f(absolutePath4, "patchFriendFile.absolutePath");
                    d.f307344a.d("MicroMsg.ZipUncompress", "friendlyToZipFile");
                    File fileA4 = h.a();
                    h.a();
                    dataInputStream = new DataInputStream(new FileInputStream(new File(absolutePath4)));
                    try {
                        if (dataInputStream.readLong() != 96093072812398L) {
                            ai5.b.a(dataInputStream, null);
                            iterable = p0.f327427d;
                            i17 = iA;
                            str = "MicroMsg.PatchCompressor";
                        } else {
                            int i19 = dataInputStream.readInt();
                            ArrayList arrayList = new ArrayList();
                            int i26 = 0;
                            while (i26 < i19) {
                                i26++;
                                int i27 = dataInputStream.readInt();
                                byte[] bArr2 = new byte[i27];
                                dataInputStream.read(bArr2, i16, i27);
                                arrayList.add(new b(new String(bArr2, wk5.c.f393260a), new g(dataInputStream.readLong(), dataInputStream.readLong()), dataInputStream.readBoolean()));
                                iA = iA;
                                str2 = str2;
                                i16 = 0;
                            }
                            i17 = iA;
                            str = str2;
                            fileOutputStream = new FileOutputStream(fileA4);
                            try {
                                ai5.a.b(dataInputStream, fileOutputStream, 0, 2, null);
                                fileOutputStream.flush();
                                ai5.b.a(fileOutputStream, null);
                                ai5.b.a(dataInputStream, null);
                                iterable = arrayList;
                            } finally {
                            }
                        }
                        File file = new File(outPatchFilePath);
                        ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(file));
                        try {
                            nv4.a aVar = new nv4.a(fileA4);
                            try {
                                n0.D0(iterable, new j());
                                for (b bVar : iterable) {
                                    String str3 = bVar.f307340a;
                                    g gVar = bVar.f307341b;
                                    ZipEntry zipEntry = new ZipEntry(str3);
                                    zipEntry.setMethod(8);
                                    zipOutputStream.putNextEntry(zipEntry);
                                    Iterable iterable2 = iterable;
                                    aVar.a(gVar.f307346a, gVar.f307347b);
                                    String msg5 = bVar.f307340a + "before DEFLATED: " + gVar;
                                    o.g(msg5, "msg");
                                    d.f307344a.i("MicroMsg.ZipUncompress", msg5);
                                    byte[] bArr3 = new byte[16384];
                                    while (true) {
                                        int i28 = aVar.read(bArr3);
                                        if (i28 < 0) {
                                            break;
                                        }
                                        zipOutputStream.write(bArr3, 0, i28);
                                    }
                                    zipOutputStream.flush();
                                    zipOutputStream.flush();
                                    zipOutputStream.closeEntry();
                                    iterable = iterable2;
                                }
                                Iterable<b> iterable3 = iterable;
                                ai5.b.a(aVar, null);
                                ai5.b.a(zipOutputStream, null);
                                nv4.a aVar2 = new nv4.a(file);
                                try {
                                    List listA = ov4.c.a(aVar2);
                                    aVar2.close();
                                    n0.D0(listA, new i());
                                    for (b bVar2 : iterable3) {
                                        Iterator it5 = ((ArrayList) listA).iterator();
                                        while (true) {
                                            if (!it5.hasNext()) {
                                                next = null;
                                                break;
                                            }
                                            next = it5.next();
                                            if (o.b(((ov4.a) next).f322696i, bVar2.f307340a)) {
                                                break;
                                            }
                                        }
                                        ov4.a aVar3 = (ov4.a) next;
                                        if (aVar3 != null) {
                                            g gVar2 = new g(aVar3.f322695h, aVar3.f322690c);
                                            bVar2.getClass();
                                            bVar2.f307343d = gVar2;
                                            String msg6 = bVar2.f307340a + "after DEFLATED: " + bVar2.f307343d;
                                            o.g(msg6, "msg");
                                            d.f307344a.i("MicroMsg.ZipUncompress", msg6);
                                        }
                                    }
                                    String msg7 = o.m("inFriendlyFile length=", Long.valueOf(fileA4.length()));
                                    o.g(msg7, "msg");
                                    d.f307344a.i("MicroMsg.ZipUncompress", msg7);
                                    String msg8 = o.m("tmpFile length=", Long.valueOf(file.length()));
                                    o.g(msg8, "msg");
                                    d.f307344a.i("MicroMsg.ZipUncompress", msg8);
                                    StringBuilder sb6 = new StringBuilder("uncompressor: result:");
                                    int i29 = i17;
                                    sb6.append(i29);
                                    sb6.append(' ');
                                    String msg9 = sb6.toString();
                                    o.g(msg9, "msg");
                                    String str4 = str;
                                    d.f307344a.i(str4, msg9);
                                    String msg10 = "filePath:" + outPatchFilePath + " len:" + new File(outPatchFilePath).length();
                                    o.g(msg10, "msg");
                                    d.f307344a.i(str4, msg10);
                                    return i29;
                                } finally {
                                }
                            } finally {
                            }
                        } catch (Throwable th6) {
                            try {
                                throw th6;
                            } catch (Throwable th7) {
                                ai5.b.a(zipOutputStream, th6);
                                throw th7;
                            }
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
                try {
                    throw th;
                } finally {
                    ai5.b.a(fileOutputStream, th);
                }
            }
        } catch (Throwable th8) {
            try {
                throw th8;
            } catch (Throwable th9) {
                ai5.b.a(zipFile, th8);
                throw th9;
            }
        }
    }
}
