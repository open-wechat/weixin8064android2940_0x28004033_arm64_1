package fo0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes11.dex */
public class h extends b {

    /* renamed from: f */
    public OutputStream f232269f;

    /* renamed from: g */
    public r6 f232270g;

    @Override // fo0.f
    public void close() throws IOException {
        OutputStream outputStream = this.f232269f;
        if (outputStream != null) {
            try {
                outputStream.flush();
                this.f232269f.close();
            } catch (IOException unused) {
            }
            this.f232269f = null;
        }
    }

    @Override // fo0.f
    public boolean init(String str, int i16, int i17, int i18) {
        try {
            r6 r6Var = new r6(z7.a(str));
            this.f232270g = r6Var;
            if (r6Var.m()) {
                this.f232270g.l();
            }
            this.f232270g.k();
            this.f232269f = new DataOutputStream(w6.L(str, false));
            return true;
        } catch (Exception e16) {
            m2.o("Luggage.PCMAudioEncoder", "", e16);
            return true;
        }
    }
}
