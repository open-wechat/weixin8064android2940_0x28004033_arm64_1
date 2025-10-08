package ng1;

import android.os.Looper;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;

/* loaded from: classes8.dex */
public class f implements hg1.e {

    /* renamed from: k, reason: collision with root package name */
    public static final byte[] f311080k = "GSMW".getBytes();

    /* renamed from: d, reason: collision with root package name */
    public q3 f311084d;

    /* renamed from: a, reason: collision with root package name */
    public Boolean f311081a = Boolean.FALSE;

    /* renamed from: b, reason: collision with root package name */
    public ServerSocket f311082b = null;

    /* renamed from: c, reason: collision with root package name */
    public Socket f311083c = null;

    /* renamed from: e, reason: collision with root package name */
    public final q3 f311085e = new q3(Looper.getMainLooper());

    /* renamed from: f, reason: collision with root package name */
    public DataOutputStream f311086f = null;

    /* renamed from: g, reason: collision with root package name */
    public final Object f311087g = new Object();

    /* renamed from: h, reason: collision with root package name */
    public int f311088h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f311089i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f311090j = 0;

    public f() {
        this.f311084d = null;
        q3 q3Var = this.f311084d;
        if (q3Var == null || q3Var.isQuit()) {
            this.f311084d = new q3("BackupJavaEngine_handler");
        }
    }

    public static void c(f fVar, String str, int i16) {
        fVar.getClass();
        int i17 = ((i16 >> 8) & 255) | ((i16 & 255) << 8);
        m2.j("MicroMsg.BakOldJavaEngine", "doConnect serverIp:%s, port:%d", str, Integer.valueOf(i17));
        try {
            InetAddress byName = InetAddress.getByName(str);
            m2.j("MicroMsg.BakOldJavaEngine", "TCP  Connecting...", null);
            Socket socket = new Socket(byName, i17);
            fVar.f311083c = socket;
            socket.setKeepAlive(true);
            m2.j("MicroMsg.BakOldJavaEngine", "TCP connected" + fVar.f311083c.toString(), null);
            fVar.f311086f = new DataOutputStream(new BufferedOutputStream(fVar.f311083c.getOutputStream()));
            DataInputStream dataInputStream = new DataInputStream(fVar.f311083c.getInputStream());
            fVar.f311081a = Boolean.FALSE;
            fVar.d(true, 0, 10002, null);
            while (!fVar.f311081a.booleanValue()) {
                fVar.f(dataInputStream);
            }
        } catch (IOException e16) {
            m2.e("MicroMsg.BakOldJavaEngine", "doConnect %s", e16);
            fVar.e();
            fVar.d(true, 0, CodecError.CONFIG_SURFACE_NOT_VALID, ("doConnect " + e16).getBytes());
        }
    }

    @Override // hg1.e
    public void a(int i16, byte[] bArr, int i17) {
        if (this.f311084d == null) {
            this.f311085e.postDelayed(new d(this, i16, bArr), 200L);
        } else if (this.f311081a.booleanValue()) {
            m2.e("MicroMsg.BakOldJavaEngine", "engine has stop", null);
        } else {
            this.f311084d.post(new e(this, bArr));
        }
    }

    @Override // hg1.e
    public int b(int i16, byte[] bArr, int i17) {
        return 0;
    }

    public final void d(boolean z16, int i16, int i17, byte[] bArr) {
        this.f311085e.post(new c(this, z16, i16, i17, bArr));
    }

    public final void e() {
        this.f311088h = 0;
        this.f311089i = 0;
        this.f311090j = 0L;
        this.f311081a = Boolean.TRUE;
        try {
            synchronized (this.f311087g) {
                DataOutputStream dataOutputStream = this.f311086f;
                if (dataOutputStream != null) {
                    dataOutputStream.close();
                }
            }
        } catch (Exception unused) {
        }
        try {
            Socket socket = this.f311083c;
            if (socket != null) {
                socket.close();
            }
        } catch (Exception unused2) {
        }
    }

