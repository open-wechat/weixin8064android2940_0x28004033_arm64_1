package bl;

import bv4.n0;
import com.tencent.mm.modelvoice.MediaRecorder;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import dw0.w;
import iw1.d0;
import iw1.e0;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import rd5.t0;
import tq4.lf;
import vn.r;
import wk.h0;

/* loaded from: classes13.dex */
public class f implements b {

    /* renamed from: o */
    public static final a f16896o = new a();

    /* renamed from: c */
    public String f16899c;

    /* renamed from: f */
    public final int f16902f;

    /* renamed from: g */
    public final int f16903g;

    /* renamed from: k */
    public volatile OutputStream f16907k;

    /* renamed from: l */
    public int f16908l;

    /* renamed from: n */
    public w f16910n;

    /* renamed from: a */
    public final BlockingQueue f16897a = new ArrayBlockingQueue(1024);

    /* renamed from: b */
    public boolean f16898b = false;

    /* renamed from: d */
    public int f16900d = 0;

    /* renamed from: e */
    public byte[] f16901e = null;

    /* renamed from: h */
    public final Object f16904h = new Object();

    /* renamed from: i */
    public e f16905i = null;

    /* renamed from: j */
    public boolean f16906j = false;

    /* renamed from: m */
    public boolean f16909m = false;

    public f(int i16, int i17) {
        this.f16902f = 16000;
        this.f16903g = 16000;
        this.f16902f = i16;
        this.f16903g = i17;
    }

    @Override // bl.b
    public int a(h0 h0Var, int i16) {
        return e(h0Var, i16, false);
    }

    @Override // bl.b
    public boolean b(String str) {
        OutputStream outputStreamL = null;
        m2.j("MicroMsg.SilkWriter", "initWriter path: " + str, null);
        if (str == null) {
            m2.e("MicroMsg.SilkWriter", "path is null", null);
            return false;
        }
        try {
            r6 r6Var = new r6(z7.a(str));
            r6 r6Var2 = new r6(z7.a(str));
            String strSubstring = str.substring(0, str.lastIndexOf("/") + 1);
            z7 z7VarA = z7.a(strSubstring);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            m2.e("MicroMsg.SilkWriter", "[carl] !!!! VFS parent! exists(ret %s). Parent dir(%s)", Boolean.valueOf(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)), strSubstring);
            if (!r6Var.r().m()) {
                m2.e("MicroMsg.SilkWriter", "[carl] ???? Dir not created! Do mkdirs(ret %s). Parent dir(%s)", Boolean.valueOf(r6Var.r().H()), r6Var.r().o());
                g0.INSTANCE.B(357L, 58L, 1L);
            } else if (!r6Var2.r().m()) {
                m2.e("MicroMsg.SilkWriter", "[carl] !!!! VFS not created dir! Do mkdirs(ret %s). Parent dir(%s)", Boolean.valueOf(r6Var2.r().H()), r6Var.r().o());
                g0.INSTANCE.B(357L, 57L, 1L);
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.SilkWriter", th6, "Check out file dir error.", new Object[0]);
        }
        try {
            outputStreamL = w6.L(str, false);
        } catch (Exception e16) {
            m2.n("MicroMsg.SilkWriter", e16, "initWriter openWrite failed: %s", e16.getMessage());
            g0 g0Var = g0.INSTANCE;
            g0Var.B(357L, 55L, 1L);
            if (lf.f366630k) {
                HashMap map = new HashMap();
                map.put("stack", e16.getMessage());
                g0Var.i("Record", "Write failed", map);
            }
        }
        if (outputStreamL == null) {
            return false;
        }
        try {
            return f(str, outputStreamL);
        } catch (Exception e17) {
            m2.e("MicroMsg.SilkWriter", "initWriter FileOutputStream error:%s", e17.getMessage());
            return false;
        }
    }

    @Override // bl.b
    public boolean c() {
        m2.j("MicroMsg.SilkWriter", "resetWriter", null);
        synchronized (this.f16904h) {
            try {
                w wVar = this.f16910n;
                if (wVar != null) {
                    MediaRecorder.SilkEncUnInit(wVar.f216732a);
                }
            } catch (Throwable th6) {
                throw th6;
            }
        }
        w wVar2 = new w(this.f16902f, this.f16903g, this.f16908l);
        this.f16910n = wVar2;
        if (0 != wVar2.f216732a) {
            return true;
        }
        m2.e("MicroMsg.SilkWriter", "resetWriter SilkEncoderInit Error", null);
        this.f16910n = null;
        return false;
    }

