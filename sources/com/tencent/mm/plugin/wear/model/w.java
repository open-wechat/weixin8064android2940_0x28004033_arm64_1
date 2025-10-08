package com.tencent.mm.plugin.wear.model;

import android.content.pm.PackageManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.NoSuchPaddingException;

/* loaded from: classes10.dex */
public class w extends gh4.d {

    /* renamed from: d, reason: collision with root package name */
    public int f171430d;

    /* renamed from: e, reason: collision with root package name */
    public int f171431e;

    /* renamed from: f, reason: collision with root package name */
    public int f171432f;

    /* renamed from: g, reason: collision with root package name */
    public byte[] f171433g;

    public w(WearMessageLogic wearMessageLogic, v vVar) {
    }

    @Override // gh4.d
    public void a() throws NoSuchPaddingException, NoSuchAlgorithmException, PackageManager.NameNotFoundException, InvalidKeyException, IOException {
        m2.j("MicroMsg.Wear.WearMessageLogic", "handle message %s", toString());
        g.aa().requireAccountInitialized();
        fh4.b bVar = (fh4.b) g.aa().f171387d.f229402a.get(Integer.valueOf(this.f171431e));
        if (bVar != null) {
            int i16 = this.f171430d;
            int i17 = this.f171432f;
            int i18 = this.f171431e;
            byte[] bArrA = this.f171433g;
            if (bVar.c(i18) && bArrA != null && (bArrA = g.fa().a(bArrA)) == null) {
                m2.e("MicroMsg.Wear.BaseHttpServer", "request data decrypt error", null);
                return;
            }
            byte[] bArrB = bVar.b(i18, bArrA);
            if (!(bVar instanceof fh4.i)) {
                if (bVar.d(i18)) {
                    bArrB = g.fa().b(bArrB);
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                try {
                    dataOutputStream.writeInt(i16);
                    dataOutputStream.writeInt(i17);
                    dataOutputStream.writeInt(i18);
                    if (bArrB == null || bArrB.length <= 0) {
                        dataOutputStream.writeInt(0);
                    } else {
                        dataOutputStream.writeInt(bArrB.length);
                        dataOutputStream.write(bArrB);
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    m2.j("MicroMsg.Wear.BaseHttpServer", "send data funId=%d length=%d", Integer.valueOf(i18), Integer.valueOf(byteArray.length));
                    if (bVar.e(i18)) {
                        ot4.d.b(new fh4.a(bVar, byteArray), "WearSendResponseTask");
                    } else {
                        g.fa().e(byteArray);
                    }
                } catch (IOException e16) {
                    m2.n("MicroMsg.Wear.BaseHttpServer", e16, "gen response data error connectType=%d, sessionId=%d, funId=%d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
                }
            }
        }
    }

    @Override // gh4.d
    public String b() {
        return "HttpMessageTask";
    }

    public String toString() {
        return String.format("connectType=%d funId=%d sessionId=%d", Integer.valueOf(this.f171430d), Integer.valueOf(this.f171431e), Integer.valueOf(this.f171432f));
    }
}
