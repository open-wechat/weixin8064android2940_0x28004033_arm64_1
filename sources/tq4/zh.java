package tq4;

import com.tencent.mm.jni.utils.UtilsJni;
import io.flutter.embedding.android.KeyboardMap;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* loaded from: classes8.dex */
public class zh extends og implements mg {

    /* renamed from: a, reason: collision with root package name */
    public byte[] f366708a;

    /* renamed from: b, reason: collision with root package name */
    public final String f366709b = "MicroMsg.MMTypingSend";

    @Override // tq4.og
    public int getCmdId() {
        return 636;
    }

    @Override // tq4.mg
    public int getFuncId() {
        return 100017;
    }

    @Override // tq4.og, tq4.mg
    public boolean isRawData() {
        return true;
    }

    @Override // tq4.mg
    public byte[] toProtoBuf() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            long uin = getUin() & KeyboardMap.kValueMask;
            rg0.j1.i();
            byte[] bArrAesGcmEncrypt = UtilsJni.AesGcmEncrypt(UtilsJni.HKDF(String.valueOf(uin).getBytes(), rg0.j1.n().c(1), "TYPING_MSG", 32), this.f366708a);
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(100017);
            dataOutputStream.writeShort(bArrAesGcmEncrypt.length);
            dataOutputStream.write(bArrAesGcmEncrypt);
            dataOutputStream.close();
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f366709b, "direct merge tail failed, err=" + e16.getMessage(), null);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        int length = byteArray.length;
        return byteArray;
    }
}
