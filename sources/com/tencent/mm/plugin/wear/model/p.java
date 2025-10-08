package com.tencent.mm.plugin.wear.model;

import android.content.pm.PackageManager;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.MessageApi;
import com.google.android.gms.wearable.PutDataMapRequest;
import com.google.android.gms.wearable.PutDataRequest;
import com.google.android.gms.wearable.Wearable;
import com.tencent.mm.sdk.platformtools.m2;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes11.dex */
public class p {

    /* renamed from: a */
    public final bh4.c f171411a = new bh4.a();

    /* renamed from: b */
    public final fh4.c f171412b = new fh4.c();

    /* renamed from: c */
    public final fh4.j f171413c = new fh4.j();

    /* renamed from: d */
    public final fh4.k f171414d = new fh4.k();

    /* renamed from: e */
    public final fh4.t f171415e = new fh4.t();

    public byte[] a(byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        byte[] bArrF = this.f171412b.f();
        if (bArr != null && bArrF != null) {
            try {
                rj.k.g(bArrF);
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArrF, "AES");
                Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
                cipher.init(2, secretKeySpec);
                return cipher.doFinal(bArr);
            } catch (Exception e16) {
                m2.n("MicroMsg.Wear.WearConnectLogic", e16, "", new Object[0]);
            }
        }
        return null;
    }

    public byte[] b(byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        byte[] bArrF = this.f171412b.f();
        if (bArr == null || bArrF == null) {
            return null;
        }
        try {
            rj.k.g(bArrF);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArrF, "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(1, secretKeySpec);
            return cipher.doFinal(bArr);
        } catch (Exception e16) {
            m2.n("MicroMsg.Wear.WearConnectLogic", e16, "", new Object[0]);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public bh4.c c() throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            r5 = this;
            bh4.c r0 = r5.f171411a
            r1 = r0
            bh4.a r1 = (bh4.a) r1
            r1.getClass()
            android.content.Context r1 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.pm.PackageManager r1 = r1.getPackageManager()
            r2 = 1
            r3 = 0
            java.lang.String r4 = "com.google.android.wearable.app"
            r1.getPackageInfo(r4, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L17
            r1 = r2
            goto L18
        L17:
            r1 = r3
        L18:
            if (r1 != 0) goto L2d
            android.content.Context r1 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.pm.PackageManager r1 = r1.getPackageManager()
            java.lang.String r4 = "com.google.android.wearable.app.cn"
            r1.getPackageInfo(r4, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L27
            r1 = r2
            goto L28
        L27:
            r1 = r3
        L28:
            if (r1 == 0) goto L2b
            goto L2d
        L2b:
            r1 = r3
            goto L2e
        L2d:
            r1 = r2
        L2e:
            if (r1 == 0) goto L4d
            r1 = r0
            bh4.a r1 = (bh4.a) r1
            com.google.android.gms.common.api.GoogleApiClient r4 = r1.b()
            boolean r4 = r4.isConnected()
            if (r4 != 0) goto L3f
        L3d:
            r2 = r3
            goto L4a
        L3f:
            java.util.HashSet r1 = r1.a()
            int r1 = r1.size()
            if (r1 != 0) goto L4a
            goto L3d
        L4a:
            if (r2 == 0) goto L4d
            return r0
        L4d:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wear.model.p.c():bh4.c");
    }

    public boolean d() {
        return c() != null && ((bh4.a) c()).a().size() > 0;
    }

    public boolean e(byte[] bArr) throws PackageManager.NameNotFoundException {
        bh4.b bVar;
        bh4.b bVar2;
        if (bArr == null || !d()) {
            return false;
        }
        String str = String.format("/wechat/%s/%d", "phone", Long.valueOf(System.currentTimeMillis()));
        bh4.c cVarC = c();
        if (cVarC == null) {
            return false;
        }
        if (bArr.length <= 92160) {
            bh4.a aVar = (bh4.a) cVarC;
            HashSet hashSetA = aVar.a();
            bh4.b bVar3 = new bh4.b();
            Iterator it = hashSetA.iterator();
            while (true) {
                if (!it.hasNext()) {
                    bVar = bVar3;
                    break;
                }
                String str2 = (String) it.next();
                if (aVar.b().isConnected()) {
                    bh4.b bVar4 = new bh4.b();
                    Status status = ((MessageApi.SendMessageResult) Wearable.MessageApi.sendMessage(aVar.b(), str2, str, bArr).await(2L, TimeUnit.SECONDS)).getStatus();
                    if (!status.isSuccess()) {
                        bVar4.f16173a = 131072;
                        status.getStatusMessage();
                        m2.e("MicroMsg.Wear.GlobalConnection", "send message not success errorCode=%d | errorMsg=%s", Integer.valueOf(status.getStatusCode()), status.getStatusMessage());
                    }
                    bVar2 = bVar4;
                } else {
                    bVar2 = new bh4.b(131072);
                }
                if (bVar2.f16173a != 0) {
                    bVar = bVar2;
                    break;
                }
            }
        } else {
            bh4.a aVar2 = (bh4.a) cVarC;
            if (aVar2.b().isConnected()) {
                PutDataMapRequest putDataMapRequestCreate = PutDataMapRequest.create(str);
                putDataMapRequestCreate.getDataMap().putLong("key_timestamp", System.currentTimeMillis());
                putDataMapRequestCreate.getDataMap().putAsset("key_data", Asset.createFromBytes(bArr));
                PutDataRequest putDataRequestAsPutDataRequest = putDataMapRequestCreate.asPutDataRequest();
                Wearable.DataApi.putDataItem(aVar2.b(), putDataRequestAsPutDataRequest);
                putDataRequestAsPutDataRequest.getUri().getPath();
                int length = putDataRequestAsPutDataRequest.getData().length;
                bVar = new bh4.b();
            } else {
                bVar = new bh4.b(131072);
            }
        }
        return bVar.f16173a == 0;
    }
}
