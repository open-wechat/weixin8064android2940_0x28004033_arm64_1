package bu0;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.k6;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import nt0.x7;

/* loaded from: classes7.dex */
public class i1 implements k6 {

    /* renamed from: d, reason: collision with root package name */
    public byte[] f17867d = null;

    /* renamed from: e, reason: collision with root package name */
    public final String f17868e;

    /* renamed from: f, reason: collision with root package name */
    public final String f17869f;

    public i1(String str, String str2) {
        this.f17868e = str;
        this.f17869f = str2;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean a() throws IOException {
        String str = this.f17868e;
        if (!x8.K0(str)) {
            String str2 = this.f17869f;
            if (!x8.K0(str2)) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    InputStream inputStreamB = com.tencent.mm.network.n.b(str2, 3000, 5000);
                    if (inputStreamB == null) {
                        return false;
                    }
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i16 = inputStreamB.read(bArr);
                        if (i16 == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i16);
                    }
                    inputStreamB.close();
                    this.f17867d = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    if (x8.M0(this.f17867d)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BrandLogic", "imgBuff null brand:" + str, null);
                        return false;
                    }
                    if (!rg0.j1.b().m()) {
                        return true;
                    }
                    ((com.tencent.mm.modelstat.v0) x7.f314543a).a(this.f17867d.length, 0, 0);
                    h1 h1VarTa = x2.Ta();
                    byte[] bArr2 = this.f17867d;
                    h1VarTa.getClass();
                    try {
                        Bitmap bitmapC = com.tencent.mm.sdk.platformtools.x.C(bArr2);
                        com.tencent.mm.sdk.platformtools.x.z0(bitmapC, 100, Bitmap.CompressFormat.PNG, h1VarTa.a(str + str2), false);
                        h1VarTa.b(str, bitmapC);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandLogic", "update brand icon for  " + str + ", done", null);
                        ((HashMap) h1VarTa.f17853b).remove(str);
                        return true;
                    } catch (Exception e16) {
                        boolean z16 = x8.f182599a;
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BrandLogic", "exception:%s", c4.c(e16));
                        return true;
                    }
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BrandLogic", "exception:%s", c4.c(e17));
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BrandLogic", "get url:" + str2 + " failed.", null);
                    this.f17867d = null;
                }
            }
        }
        return false;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean b() {
        List list = x2.Ta().f17852a;
        try {
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BrandLogic", "exception:%s", c4.c(e16));
        }
        if (((ArrayList) list).size() <= 0) {
            return false;
        }
        s.e.a(((ArrayList) list).get(0));
        throw null;
    }
}
