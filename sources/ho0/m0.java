package ho0;

import com.tencent.maas.utils.MJAudioPCMExtractor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.ExecutionException;

/* loaded from: classes11.dex */
public final class m0 implements MJAudioPCMExtractor.OnComplete {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f263561a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ fo0.d f263562b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.l f263563c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f263564d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f263565e;

    public m0(kotlin.jvm.internal.c0 c0Var, fo0.d dVar, di5.l lVar, String str, di5.l lVar2) {
        this.f263561a = c0Var;
        this.f263562b = dVar;
        this.f263563c = lVar;
        this.f263564d = str;
        this.f263565e = lVar2;
    }

    @Override // com.tencent.maas.utils.MJAudioPCMExtractor.OnComplete
    public final boolean onComplete(ByteBuffer byteBuffer, boolean z16) throws ExecutionException, InterruptedException, IOException {
        fo0.d dVar = this.f263562b;
        String audioFilePath = this.f263564d;
        kotlin.jvm.internal.c0 c0Var = this.f263561a;
        if (c0Var.f292771d) {
            return false;
        }
        try {
            byteBuffer.rewind();
            int iRemaining = byteBuffer.remaining();
            byte[] bArr = new byte[iRemaining];
            byteBuffer.get(bArr);
            dVar.getClass();
            fo0.g gVar = dVar.f232266b;
            if (gVar != null) {
                gVar.h(bArr, iRemaining, z16);
            }
            fo0.b bVar = dVar.f232265a;
            if (bVar != null) {
                fo0.h hVar = (fo0.h) bVar;
                hVar.a(bArr, iRemaining, z16);
                try {
                    OutputStream outputStream = hVar.f232269f;
                    if (outputStream != null) {
                        outputStream.write(bArr, 0, iRemaining);
                    }
                } catch (Exception unused) {
                }
            }
            if (z16) {
                dVar.a();
                c0Var.f292771d = true;
                di5.l lVar = this.f263563c;
                kotlin.jvm.internal.o.f(audioFilePath, "$audioFilePath");
                lVar.invoke(audioFilePath);
            }
            return true;
        } catch (Exception e16) {
            dVar.a();
            z7 z7VarA = z7.a(audioFilePath);
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = e8.k(str, false, false);
                if (!str.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                m2.j("VideoSubtitleService", "extractAudioPCM: deleteFile = ".concat(audioFilePath), null);
                w6.h(audioFilePath);
            }
            c0Var.f292771d = true;
            this.f263565e.invoke(new IllegalStateException("Encode PCM data to file failed", e16));
            return false;
        }
    }
}
