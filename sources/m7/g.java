package m7;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes10.dex */
public class g implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final File f302911d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f302912e;

    public g(h hVar, File file) {
        this.f302912e = hVar;
        this.f302911d = file;
    }

    @Override // java.util.concurrent.Callable
    public Object call() throws IOException {
        h hVar = this.f302912e;
        hVar.getClass();
        File file = this.f302911d;
        long length = 0;
        if (file.exists()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!file.setLastModified(jCurrentTimeMillis)) {
                long length2 = file.length();
                if (length2 != 0) {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rwd");
                    long j16 = length2 - 1;
                    randomAccessFile.seek(j16);
                    byte b16 = randomAccessFile.readByte();
                    randomAccessFile.seek(j16);
                    randomAccessFile.write(b16);
                    randomAccessFile.close();
                } else if (!file.delete() || !file.createNewFile()) {
                    throw new IOException("Error recreate zero-size file " + file);
                }
                if (file.lastModified() < jCurrentTimeMillis) {
                    String.format("Last modified date %s is not set for file %s", new Date(file.lastModified()), file.getAbsolutePath());
                }
            }
        }
        File parentFile = file.getParentFile();
        List<File> linkedList = new LinkedList();
        File[] fileArrListFiles = parentFile.listFiles();
        if (fileArrListFiles != null) {
            linkedList = Arrays.asList(fileArrListFiles);
            Collections.sort(linkedList, new e(null));
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            length += ((File) it.next()).length();
        }
        linkedList.size();
        for (File file2 : linkedList) {
            if (!(length <= ((j) hVar).f302914b)) {
                long length3 = file2.length();
                if (file2.delete()) {
                    length -= length3;
                    file2.toString();
                } else {
                    file2.toString();
                }
            }
        }
        return null;
    }
}