    public final void f(DataInputStream dataInputStream) {
        boolean z16;
        while (!this.f311081a.booleanValue() && this.f311088h != 4) {
            try {
                byte b16 = dataInputStream.readByte();
                byte[] bArr = f311080k;
                int i16 = this.f311088h;
                if (bArr[i16] == b16) {
                    this.f311088h = i16 + 1;
                } else {
                    long jI1 = x8.i1();
                    long j16 = jI1 - this.f311090j;
                    int i17 = this.f311089i;
                    if (i17 - j16 < 10) {
                        if (i17 < 0) {
                            this.f311089i = 0;
                        }
                        this.f311089i++;
                        this.f311090j = jI1;
                        z16 = false;
                    } else {
                        z16 = true;
                    }
                    if (!z16) {
                        String str = String.format("GSMW in the %dth step error:expect:%02X, butGet:%02X", Integer.valueOf(this.f311088h + 1), Integer.valueOf(bArr[this.f311088h] & 255), Integer.valueOf(b16 & 255));
                        m2.e("MicroMsg.BakOldJavaEngine", str, null);
                        d(true, 0, CdnLogic.kMediaTypeFavoriteBigFile, str.getBytes());
                    }
                    this.f311088h = 0;
                }
            } catch (Exception e16) {
                e = e16;
            }
        }
        this.f311088h = 0;
        int i18 = dataInputStream.readInt();
        short s16 = dataInputStream.readShort();
        short s17 = dataInputStream.readShort();
        int i19 = dataInputStream.readInt();
        if (i19 > 16777216) {
            String str2 = String.format("loopRead size to large:%d", Integer.valueOf(i19));
            m2.e("MicroMsg.BakOldJavaEngine", str2, null);
            this.f311081a = Boolean.TRUE;
            d(true, 0, CdnLogic.kMediaTypeFavoriteBigFile, str2.getBytes());
            return;
        }
        int i26 = dataInputStream.readInt();
        m2.j("MicroMsg.BakOldJavaEngine", "read buf size:" + i19, null);
        int i27 = i19 + (-20);
        byte[] bArr2 = new byte[i27];
        int i28 = 0;
        while (i28 < i27) {
            try {
                int i29 = dataInputStream.read(bArr2, i28, i27 - i28);
                if (i29 == -1) {
                    try {
                        Thread.sleep(200L);
                    } catch (InterruptedException unused) {
                    }
                } else {
                    i28 += i29;
                }
            } catch (Exception e17) {
                e = e17;
                m2.e("MicroMsg.BakOldJavaEngine", "loopRead %s", e);
                try {
                    dataInputStream.close();
                } catch (IOException unused2) {
                }
                if (!this.f311081a.booleanValue()) {
                    d(true, 0, 10006, ("read_error " + e).getBytes());
                }
                e();
                return;
            }
        }
        PByteArray pByteArray = new PByteArray();
        if (lg1.a.a(f311080k, i18, s16, s17, i19, i26, bArr2, pByteArray) == 0) {
            d(false, i18, s17, pByteArray.value);
        } else {
            byte[] bArr3 = pByteArray.value;
            d(true, 0, CdnLogic.kMediaTypeFavoriteBigFile, (bArr3 == null ? "" : new String(bArr3)).getBytes());
        }
    }

    public void g(int i16, List list) {
        m2.j("MicroMsg.BakOldJavaEngine", "connect type:%d", Integer.valueOf(i16));
        q3 q3Var = this.f311084d;
        if (q3Var == null || q3Var.isQuit()) {
            this.f311084d = new q3("BackupJavaEngine_handler");
        }
        ot4.d.b(new b(this, i16, list), "BackupJavaEngine_connect");
    }

    public void h() {
        m2.j("MicroMsg.BakOldJavaEngine", "close connect", null);
        e();
        d(true, 0, CodecError.CONFIG_SURFACE_NULL, null);
    }
}
