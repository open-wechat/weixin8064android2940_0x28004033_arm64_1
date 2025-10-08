package en5;

import io.flutter.embedding.android.KeyboardMap;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes15.dex */
public class i implements Closeable {

    /* renamed from: d, reason: collision with root package name */
    public final FileChannel f222273d;

    public i(File file) {
        if (file == null || !file.exists()) {
            throw new IllegalArgumentException("File is null or does not exist");
        }
        this.f222273d = new FileInputStream(file).getChannel();
    }

    public void a(ByteBuffer byteBuffer, long j16, int i16) {
        byteBuffer.position(0);
        byteBuffer.limit(i16);
        long j17 = 0;
        while (j17 < i16) {
            int i17 = this.f222273d.read(byteBuffer, j16 + j17);
            if (i17 == -1) {
                throw new EOFException();
            }
            j17 += i17;
        }
        byteBuffer.position(0);
    }

    public int b(ByteBuffer byteBuffer, long j16) {
        a(byteBuffer, j16, 2);
        return byteBuffer.getShort() & 65535;
    }

    public List c() throws IOException {
        d hVar;
        long j16;
        c cVarA;
        FileChannel fileChannel = this.f222273d;
        fileChannel.position(0L);
        ArrayList arrayList = new ArrayList();
        fileChannel.position(0L);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferAllocate.order(byteOrder);
        if (f(byteBufferAllocate, 0L) != 1179403647) {
            throw new IllegalArgumentException("Invalid ELF Magic!");
        }
        a(byteBufferAllocate, 4L, 1);
        short s16 = (short) (byteBufferAllocate.get() & 255);
        a(byteBufferAllocate, 5L, 1);
        boolean z16 = ((short) (byteBufferAllocate.get() & 255)) == 2;
        if (s16 == 1) {
            hVar = new g(z16, this);
        } else {
            if (s16 != 2) {
                throw new IllegalStateException("Invalid class type!");
            }
            hVar = new h(z16, this);
        }
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(8);
        if (hVar.f222260a) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        byteBufferAllocate2.order(byteOrder);
        long j17 = hVar.f222264e;
        if (j17 == 65535) {
            j17 = hVar.c(0).f222270a;
        }
        long j18 = 0;
        while (true) {
            if (j18 >= j17) {
                j16 = 0;
                break;
            }
            e eVarB = hVar.b(j18);
            if (eVarB.f222266a == 2) {
                j16 = eVarB.f222267b;
                break;
            }
            j18++;
        }
        if (j16 == 0) {
            return Collections.unmodifiableList(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        long j19 = 0;
        int i16 = 0;
        do {
            cVarA = hVar.a(j16, i16);
            long j26 = cVarA.f222258a;
            if (j26 == 1) {
                arrayList2.add(Long.valueOf(cVarA.f222259b));
            } else if (j26 == 5) {
                j19 = cVarA.f222259b;
            }
            i16++;
        } while (cVarA.f222258a != 0);
        if (j19 == 0) {
            throw new IllegalStateException("String table offset not found!");
        }
        for (long j27 = 0; j27 < j17; j27++) {
            e eVarB2 = hVar.b(j27);
            if (eVarB2.f222266a == 1) {
                long j28 = eVarB2.f222268c;
                if (j28 <= j19 && j19 <= eVarB2.f222269d + j28) {
                    long j29 = (j19 - j28) + eVarB2.f222267b;
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        long jLongValue = ((Long) it.next()).longValue() + j29;
                        StringBuilder sb6 = new StringBuilder();
                        while (true) {
                            long j36 = jLongValue + 1;
                            a(byteBufferAllocate2, jLongValue, 1);
                            short s17 = (short) (byteBufferAllocate2.get() & 255);
                            if (s17 != 0) {
                                sb6.append((char) s17);
                                jLongValue = j36;
                            }
                        }
                        arrayList.add(sb6.toString());
                    }
                    return arrayList;
                }
            }
        }
        throw new IllegalStateException("Could not map vma to file offset!");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f222273d.close();
    }

    public long f(ByteBuffer byteBuffer, long j16) {
        a(byteBuffer, j16, 4);
        return byteBuffer.getInt() & KeyboardMap.kValueMask;
    }
}
