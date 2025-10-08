package pn3;

import com.tencent.mm.autogen.events.DecodeQRCodeInImageSyncEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.u3;
import gc5.r0;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public class d extends com.tencent.mm.sdk.event.n {
    public d() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        DecodeQRCodeInImageSyncEvent decodeQRCodeInImageSyncEvent = (DecodeQRCodeInImageSyncEvent) iEvent;
        if (x8.K0(decodeQRCodeInImageSyncEvent.f51427g.f214142a)) {
            m2.e("DECODE_QRCODE_IN_IMAGE_HANDLER", "[-] img path is null or empty.", null);
            decodeQRCodeInImageSyncEvent.f51428h.f214204a = null;
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            String[][] strArr = {null};
            r0.f237424h.b(a3.f181960a, System.currentTimeMillis(), decodeQRCodeInImageSyncEvent.f51427g.f214142a, new c(this, strArr, countDownLatch));
            try {
                countDownLatch.await(5L, TimeUnit.SECONDS);
            } catch (Throwable th6) {
                m2.n("DECODE_QRCODE_IN_IMAGE_HANDLER", th6, "[-] Timeout when wait for decoding.", new Object[0]);
                u3 u3Var = decodeQRCodeInImageSyncEvent.f51428h;
                u3Var.f214204a = new String[]{"<timeout>"};
                u3Var.f214205b = true;
            }
            synchronized (strArr) {
                String[] strArr2 = strArr[0];
                if (strArr2 == null || strArr2.length <= 0) {
                    decodeQRCodeInImageSyncEvent.f51428h.f214204a = null;
                } else {
                    decodeQRCodeInImageSyncEvent.f51428h.f214204a = strArr2;
                }
            }
        }
        return false;
    }
}
