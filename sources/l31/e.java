package l31;

import android.graphics.Bitmap;
import android.util.Base64;
import bv4.n0;
import com.tencent.mm.ipcinvoker.wx_extension.x;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.LinkedList;
import javax.crypto.Cipher;
import wq4.dy2;
import wq4.ke5;
import wq4.le5;
import wq4.q17;

/* loaded from: classes8.dex */
public class e {

    /* renamed from: a */
    public final q17 f295515a;

    /* renamed from: b */
    public final WeakReference f295516b;

    /* renamed from: c */
    public final q3 f295517c = new q3("canvas_security_guard");

    /* renamed from: d */
    public final PublicKey f295518d;

    public e(q17 q17Var, AppBrandRuntime appBrandRuntime) {
        com.tencent.mm.protobuf.g gVar;
        byte[] bArr;
        this.f295515a = q17Var;
        this.f295516b = new WeakReference(appBrandRuntime);
        if (q17Var == null || (gVar = q17Var.f407929f) == null || (bArr = gVar.f181696a) == null) {
            m2.s("MicroMsg.WAGameCanvasSecurityGuard", "hy: no pubkey retrieved", null);
            this.f295518d = null;
            return;
        }
        try {
            this.f295518d = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(new String(bArr).replace("\n", "").replace("-----BEGIN PUBLIC KEY-----", "").replace("-----END PUBLIC KEY-----", ""), 0)));
        } catch (Throwable th6) {
            m2.n("MicroMsg.WAGameCanvasSecurityGuard", th6, "hy: can not retrieve rsa key!", new Object[0]);
            this.f295518d = null;
        }
        String str = this.f295515a.f407928e;
    }

    public static void a(e eVar, String str, Bitmap bitmap) {
        byte[] byteArray;
        q17 q17Var = eVar.f295515a;
        int i16 = q17Var.f407931h;
        int i17 = q17Var.f407932i;
        m2.j("MicroMsg.WAGameCanvasSecurityGuard", "hy: server sample: %d, %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 <= 0 || i17 <= 0 || i17 > 100 || i16 > 100) {
            byteArray = null;
        } else {
            float f16 = i16 / 100.0f;
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * f16), (int) (bitmap.getHeight() * f16), false);
            if (bitmapCreateScaledBitmap == null) {
                m2.s("MicroMsg.WAGameCanvasSecurityGuard", "hy: scaled is null!", null);
                byteArray = null;
            } else {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, i17, byteArrayOutputStream);
                byteArray = byteArrayOutputStream.toByteArray();
                x8.v1(byteArrayOutputStream);
            }
        }
        if (byteArray == null) {
            m2.s("MicroMsg.WAGameCanvasSecurityGuard", "hy: compress failed!", null);
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(117);
        try {
            try {
                byte[] bArr = new byte[117];
                int length = (byteArray.length / 117) + 1;
                for (int i18 = 0; i18 < length; i18++) {
                    int i19 = i18 * 117;
                    System.arraycopy(byteArray, i19, bArr, 0, Math.min(117, byteArray.length - i19));
                    PublicKey publicKey = eVar.f295518d;
                    Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                    cipher.init(1, publicKey);
                    byteArrayOutputStream2.write(cipher.doFinal(bArr));
                }
                eVar.f(str, byteArrayOutputStream2.toByteArray());
            } catch (Exception e16) {
                m2.n("MicroMsg.WAGameCanvasSecurityGuard", e16, "hy: enc failed!", new Object[0]);
            }
            x8.v1(byteArrayOutputStream2);
        } catch (Throwable th6) {
            x8.v1(byteArrayOutputStream2);
            throw th6;
        }
    }

    public final h7 b() {
        WeakReference weakReference = this.f295516b;
        if (weakReference.get() != null && ((AppBrandRuntime) weakReference.get()).d0() != null && ((AppBrandRuntime) weakReference.get()).d0().getCurrentPage() != null && (((AppBrandRuntime) weakReference.get()).d0().getCurrentPage().getCurrentPageView() instanceof h7)) {
            return (h7) ((AppBrandRuntime) weakReference.get()).d0().getCurrentPage().getCurrentPageView();
        }
        m2.s("MicroMsg.WAGameCanvasSecurityGuard", "hy: runtime released", null);
        return null;
    }

    public final jd.g c() {
        if (b() != null) {
            return (jd.g) b().P0(jd.g.class);
        }
        m2.s("MicroMsg.WAGameCanvasSecurityGuard", "hy: GamePageLogicExt not found", null);
        return null;
    }

    public final boolean d() {
        return (c() == null || ((jd.o) c()).f279266g == null || ((jd.o) c()).f279266g.getMagicBrush().d()) ? false : true;
    }

    public void e() {
        q17 q17Var = this.f295515a;
        if (q17Var == null || c() == null || x8.K0(q17Var.f407928e) || !q17Var.f407927d || this.f295518d == null) {
            m2.s("MicroMsg.WAGameCanvasSecurityGuard", "hy: should not do make canvas bitmap!", null);
            return;
        }
        if (d()) {
            jd.o oVar = (jd.o) c();
            oVar.getClass();
            m2.j("Luggage.Game.WAGamePageViewRenderer", "hy: markBeforeStartToBackground", null);
            if (oVar.f279279w.getParent() != null) {
                m2.j("Luggage.Game.WAGamePageViewRenderer", "markBeforeStartToBackground wva \u6a21\u5f0f\u4e0b\u6682\u4e0d\u8fdb\u884c\u5b89\u5168\u6821\u9a8c", null);
                return;
            }
            try {
                oVar.L();
                oVar.f279272p = oVar.f279266g.getMagicBrush().f30030n.d();
            } catch (Exception e16) {
                m2.n("Luggage.Game.WAGamePageViewRenderer", e16, "hy: captureDefaultWindow error!", new Object[0]);
            }
        }
    }

    public final void f(String str, byte[] bArr) throws NoSuchAlgorithmException {
        String str2;
        if (bArr.length > 204800) {
            m2.s("MicroMsg.WAGameCanvasSecurityGuard", "triggerUploadWithData exceed max limit upload size: %d, max: %d", Integer.valueOf(bArr.length), 204800);
            str2 = "data exceed max limit:204800,Current datalength:" + bArr.length;
            bArr = new byte[0];
        } else {
            str2 = "";
        }
        if (this.f295516b.get() == null) {
            m2.s("MicroMsg.WAGameCanvasSecurityGuard", "hy: runtime released when triggerUploadWithData", null);
            return;
        }
        String str3 = ((AppBrandRuntime) this.f295516b.get()).f70470m;
        int i16 = ((AppBrandRuntime) this.f295516b.get()).i0().f258277r.pkgVersion;
        int i17 = ((AppBrandRuntime) this.f295516b.get()).i0().f258277r.f71036d;
        String strG = rj.k.g(bArr);
        x xVar = (x) n0.c(x.class);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ke5();
        lVar.f66575b = new le5();
        lVar.f66577d = 12630;
        lVar.f66576c = "/cgi-bin/mmgame-bin/reportserverdata";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        ke5 ke5Var = (ke5) oVarA.f66620a.f66594a;
        ke5Var.f403076d = new LinkedList();
        dy2 dy2Var = new dy2();
        dy2Var.f397751d = str3;
        dy2Var.f397753f = i17;
        dy2Var.f397752e = i16;
        dy2Var.f397756i = str;
        dy2Var.f397755h = strG;
        dy2Var.f397754g = com.tencent.mm.protobuf.g.b(bArr);
        dy2Var.f397757m = str2;
        ke5Var.f403076d.add(dy2Var);
        ((z30.i) xVar).aa(oVarA, new d(this));
    }
}
