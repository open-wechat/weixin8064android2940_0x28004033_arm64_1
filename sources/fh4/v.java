package fh4;

import android.content.pm.PackageManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.NoSuchPaddingException;

/* loaded from: classes10.dex */
public class v {

    /* renamed from: a */
    public static final AtomicInteger f229403a = new AtomicInteger();

    public void a(int i16) {
        b(i16, null, false);
    }

    public void b(int i16, byte[] bArr, boolean z16) throws NoSuchPaddingException, NoSuchAlgorithmException, PackageManager.NameNotFoundException, InvalidKeyException, IOException {
        if (z16) {
            bArr = com.tencent.mm.plugin.wear.model.g.fa().b(bArr);
        }
        int iIncrementAndGet = f229403a.incrementAndGet();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeInt(0);
            dataOutputStream.writeInt(iIncrementAndGet);
            dataOutputStream.writeInt(i16);
            if (bArr == null || bArr.length <= 0) {
                dataOutputStream.writeInt(0);
            } else {
                dataOutputStream.writeInt(bArr.length);
                dataOutputStream.write(bArr);
            }
            com.tencent.mm.plugin.wear.model.g.fa().e(byteArrayOutputStream.toByteArray());
        } catch (IOException e16) {
            m2.n("MicroMsg.Wear.WearPushServerLogic", e16, "gen response data error connectType=%d, sessionId=%d, funId=%d", 0, Integer.valueOf(iIncrementAndGet), Integer.valueOf(i16));
        }
    }
}
