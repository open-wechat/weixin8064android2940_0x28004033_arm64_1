package vg;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.io.RandomAccessFile;
import kotlin.jvm.internal.q;
import wk5.n0;

/* loaded from: classes8.dex */
public final class d extends q implements di5.a {

    /* renamed from: d */
    public static final d f381476d = new d();

    public d() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r6 r6Var = new r6(z7.a("/sys/class/kgsl/kgsl-3d0/gpubusy"));
        if (r6Var.m()) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(r6Var.o(), "r");
                try {
                    m2.j("MicroMsg.GpuBusySnapshot", "read gpu-busy: " + randomAccessFile.readLine(), null);
                    ai5.b.a(randomAccessFile, null);
                } finally {
                }
            } catch (Throwable th6) {
                m2.n("MicroMsg.GpuBusySnapshot", th6, "read gpu-busy err", new Object[0]);
                String message = th6.getMessage();
                if (message == null) {
                    message = "";
                }
                if (n0.y(message, "EACCES", false)) {
                    return Boolean.TRUE;
                }
            }
        } else {
            m2.s("MicroMsg.GpuBusySnapshot", "file not exists: " + r6Var.o(), null);
        }
        return Boolean.FALSE;
    }
}
