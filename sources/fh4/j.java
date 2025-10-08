package fh4;

import android.content.res.Resources;
import android.os.Looper;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WearDownloadEmojiEvent;
import com.tencent.mm.autogen.events.WearHardDeviceEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.i20;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import javax.crypto.NoSuchPaddingException;
import nt0.w1;
import wq4.uv6;
import wq4.vv6;

/* loaded from: classes10.dex */
public class j extends b {

    /* renamed from: a */
    public uv6 f229384a;

    @Override // fh4.b
    public List a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(11002);
        return arrayList;
    }

    @Override // fh4.b
    public byte[] b(int i16, byte[] bArr) throws NoSuchPaddingException, InterruptedException, Resources.NotFoundException, NoSuchAlgorithmException, InvalidKeyException {
        if (i16 == 11002) {
            dh4.a.b(1, 0);
            dh4.a.a(0);
            WearDownloadEmojiEvent wearDownloadEmojiEvent = new WearDownloadEmojiEvent();
            String[] stringArray = a3.f181960a.getResources().getStringArray(R.array.s);
            i20 i20Var = wearDownloadEmojiEvent.f52323g;
            i20Var.f213123b = stringArray;
            i20Var.f213122a = 1;
            wearDownloadEmojiEvent.e();
            byte[] bArrA = com.tencent.mm.plugin.wear.model.g.fa().a(bArr);
            if (bArrA != null) {
                try {
                    uv6 uv6Var = new uv6();
                    uv6Var.parseFrom(bArrA);
                    vv6 vv6Var = new vv6();
                    String strS = null;
                    for (int i17 = 20; i17 > 0; i17--) {
                        strS = w1.s();
                        if (!x8.K0(strS)) {
                            break;
                        }
                        try {
                            Thread.sleep(100L);
                        } catch (InterruptedException unused) {
                        }
                    }
                    if (x8.K0(strS)) {
                        return null;
                    }
                    vv6Var.f412914d = strS;
                    String strO = k2.o(a3.f181960a.getSharedPreferences(a3.e(), 0), a3.f181960a);
                    String strD = k2.d();
                    if (strO.equals("language_default")) {
                        vv6Var.f412915e = strD;
                    } else {
                        vv6Var.f412915e = strO;
                    }
                    byte[] bArrB = com.tencent.mm.plugin.wear.model.g.fa().b(vv6Var.toByteArray());
                    if (bArrB == null) {
                        return null;
                    }
                    this.f229384a = uv6Var;
                    WearHardDeviceEvent wearHardDeviceEvent = new WearHardDeviceEvent();
                    wearHardDeviceEvent.f52324g.f213227a = 9;
                    wearHardDeviceEvent.b(Looper.getMainLooper());
                    return bArrB;
                } catch (IOException e16) {
                    m2.n("MicroMsg.Wear.HttpLoginServer", e16, "", new Object[0]);
                }
            }
        }
        return null;
    }
}
