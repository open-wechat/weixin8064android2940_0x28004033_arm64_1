package tq4;

import com.tencent.mm.jni.utils.UtilsJni;
import io.flutter.embedding.android.KeyboardMap;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import wq4.u95;

/* loaded from: classes8.dex */
public class ai extends pg implements ng {

    /* renamed from: a, reason: collision with root package name */
    public String f366571a = "";

    /* renamed from: b, reason: collision with root package name */
    public int f366572b = 0;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f366573c = new byte[0];

    @Override // tq4.ng
    public int fromProtoBuf(byte[] bArr) throws IOException {
        if (bArr == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMTypingSend", "parse tail failed, empty buf", null);
        } else {
            try {
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMTypingSend", "parseTailFields funId:%s", Integer.valueOf(dataInputStream.readInt()));
                int i16 = dataInputStream.readShort();
                if (i16 < 0) {
                    throw new IOException("content empty");
                }
                byte[] bArr2 = new byte[i16];
                this.f366573c = bArr2;
                dataInputStream.readFully(bArr2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMTypingSend", "content len=" + this.f366573c.length, null);
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMTypingSend", "direct parse all failed, err=" + e16.getMessage(), null);
            }
        }
        rg0.j1.i();
        long jH = rg0.j1.b().h() & KeyboardMap.kValueMask;
        rg0.j1.i();
        byte[] bArrAesGcmDecrypt = UtilsJni.AesGcmDecrypt(UtilsJni.HKDF(String.valueOf(jH).getBytes(), rg0.j1.n().c(1), "TYPING_MSG", 32), this.f366573c);
        if (bArrAesGcmDecrypt == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMTypingSend", "parse content failed, empty buf", null);
            return -1;
        }
        u95 u95Var = new u95();
        u95Var.parseFrom(bArrAesGcmDecrypt);
        String strI = u95Var.f411434f.i();
        this.f366571a = strI;
        int i17 = u95Var.f411433e;
        this.f366572b = i17;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMTypingSend", "fromProtoBuf sender:%s, status:%s", strI, Integer.valueOf(i17));
        return 0;
    }

    @Override // tq4.pg
    public int getCmdId() {
        return 1000000637;
    }

    @Override // tq4.pg, tq4.ng
    public boolean isRawData() {
        return true;
    }
}
