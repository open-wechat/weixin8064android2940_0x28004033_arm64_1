package fh4;

import bv4.n0;
import com.tencent.mapsdk.internal.km;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.q3;
import dw0.r0;
import dw0.x0;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import nt0.n8;
import p53.t0;
import wk.h0;
import wq4.rw6;

/* loaded from: classes7.dex */
public class n extends gh4.d {

    /* renamed from: d, reason: collision with root package name */
    public final rw6 f229386d;

    public n(rw6 rw6Var) {
        this.f229386d = rw6Var;
    }

    @Override // gh4.d
    public void a() throws ExecutionException, InterruptedException, IOException {
        rw6 rw6Var = this.f229386d;
        String strG = x0.g(rw6Var.f409369d, "amr_");
        m2.j("MicroMsg.Wear.HttpReplyServer", "get fileName=%s", strG);
        String strDb = ((y40.b) ((t0) n0.c(t0.class))).Db(v55.p.f378949j, strG, false, true);
        m2.j("MicroMsg.Wear.HttpReplyServer", "get fullPath=%s", strDb);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(rw6Var.f409371f.g());
        bl.f fVar = new bl.f(8000, 16000);
        fVar.b(strDb);
        byte[] bArr = new byte[km.f31538e];
        int i16 = 0;
        while (true) {
            try {
                i16 = byteArrayInputStream.read(bArr, 0, km.f31538e);
            } catch (IOException unused) {
            }
            if (i16 <= 0) {
                fVar.d();
                m2.j("MicroMsg.Wear.HttpReplyServer", "amr compress finish", null);
                x0.t(strG, (int) rw6Var.f409370e, 0, null);
                r0.fa().e();
                m2.j("MicroMsg.Wear.HttpReplyServer", "run service to send the voice", null);
                ((q3) n8.b().s()).d0(rw6Var.f409369d);
                return;
            }
            fVar.a(new h0(bArr, i16), 0);
        }
    }

    @Override // gh4.d
    public String b() {
        return "SendVioceMsgTask";
    }
}
