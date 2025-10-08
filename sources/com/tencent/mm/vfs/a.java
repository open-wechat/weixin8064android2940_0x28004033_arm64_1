package com.tencent.mm.vfs;

import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import com.tencent.wcdb.core.Database;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public abstract class a implements q2 {

    /* renamed from: d */
    public final w5 f199450d;

    public a() {
        this.f199450d = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public long D(String str, q2 q2Var, String str2, boolean z16) throws Throwable {
        WritableByteChannel writableByteChannel;
        WritableByteChannel writableByteChannelH;
        Pattern pattern = e8.f199603a;
        WritableByteChannel writableByteChannel2 = null;
        try {
            ReadableByteChannel readableByteChannelU = q2Var.u(str2);
            try {
                writableByteChannelH = h(str, false);
            } catch (Throwable th6) {
                th = th6;
            }
            try {
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(8192);
                byteBufferAllocateDirect.clear();
                long jWrite = 0;
                while (jWrite < Database.DictDefaultMatchValue) {
                    long j16 = Database.DictDefaultMatchValue - jWrite;
                    if (j16 < byteBufferAllocateDirect.capacity()) {
                        byteBufferAllocateDirect.limit((int) j16);
                    }
                    if (readableByteChannelU.read(byteBufferAllocateDirect) < 0) {
                        break;
                    }
                    byteBufferAllocateDirect.flip();
                    jWrite += writableByteChannelH.write(byteBufferAllocateDirect);
                    byteBufferAllocateDirect.clear();
                }
                e8.c(readableByteChannelU);
                e8.c(writableByteChannelH);
                return jWrite;
            } catch (Throwable th7) {
                th = th7;
                writableByteChannel2 = writableByteChannelH;
                writableByteChannel = writableByteChannel2;
                writableByteChannel2 = readableByteChannelU;
                e8.c(writableByteChannel2);
                e8.c(writableByteChannel);
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
            writableByteChannel = null;
        }
    }

    public boolean E(String str, q2 q2Var, String str2) {
        return false;
    }

    public boolean F(String str, q2 q2Var, String str2) {
        return true;
    }

    public void G(int i16, Object... objArr) {
        HashMap map;
        w5 w5Var = this.f199450d;
        if (w5Var == null) {
            return;
        }
        if (objArr.length == 0) {
            map = null;
        } else {
            HashMap map2 = new HashMap(objArr.length / 2);
            int i17 = 0;
            while (i17 < objArr.length - 1) {
                int i18 = i17 + 1;
                Object obj = objArr[i17];
                if (i18 >= objArr.length) {
                    break;
                }
                map2.put(obj.toString(), objArr[i18]);
                i17 = i18 + 1;
            }
            map = map2;
        }
        w5Var.a(this, i16, map);
    }

    @Override // com.tencent.mm.vfs.q2
    public WritableByteChannel h(String str, boolean z16) {
        return Channels.newChannel(c(str, z16));
    }

    @Override // com.tencent.mm.vfs.q2
    public long i(String str, q2 q2Var, String str2, boolean z16) throws IOException {
        q2 q2VarP = e8.p(this, str, 2);
        q2 q2VarP2 = e8.p(q2Var, str2, 1);
        if (q2VarP == null || q2VarP2 == null) {
            throw new IOException("Cannot resolve delegate filesystem.");
        }
        return q2VarP instanceof a ? ((a) q2VarP).D(str, q2VarP2, str2, z16) : q2VarP.i(str, q2VarP2, str2, z16);
    }

    @Override // com.tencent.mm.vfs.q2
    public void r(CancellationSignal cancellationSignal) {
    }

    public String toString() {
        return "State -> " + x();
    }

    @Override // com.tencent.mm.vfs.q2
    public ReadableByteChannel u(String str) {
        return Channels.newChannel(a(str));
    }

    @Override // com.tencent.mm.vfs.q2
    public boolean v(String str, q2 q2Var, String str2) throws IOException {
        q2 q2VarP = e8.p(this, str, 2);
        q2 q2VarP2 = e8.p(q2Var, str2, 1);
        if (q2VarP == null || q2VarP2 == null) {
            throw new IOException("Cannot resolve delegate filesystem.");
        }
        if (!(q2VarP2 instanceof a) || ((a) q2VarP2).F(str2, q2VarP, str)) {
            return q2VarP instanceof a ? ((a) q2VarP).E(str, q2VarP2, str2) : q2VarP.v(str, q2VarP2, str2);
        }
        return false;
    }

    @Override // com.tencent.mm.vfs.q2
    public ParcelFileDescriptor w(String str, String str2) throws FileNotFoundException {
        throw new FileNotFoundException("Not supported by the filesystem.");
    }

    public a(FileSystem fileSystem, Map map) {
        if (!(fileSystem instanceof AbstractFileSystem)) {
            this.f199450d = null;
        } else {
            x5 x5Var = ((AbstractFileSystem) fileSystem).f199365d;
            this.f199450d = x5Var != null ? x5Var.b(map) : null;
        }
    }
}
