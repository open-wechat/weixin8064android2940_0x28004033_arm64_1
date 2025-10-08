package fh4;

import android.content.pm.PackageManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.NoSuchPaddingException;
import wq4.vw6;

/* loaded from: classes10.dex */
public class s extends gh4.c {

    /* renamed from: d, reason: collision with root package name */
    public final int f229389d = 2;

    /* renamed from: e, reason: collision with root package name */
    public final int f229390e;

    /* renamed from: f, reason: collision with root package name */
    public final int f229391f;

    /* renamed from: g, reason: collision with root package name */
    public final vw6 f229392g;

    public s(t tVar, int i16, int i17, vw6 vw6Var) {
        this.f229390e = i16;
        this.f229391f = i17;
        this.f229392g = vw6Var;
    }

    @Override // gh4.d
    public String b() {
        return "WearVoiceToTextTask";
    }

    @Override // gh4.c
    public void c() throws NoSuchPaddingException, NoSuchAlgorithmException, PackageManager.NameNotFoundException, InvalidKeyException, IOException {
        int i16 = this.f229390e;
        int i17 = this.f229389d;
        int i18 = this.f229391f;
        try {
            byte[] bArrB = com.tencent.mm.plugin.wear.model.g.fa().b(this.f229392g.toByteArray());
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeInt(i17);
                dataOutputStream.writeInt(i16);
                dataOutputStream.writeInt(i18);
                if (bArrB == null || bArrB.length <= 0) {
                    dataOutputStream.writeInt(0);
                } else {
                    dataOutputStream.writeInt(bArrB.length);
                    dataOutputStream.write(bArrB);
                }
                m2.j("MicroMsg.Wear.VoiceToTextServer", "send data funId=%d length=%d", Integer.valueOf(i18), Integer.valueOf(byteArrayOutputStream.toByteArray().length));
                com.tencent.mm.plugin.wear.model.g.fa().e(byteArrayOutputStream.toByteArray());
            } catch (IOException e16) {
                m2.n("MicroMsg.Wear.VoiceToTextServer", e16, "gen response data error connectType=%d, sessionId=%d, funId=%d", Integer.valueOf(i17), Integer.valueOf(i16), Integer.valueOf(i18));
            }
        } catch (IOException e17) {
            m2.n("MicroMsg.Wear.VoiceToTextServer", e17, "", new Object[0]);
        }
    }
}
