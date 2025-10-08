package d12;

import b45.h2;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXFileObject;
import com.tencent.mm.opensdk.modelmsg.WXImageObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXMusicObject;
import com.tencent.mm.opensdk.modelmsg.WXMusicVideoObject;
import com.tencent.mm.opensdk.modelmsg.WXTextObject;
import com.tencent.mm.opensdk.modelmsg.WXVideoObject;
import com.tencent.mm.opensdk.modelmsg.WXWebpageObject;
import com.tencent.mm.plugin.fav.ui.a0;
import com.tencent.mm.plugin.favorite.ui.FavOpenApiEntry;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.model.app.d5;
import com.tencent.mm.pluginsdk.model.app.m;
import com.tencent.mm.pluginsdk.model.app.w;
import com.tencent.mm.sdk.platformtools.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.g;
import com.tencent.mm.vfs.w6;
import eo.r0;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import rd5.t0;
import vz1.d2;
import wq4.zk0;

/* loaded from: classes7.dex */
public class c implements g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WXMediaMessage f207452a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FavOpenApiEntry f207453b;

    public c(FavOpenApiEntry favOpenApiEntry, WXMediaMessage wXMediaMessage) {
        this.f207453b = favOpenApiEntry;
        this.f207452a = wXMediaMessage;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) throws NoSuchAlgorithmException {
        Object[] objArr;
        FavOpenApiEntry favOpenApiEntry = this.f207453b;
        if (!z16) {
            favOpenApiEntry.finish();
            d5.c(favOpenApiEntry, d5.a(favOpenApiEntry.getIntent().getExtras(), 0), true, true);
            return;
        }
        int iG = c2.g(favOpenApiEntry.getIntent(), ConstantsAPI.SDK_VERSION, 0);
        m mVarG = w.g(favOpenApiEntry.f95976g);
        WXMediaMessage wXMediaMessage = this.f207452a;
        if (mVarG == null) {
            objArr = null;
        } else {
            String str2 = mVarG.field_appId;
            String str3 = mVarG.field_appName;
            boolean zK = mVarG.k();
            int type = wXMediaMessage.getType();
            try {
                String strB = com.tencent.mm.pluginsdk.ui.tools.a.b(wXMediaMessage);
                String strB2 = r0.b(strB == null ? "" : strB, rv.f32703b);
                String strA = com.tencent.mm.pluginsdk.ui.tools.a.a(wXMediaMessage);
                String strB3 = r0.b(strA == null ? "" : strA, rv.f32703b);
                String str4 = wXMediaMessage.title;
                if (str4 == null) {
                    str4 = "";
                }
                String strB4 = r0.b(str4, rv.f32703b);
                String str5 = wXMediaMessage.description;
                if (str5 == null) {
                    str5 = "";
                }
                String strB5 = r0.b(str5, rv.f32703b);
                m2.j("MicroMsg.ShareReport", iG + "," + str2 + "," + str3 + "," + (zK ? 1 : 0) + "," + type + ",3,1,," + strB4 + "," + strB5 + "," + strB2 + "," + strB3, null);
                g0.INSTANCE.c(16492, Integer.valueOf(iG), str2, str3, Integer.valueOf(zK ? 1 : 0), Integer.valueOf(type), 3, 1, "", strB4, strB5, strB2, "", "", "", strB3);
                objArr = null;
            } catch (UnsupportedEncodingException unused) {
                objArr = null;
                m2.e("MicroMsg.ShareReport", "URLEncoder.encode Error", null);
            }
        }
        if (wXMediaMessage == null) {
            m2.e("MicroMsg.FavOpenApiEntry", "deal fail, WXMediaMessage is null", objArr);
        } else {
            int type2 = wXMediaMessage.getType();
            if (type2 != 76) {
                switch (type2) {
                    case 1:
                        WXTextObject wXTextObject = (WXTextObject) wXMediaMessage.mediaObject;
                        if (!x8.K0(wXTextObject.text)) {
                            d2 d2Var = new d2();
                            d2Var.field_type = 1;
                            favOpenApiEntry.N6(wXMediaMessage, d2Var);
                            d2Var.field_favProto.e(wXTextObject.text);
                            favOpenApiEntry.P6(d2Var, wXMediaMessage);
                            a0.a(d2Var);
                            break;
                        } else {
                            m2.e("MicroMsg.FavOpenApiEntry", "addText null!", null);
                            break;
                        }
                    case 2:
                        WXImageObject wXImageObject = (WXImageObject) wXMediaMessage.mediaObject;
                        if (wXImageObject.imageData != null || w6.k(wXImageObject.imagePath)) {
                            d2 d2Var2 = new d2();
                            d2Var2.field_type = 2;
                            favOpenApiEntry.N6(wXMediaMessage, d2Var2);
                            favOpenApiEntry.P6(d2Var2, wXMediaMessage);
                            d2Var2.field_favProto.f410838f.add(favOpenApiEntry.M6(wXMediaMessage, wXImageObject.imagePath, wXImageObject.imageData, d2Var2.field_type));
                            a0.a(d2Var2);
                            break;
                        }
                        break;
                    case 3:
                        WXMusicObject wXMusicObject = (WXMusicObject) wXMediaMessage.mediaObject;
                        if (!x8.K0(wXMusicObject.musicDataUrl) || !x8.K0(wXMusicObject.musicUrl) || !x8.K0(wXMusicObject.musicLowBandUrl)) {
                            d2 d2Var3 = new d2();
                            d2Var3.field_type = 7;
                            favOpenApiEntry.N6(wXMediaMessage, d2Var3);
                            zk0 zk0Var = new zk0();
                            zk0Var.N0(wXMusicObject.musicUrl);
                            zk0Var.M0(wXMusicObject.musicLowBandUrl);
                            zk0Var.L0(wXMusicObject.musicDataUrl);
                            zk0Var.R0(wXMediaMessage.title);
                            zk0Var.p0(wXMediaMessage.description);
                            favOpenApiEntry.O6(wXMediaMessage, zk0Var, d2Var3.field_type);
                            zk0Var.A0(true);
                            zk0Var.k0(d2Var3.field_type);
                            zk0Var.G0(wXMusicObject.songAlbumUrl);
                            zk0Var.H0(wXMusicObject.songLyric);
                            d2Var3.field_favProto.f410838f.add(zk0Var);
                            favOpenApiEntry.P6(d2Var3, wXMediaMessage);
                            a0.a(d2Var3);
                            break;
                        } else {
                            m2.e("MicroMsg.FavOpenApiEntry", "addMusic, both url null", null);
                            break;
                        }
                        break;
                    case 4:
                        WXVideoObject wXVideoObject = (WXVideoObject) wXMediaMessage.mediaObject;
                        if (!x8.K0(wXVideoObject.videoLowBandUrl) || !x8.K0(wXVideoObject.videoUrl)) {
                            d2 d2Var4 = new d2();
                            d2Var4.field_type = 4;
                            favOpenApiEntry.N6(wXMediaMessage, d2Var4);
                            zk0 zk0Var2 = new zk0();
                            zk0Var2.N0(wXVideoObject.videoUrl);
                            zk0Var2.M0(wXVideoObject.videoLowBandUrl);
                            zk0Var2.R0(wXMediaMessage.title);
                            zk0Var2.p0(wXMediaMessage.description);
                            favOpenApiEntry.O6(wXMediaMessage, zk0Var2, d2Var4.field_type);
                            zk0Var2.A0(true);
                            zk0Var2.k0(d2Var4.field_type);
                            d2Var4.field_favProto.f410838f.add(zk0Var2);
                            favOpenApiEntry.P6(d2Var4, wXMediaMessage);
                            a0.a(d2Var4);
                            break;
                        } else {
                            m2.e("MicroMsg.FavOpenApiEntry", "addVideo, both url null", null);
                            break;
                        }
                    case 5:
                        WXWebpageObject wXWebpageObject = (WXWebpageObject) wXMediaMessage.mediaObject;
                        if (!x8.K0(wXWebpageObject.webpageUrl)) {
                            d2 d2Var5 = new d2();
                            d2Var5.field_sessionId = favOpenApiEntry.getIntent().getStringExtra("reportSessionId");
                            d2Var5.field_type = 5;
                            favOpenApiEntry.N6(wXMediaMessage, d2Var5);
                            favOpenApiEntry.P6(d2Var5, wXMediaMessage);
                            d2Var5.field_favProto.f410836d.f(wXWebpageObject.webpageUrl);
                            if (wXMediaMessage.thumbData != null) {
                                zk0 zk0Var3 = new zk0();
                                zk0Var3.R0(wXMediaMessage.title);
                                zk0Var3.p0(wXMediaMessage.description);
                                favOpenApiEntry.O6(wXMediaMessage, zk0Var3, d2Var5.field_type);
                                zk0Var3.A0(true);
                                zk0Var3.k0(d2Var5.field_type);
                                d2Var5.field_favProto.f410838f.add(zk0Var3);
                            }
                            a0.a(d2Var5);
                            break;
                        } else {
                            m2.e("MicroMsg.FavOpenApiEntry", "addUrl null!", null);
                            break;
                        }
                    case 6:
                        WXFileObject wXFileObject = (WXFileObject) wXMediaMessage.mediaObject;
                        if (wXFileObject.fileData == null && !w6.k(wXFileObject.filePath)) {
                            m2.e("MicroMsg.FavOpenApiEntry", "addFile data null", null);
                            break;
                        } else {
                            d2 d2Var6 = new d2();
                            d2Var6.field_type = 8;
                            favOpenApiEntry.N6(wXMediaMessage, d2Var6);
                            favOpenApiEntry.P6(d2Var6, wXMediaMessage);
                            d2Var6.field_favProto.f410838f.add(favOpenApiEntry.M6(wXMediaMessage, wXFileObject.filePath, wXFileObject.fileData, d2Var6.field_type));
                            a0.a(d2Var6);
                            break;
                        }
                        break;
                    default:
                        m2.e("MicroMsg.FavOpenApiEntry", "unsupport type = " + type2, null);
                        break;
                }
            } else {
                WXMusicVideoObject wXMusicVideoObject = (WXMusicVideoObject) wXMediaMessage.mediaObject;
                if (x8.K0(wXMusicVideoObject.musicUrl) && x8.K0(wXMusicVideoObject.musicDataUrl)) {
                    m2.e("MicroMsg.FavOpenApiEntry", "addMusic, both url null", null);
                } else if (x8.K0(wXMusicVideoObject.hdAlbumThumbFilePath)) {
                    wXMediaMessage.mediaObject = wXMusicVideoObject;
                    favOpenApiEntry.L6(wXMediaMessage, null);
                } else {
                    ((t0) t0.f344539d).h(new h2(wXMusicVideoObject.hdAlbumThumbFilePath, new d(favOpenApiEntry, wXMediaMessage, wXMusicVideoObject)), "MusicVideoShareUploadImage");
                }
            }
            favOpenApiEntry.finish();
        }
        d5.c(favOpenApiEntry, d5.a(favOpenApiEntry.getIntent().getExtras(), 0), true, false);
    }
}
