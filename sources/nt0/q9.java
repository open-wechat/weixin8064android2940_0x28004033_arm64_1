package nt0;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* loaded from: classes8.dex */
public class q9 implements Closeable {

    /* renamed from: d, reason: collision with root package name */
    public final FileChannel f314429d;

    /* renamed from: e, reason: collision with root package name */
    public final ByteBuffer f314430e;

    /* renamed from: f, reason: collision with root package name */
    public long f314431f;

    /* renamed from: g, reason: collision with root package name */
    public long f314432g;

    public q9() throws IOException {
        try {
            FileChannel channel = com.tencent.mm.vfs.w6.B(new com.tencent.mm.vfs.z7(null, null, new File(com.tencent.mm.sdk.platformtools.a3.f181960a.getCacheDir(), "asyncClearMsgStat").getPath(), null, null), true).getChannel();
            this.f314429d = channel;
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(8);
            this.f314430e = byteBufferAllocateDirect;
            channel.read(byteBufferAllocateDirect, 0L);
            if (byteBufferAllocateDirect.remaining() == 8) {
                this.f314431f = byteBufferAllocateDirect.getLong(0);
            }
            byteBufferAllocateDirect.clear();
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgInfoStorageLogic", e16, "Cannot init time statistics", new Object[0]);
            com.tencent.mm.vfs.e8.c(this.f314429d);
            this.f314429d = null;
        }
    }

    public static void b() {
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(new com.tencent.mm.vfs.z7(null, null, new File(com.tencent.mm.sdk.platformtools.a3.f181960a.getCacheDir(), "asyncClearMsgStat").getPath(), null, null), null);
        if (z2VarO.a()) {
            z2VarO.f199952a.e(z2VarO.f199953b);
        }
    }

    public void a() throws IOException {
        if (this.f314432g == 0) {
            return;
        }
        long jCurrentTimeMillis = this.f314431f + (System.currentTimeMillis() - this.f314432g);
        this.f314431f = jCurrentTimeMillis;
        FileChannel fileChannel = this.f314429d;
        if (fileChannel != null) {
            ByteBuffer byteBuffer = this.f314430e;
            byteBuffer.putLong(0, jCurrentTimeMillis);
            try {
                fileChannel.write(byteBuffer, 0L);
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorageLogic", "Cannot update time statistics: " + e16.getMessage(), null);
            }
            byteBuffer.clear();
        }
        this.f314432g = 0L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f314429d.close();
    }
}
