package j43;

import android.graphics.Bitmap;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.masssend.ui.MassSendMsgUI;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.IOException;

/* loaded from: classes7.dex */
public class t1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f276763d;

    /* renamed from: e */
    public final /* synthetic */ String f276764e;

    /* renamed from: f */
    public final /* synthetic */ int f276765f;

    /* renamed from: g */
    public final /* synthetic */ u1 f276766g;

    public t1(u1 u1Var, String str, String str2, int i16) {
        this.f276766g = u1Var;
        this.f276763d = str;
        this.f276764e = str2;
        this.f276765f = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        int i16;
        int i17;
        int i18;
        MassSendMsgUI massSendMsgUI = this.f276766g.f276781a;
        String str = this.f276764e;
        int i19 = MassSendMsgUI.f139763w;
        massSendMsgUI.getClass();
        boolean zO = w4.o(massSendMsgUI);
        int iShouldRemuxingVFS = SightVideoJNI.shouldRemuxingVFS(str, com.tencent.mm.plugin.appbrand.jsapi.appdownload.q1.CTRL_INDEX, 500, zO ? 10485760 : 26214400, zO ? 60000.0d : 300000.0d, 1000000);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MassSendMsgUI", "check remuxing, ret %d", Integer.valueOf(iShouldRemuxingVFS));
        boolean z16 = false;
        String str2 = this.f276763d;
        if (iShouldRemuxingVFS == 0) {
            String strCb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, v55.w.f378991s, str2, true);
            fo.d dVar = new fo.d();
            dVar.setDataSource(str);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MassSendMsgUI", "start remux, targetPath: %s", strCb);
            int iO = x8.O(dVar.extractMetadata(18), 0);
            int iO2 = x8.O(dVar.extractMetadata(19), 0);
            VideoTransPara videoTransPara = new VideoTransPara();
            PInt pInt = new PInt();
            PInt pInt2 = new PInt();
            PInt pInt3 = new PInt();
            PInt pInt4 = new PInt();
            PInt pInt5 = new PInt();
            ((n90.e) ((com.tencent.mm.feature.sight.api.o) bv4.n0.c(com.tencent.mm.feature.sight.api.o.class))).getClass();
            com.tencent.mm.plugin.sight.base.e.e(str, pInt, pInt2, pInt3, pInt4, pInt5);
            videoTransPara.f66757h = pInt.value / 1000;
            videoTransPara.f66753d = pInt2.value;
            videoTransPara.f66754e = pInt3.value;
            videoTransPara.f66755f = pInt4.value;
            videoTransPara.f66756g = pInt5.value;
            VideoTransPara videoTransParaFa = mu0.r.Ka().Fa(videoTransPara, null);
            int i26 = com.tencent.mm.plugin.sight.base.d.f152656c;
            if (videoTransParaFa == null) {
                int i27 = iO;
                int i28 = iO2;
                for (int i29 = 0; i29 < 3; i29++) {
                    if (i27 % 2 != 0) {
                        i27--;
                    }
                    if (i28 % 2 != 0) {
                        i28--;
                    }
                    if ((i27 >= i28 && (i27 <= 640 || i28 <= 480)) || (i27 <= i28 && (i27 <= 480 || i28 <= 640))) {
                        iO = i27;
                        iO2 = i28;
                        break;
                    } else {
                        i27 /= 2;
                        i28 /= 2;
                    }
                }
                i16 = i26;
                i18 = iO2;
                i17 = iO;
            } else {
                int i36 = videoTransParaFa.f66753d;
                int i37 = videoTransParaFa.f66754e;
                i16 = videoTransParaFa.f66756g;
                i17 = i36;
                i18 = i37;
            }
            try {
                dVar.release();
            } catch (IOException unused) {
            }
            int iRemuxingVFS = SightVideoJNI.remuxingVFS(str, strCb, i17, i18, i16, com.tencent.mm.plugin.sight.base.d.f152655b, 8, 2, 25.0f, com.tencent.mm.plugin.sight.base.d.f152657d, null, 0, false, 0, 51);
            if (iRemuxingVFS < 0) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MassSendMsgUI", "remuxing video error", null);
                z16 = false;
            } else {
                massSendMsgUI.P6(true, strCb);
                String strLb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(null, str2, false);
                if (!w6.k(strLb)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MassSendMsgUI", "thumb not exist create one, thumbPath: %s", strLb);
                    try {
                        Bitmap bitmapZ = com.tencent.mm.sdk.platformtools.x.z(strCb, 1, -1);
                        if (bitmapZ != null) {
                            com.tencent.mm.sdk.platformtools.x.z0(bitmapZ, 60, Bitmap.CompressFormat.JPEG, strLb, true);
                        }
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MassSendMsgUI", e16, "", new Object[0]);
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MassSendMsgUI", "create thumb error: %s", e16.getMessage());
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MassSendMsgUI", "do remux, targetPath: %s, outputWidth: %s, outputHeight: %s, retDuration: %s", strCb, Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(iRemuxingVFS));
                z16 = true;
            }
        } else if (iShouldRemuxingVFS == 1 || iShouldRemuxingVFS == 2 || iShouldRemuxingVFS == 3 || iShouldRemuxingVFS == 4 || iShouldRemuxingVFS == 5) {
            massSendMsgUI.P6(true, ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, v55.w.f378991s, str2, false));
            z16 = true;
        }
        if (z16) {
            x3.h(new r1(this));
        } else {
            x3.h(new s1(this));
        }
    }
}
