package q31;

import android.os.Environment;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class b {

    /* renamed from: a */
    public final short f332832a;

    /* renamed from: b */
    public boolean f332833b = false;

    /* renamed from: c */
    public int f332834c = 0;

    /* renamed from: d */
    public short f332835d = 0;

    /* renamed from: e */
    public int f332836e = 0;

    /* renamed from: f */
    public final List f332837f = new ArrayList();

    /* renamed from: g */
    public ByteBuffer f332838g = null;

    /* renamed from: h */
    public final OutputStream f332839h;

    /* renamed from: i */
    public final OutputStream f332840i;

    /* renamed from: j */
    public final OutputStream f332841j;

    /* renamed from: k */
    public final boolean f332842k;

    public b(short s16, boolean z16) {
        this.f332832a = (short) 0;
        this.f332839h = null;
        this.f332840i = null;
        this.f332841j = null;
        System.currentTimeMillis();
        this.f332842k = false;
        this.f332832a = s16;
        this.f332842k = z16;
        m2.j("MicroMsg.GameAudioStream", "[hilive] create GameAudioStream sessionId: " + ((int) s16) + ", enableDebug: " + z16, null);
        if (z16) {
            try {
                String str = Environment.getExternalStorageDirectory() + "/pcm-in-" + ((int) s16) + ".pcm";
                try {
                    r6 r6Var = new r6(z7.a(str));
                    if (r6Var.m()) {
                        r6Var.l();
                    }
                    r6Var.k();
                } catch (Exception unused) {
                }
                this.f332839h = w6.L(str, false);
                String str2 = Environment.getExternalStorageDirectory() + "/pcm-sl-" + ((int) s16) + ".pcm";
                try {
                    r6 r6Var2 = new r6(z7.a(str2));
                    if (r6Var2.m()) {
                        r6Var2.l();
                    }
                    r6Var2.k();
                } catch (Exception unused2) {
                }
                this.f332840i = w6.L(str2, false);
                this.f332841j = w6.L(Environment.getExternalStorageDirectory() + "/pcm-ou-" + ((int) s16) + ".pcm", false);
            } catch (Exception unused3) {
            }
        }
    }

    public byte[] a() throws IOException {
        byte[] bArrArray;
        byte[] bArrArray2;
        List list = this.f332837f;
        boolean zIsEmpty = ((ArrayList) list).isEmpty();
        boolean z16 = this.f332842k;
        if (zIsEmpty) {
            if (this.f332838g.position() == 0) {
                bArrArray = new byte[this.f332836e];
            } else {
                this.f332838g.rewind();
                bArrArray = this.f332838g.array();
                this.f332838g.clear();
                OutputStream outputStream = this.f332840i;
                if (outputStream != null) {
                    try {
                        outputStream.write(bArrArray);
                    } catch (IOException unused) {
                    }
                }
            }
            bArrArray2 = bArrArray;
            if (z16) {
                this.f332838g.position();
            }
        } else {
            bArrArray2 = ((ByteBuffer) ((ArrayList) list).get(0)).array();
            ((ArrayList) list).remove(0);
            if (z16) {
                byte b16 = bArrArray2[0];
                byte b17 = bArrArray2[10];
                byte b18 = bArrArray2[100];
            }
        }
        System.currentTimeMillis();
        OutputStream outputStream2 = this.f332841j;
        if (outputStream2 != null) {
            try {
                outputStream2.write(bArrArray2);
            } catch (IOException unused2) {
            }
        }
        return bArrArray2;
    }

    public final void b(short s16, int i16) {
        if (this.f332833b && this.f332835d == s16 && this.f332834c == i16) {
            return;
        }
        this.f332833b = true;
        this.f332834c = i16;
        this.f332835d = s16;
        int i17 = 2 * (((s16 * i16) * 40) / 1000);
        this.f332836e = i17;
        this.f332838g = ByteBuffer.allocate(i17);
        m2.j("MicroMsg.GameAudioStream", "[hilive] onReady, sessionId: " + ((int) this.f332832a) + " channel: " + ((int) s16) + " samplerate: " + i16 + " samplesize: " + this.f332836e, null);
    }

    public void c() {
        m2.j("MicroMsg.GameAudioStream", "[hilive] onStop, sessionId: " + ((int) this.f332832a) + " samplesize: " + this.f332836e + " remainBuffer: " + this.f332837f.size(), null);
        try {
            OutputStream outputStream = this.f332839h;
            if (outputStream != null) {
                outputStream.close();
            }
            OutputStream outputStream2 = this.f332840i;
            if (outputStream2 != null) {
                outputStream2.close();
            }
            OutputStream outputStream3 = this.f332841j;
            if (outputStream3 != null) {
                outputStream3.close();
            }
        } catch (IOException unused) {
        }
    }

    public void d(short s16, int i16, byte[] bArr, long j16) throws IOException {
        b(s16, i16);
        OutputStream outputStream = this.f332839h;
        if (outputStream != null) {
            try {
                outputStream.write(bArr);
            } catch (IOException unused) {
            }
        }
        boolean z16 = this.f332842k;
        List list = this.f332837f;
        if (z16) {
            int length = bArr.length;
            this.f332838g.capacity();
            ((ArrayList) list).size();
        }
        int i17 = 0;
        while (i17 < bArr.length) {
            int iMin = Math.min(bArr.length - i17, this.f332838g.capacity() - this.f332838g.position());
            this.f332838g.put(bArr, i17, iMin);
            i17 += iMin;
            if (this.f332838g.position() >= this.f332838g.capacity()) {
                if (((ArrayList) list).size() >= 100) {
                    ((ArrayList) list).remove(0);
                    m2.s("MicroMsg.GameAudioStream", "[hilive] buffer full, discard sessionId: " + ((int) this.f332832a), null);
                }
                ByteBuffer byteBuffer = this.f332838g;
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.capacity());
                byteBuffer.rewind();
                byteBufferAllocate.put(byteBuffer);
                byteBuffer.rewind();
                OutputStream outputStream2 = this.f332840i;
                if (outputStream2 != null) {
                    try {
                        outputStream2.write(byteBufferAllocate.array());
                    } catch (IOException unused2) {
                    }
                }
                ((ArrayList) list).add(byteBufferAllocate);
                this.f332838g.clear();
            }
        }
    }

    public void e(short s16, int i16, float[] fArr) throws IOException {
        b(s16, i16);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(fArr.length * 4);
        byteBufferAllocate.asFloatBuffer().put(fArr);
        d(s16, i16, byteBufferAllocate.array(), System.currentTimeMillis());
    }
}