    @Override // bl.b
    public void d() throws ExecutionException, InterruptedException, IOException {
        m2.j("MicroMsg.SilkWriter", "waitStop", null);
        synchronized (this) {
            this.f16898b = true;
        }
        e eVar = this.f16905i;
        if (eVar != null) {
            try {
                Future future = eVar.f16894d;
                if (future != null) {
                    future.get();
                }
            } catch (InterruptedException e16) {
                boolean z16 = x8.f182599a;
                m2.e("MicroMsg.SilkWriter", "exception:%s", c4.c(e16));
            } catch (ExecutionException e17) {
                boolean z17 = x8.f182599a;
                m2.e("MicroMsg.SilkWriter", "exception:%s", c4.c(e17));
            }
        }
        synchronized (this.f16904h) {
            try {
                w wVar = this.f16910n;
                if (wVar != null) {
                    MediaRecorder.SilkEncUnInit(wVar.f216732a);
                }
            } catch (Throwable th6) {
                throw th6;
            }
        }
        m2.j("MicroMsg.SilkWriter", "finish Thread file:" + this.f16899c, null);
        if (this.f16907k != null) {
            try {
                this.f16907k.close();
            } catch (Exception e18) {
                m2.e("MicroMsg.SilkWriter", "close silk file:" + this.f16899c + "msg:" + e18.getMessage(), null);
            }
            this.f16907k = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x018b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0159 A[SYNTHETIC] */
    @Override // bl.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int e(wk.h0 r25, int r26, boolean r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 608
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bl.f.e(wk.h0, int, boolean):int");
    }

    public boolean f(String str, OutputStream outputStream) {
        this.f16899c = str;
        this.f16907k = outputStream;
        this.f16906j = false;
        int iA = r.a();
        if ((iA & 1024) != 0) {
            this.f16908l = 4;
        } else {
            if ((iA & 512) == 0) {
                m2.e("MicroMsg.SilkWriter", "initWriter cpuType error! silk don't support arm_v5!!!!", null);
                return false;
            }
            this.f16908l = 2;
        }
        w wVar = new w(this.f16902f, this.f16903g, this.f16908l);
        this.f16910n = wVar;
        if (0 == wVar.f216732a) {
            m2.e("MicroMsg.SilkWriter", "initWriter SilkEncoderInit Error", null);
            this.f16910n = null;
            return false;
        }
        this.f16901e = new byte[((this.f16902f * 20) * 2) / 1000];
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_msg_voice_silk_opt, -1);
        if (1 == iSa) {
            this.f16909m = true;
        }
        if (iSa == 0) {
            this.f16909m = false;
        }
        if (this.f16909m) {
            w wVar2 = this.f16910n;
            if (wVar2 != null) {
                MediaRecorder.SetVoiceSilkControl(200, 1, wVar2.f216732a);
            }
            m2.j("MicroMsg.SilkWriter", "Voice Message Compression Optimization is Open !", null);
        } else {
            w wVar3 = this.f16910n;
            if (wVar3 != null) {
                MediaRecorder.SetVoiceSilkControl(200, 0, wVar3.f216732a);
            }
            m2.j("MicroMsg.SilkWriter", "Voice Message Compression Optimization is Close !", null);
        }
        return true;
    }

    public void g(byte[] bArr, int i16, boolean z16) {
        Object[] objArr = new Object[4];
        BlockingQueue blockingQueue = this.f16897a;
        objArr[0] = Integer.valueOf(blockingQueue == null ? -1 : ((ArrayBlockingQueue) blockingQueue).size());
        objArr[1] = Integer.valueOf(bArr != null ? bArr.length : -1);
        objArr[2] = Integer.valueOf(i16);
        objArr[3] = Boolean.valueOf(z16);
        m2.j("MicroMsg.SilkWriter", "pushBuf queueLen:%d bufLen:%d len:%d, lastFrame: %s", objArr);
        if (i16 <= 0) {
            return;
        }
        synchronized (this) {
            if (this.f16898b) {
                m2.e("MicroMsg.SilkWriter", "already stop", null);
                return;
            }
            if (this.f16905i == null) {
                this.f16905i = new e(this, null);
                ((t0) t0.f344539d).g(this.f16905i);
            }
            BlockingQueue blockingQueue2 = this.f16897a;
            if (blockingQueue2 != null) {
                try {
                    ((ArrayBlockingQueue) blockingQueue2).add(new h0(bArr, i16, z16));
                } catch (Exception e16) {
                    m2.n("MicroMsg.SilkWriter", e16, "pushBuf add queue error:%s", e16.getMessage());
                }
            }
        }
    }
}
