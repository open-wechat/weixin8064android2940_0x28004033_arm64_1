package tv0;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.autogen.events.SnsGetVideoThumbEvent;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXGameVideoFileObject;
import com.tencent.mm.opensdk.modelmsg.WXImageObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXMiniProgramObject;
import com.tencent.mm.opensdk.modelmsg.WXMusicObject;
import com.tencent.mm.opensdk.modelmsg.WXMusicVideoObject;
import com.tencent.mm.opensdk.modelmsg.WXNativeGamePageObject;
import com.tencent.mm.opensdk.modelmsg.WXTextObject;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import com.tencent.mm.opensdk.modelmsg.WXVideoObject;
import com.tencent.mm.opensdk.modelmsg.WXWebpageObject;
import com.tencent.mm.plugin.gamesharecard.LiteAppBizDataInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import cw3.a0;
import iw1.c0;
import iw1.e0;
import java.util.Set;
import nt0.n8;
import pq3.p2;

/* loaded from: classes7.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static Set f367118a;

    public static int a(int i16) {
        int i17 = 1;
        if (i16 != 1) {
            i17 = 2;
            if (i16 != 2) {
                i17 = 3;
                if (i16 != 3) {
                    i17 = 4;
                    if (i16 != 4) {
                        if (i16 != 38) {
                            return i16 != 76 ? -1 : 5;
                        }
                        return 6;
                    }
                }
            }
        }
        return i17;
    }

    public static Intent b(int i16, WXMediaMessage wXMediaMessage, String str, String str2, String str3, boolean z16, Bundle bundle) {
        String string;
        String str4 = wXMediaMessage.description;
        WXMediaMessage.IMediaObject iMediaObject = wXMediaMessage.mediaObject;
        int iType = iMediaObject.type();
        char c16 = 3;
        int iA = a(3);
        if (iType == 36) {
            c16 = 0;
        } else if (iType == 76) {
            c16 = '*';
        } else if (iType == 101) {
            c16 = 'e';
        } else if (iType != 38 && iType != 39) {
            switch (iType) {
                case 1:
                    c16 = 2;
                    break;
                case 2:
                    c16 = 1;
                    break;
                case 3:
                    c16 = 4;
                    break;
                case 4:
                    c16 = 5;
                    break;
                case 5:
                case 6:
                case 7:
                    break;
                default:
                    c16 = '\uffff';
                    break;
            }
        } else {
            c16 = 15;
        }
        Intent intent = new Intent();
        intent.putExtra("KThrid_app", true);
        iMediaObject.type();
        intent.putExtra("Ksnsupload_appid", str2);
        intent.putExtra("Ksnsupload_appname", str3);
        intent.putExtra("Ksnsupload_open_sdk_version", i16);
        intent.putExtra("KSnsAction", true);
        intent.putExtra("need_result", true);
        intent.putExtra("Ksnsupload_app_is_game", z16);
        Bundle bundle2 = new Bundle();
        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.message = wXMediaMessage;
        req.toBundle(bundle2);
        intent.putExtra("Ksnsupload_timeline", bundle2);
        if (c16 == '\uffff') {
            return null;
        }
        int iType2 = iMediaObject.type();
        string = "";
        if (iType2 == 36) {
            WXMiniProgramObject wXMiniProgramObject = (WXMiniProgramObject) req.message.mediaObject;
            intent.putExtra("Ksnsupload_link", wXMiniProgramObject.webpageUrl);
            intent.putExtra("Ksnsupload_contentattribute", 0);
            intent.putExtra("ksnsis_appbrand", true);
            intent.putExtra("Ksnsupload_source", 5);
            intent.putExtra("Ksnsupload_type", 1);
            intent.putExtra("KsnsUpload_BrandUsername", wXMiniProgramObject.userName);
            intent.putExtra("KsnsUpload_BrandPath", wXMiniProgramObject.path);
            intent.putExtra("KsnsUpload_BrandVersionType", wXMiniProgramObject.miniprogramType);
            String str5 = wXMediaMessage.title;
            boolean z17 = x8.f182599a;
            intent.putExtra("Ksnsupload_title", str5 != null ? str5 : "");
            intent.putExtra("Ksnsupload_imgbuf", wXMediaMessage.thumbData);
            return intent;
        }
        if (iType2 == 76) {
            String str6 = ((WXMusicVideoObject) iMediaObject).musicUrl;
            boolean z18 = x8.f182599a;
            if (str6 == null) {
                str6 = "";
            }
            if (a(76) == -1) {
                return null;
            }
            intent.putExtra("Ksnsupload_link", str6);
            intent.putExtra("Ksnsupload_title", "");
            intent.putExtra("Ksnsupload_type", 25);
            intent.putExtra("ksnsis_music", true);
            if (bundle != null) {
                intent.putExtra("music_mv_cover_url", bundle.getString("music_mv_cover_url", ""));
            }
            return intent;
        }
        if (iType2 == 101) {
            WXNativeGamePageObject wXNativeGamePageObject = (WXNativeGamePageObject) iMediaObject;
            String string2 = bundle.getString("kWXEntryActivity_bundle_game_share_card_msgid");
            LiteAppBizDataInfo liteAppBizDataInfo = (LiteAppBizDataInfo) bundle.getParcelable("kWXEntryActivity_bundle_game_share_card_liteapp");
            if (liteAppBizDataInfo == null) {
                m2.e("MicroMsg.ShareSnsImpl", "johnjh sns gamepageobject or liteappbizdatainfo is null", null);
                return null;
            }
            String str7 = wXMediaMessage.title;
            boolean z19 = x8.f182599a;
            intent.putExtra("Ksnsupload_title", str7 != null ? str7 : "");
            intent.putExtra("Ksnsupload_imgbuf", wXMediaMessage.thumbData);
            intent.putExtra("Ksnsupload_type", 34);
            intent.putExtra("ksnsis_gamesharecard", true);
            if (wXNativeGamePageObject.isVideo) {
                intent.putExtra("ksnsUpload_gameShareIsVideo", 1);
            } else {
                intent.putExtra("ksnsUpload_gameShareIsVideo", 0);
            }
            intent.putExtra("ksnsUpload_gameShareData", wXNativeGamePageObject.shareData);
            intent.putExtra("ksnsUpload_gameShareDuration", wXNativeGamePageObject.videoDuration);
            intent.putExtra("ksnsUpload_gameShareId", string2);
            intent.putExtra("KsnsUpload_LiteAppId", liteAppBizDataInfo.f133650d);
            intent.putExtra("KsnsUpload_LiteAppPath", liteAppBizDataInfo.f133651e);
            intent.putExtra("KsnsUpload_LiteAppQuery", liteAppBizDataInfo.f133652f);
            intent.putExtra("ksnsUpload_gameShareLiteAppBizData", liteAppBizDataInfo.f133653g);
            intent.putExtra("ksnsUpload_gameShareLiteAppPriority", liteAppBizDataInfo.f133655i);
            return intent;
        }
        if (iType2 == 38) {
            intent.putExtra("KBlockAdd", true);
            intent.putExtra("Ksnsupload_type", 14);
            String str8 = ((WXVideoFileObject) iMediaObject).filePath;
            String strQ = w6.q(str8);
            if (x8.K0("") || !w6.k("")) {
                StringBuilder sb6 = new StringBuilder();
                n8.b();
                sb6.append(((p2) ((a0) n0.c(a0.class))).da());
                sb6.append(strQ);
                string = sb6.toString();
                try {
                    SnsGetVideoThumbEvent snsGetVideoThumbEvent = new SnsGetVideoThumbEvent();
                    snsGetVideoThumbEvent.f52154g.f214298a = str8;
                    snsGetVideoThumbEvent.e();
                    Bitmap bitmap = (Bitmap) snsGetVideoThumbEvent.f52155h.f214410a;
                    if (bitmap == null) {
                        m2.e("MicroMsg.ShareSnsImpl", "thumb null , videoPath %s ", str8);
                        return null;
                    }
                    m2.j("MicroMsg.ShareSnsImpl", "getBitmap1 %d %d", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()));
                    com.tencent.mm.sdk.platformtools.x.z0(bitmap, 80, Bitmap.CompressFormat.JPEG, string, true);
                    BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(string);
                    m2.j("MicroMsg.ShareSnsImpl", "getBitmap2 %d %d", Integer.valueOf(optionsJ0.outWidth), Integer.valueOf(optionsJ0.outHeight));
                } catch (Exception e16) {
                    m2.e("MicroMsg.ShareSnsImpl", "savebitmap error %s", e16.getMessage());
                }
            }
            intent.putExtra("KSightPath", str8);
            intent.putExtra("KSightThumbPath", string);
            intent.putExtra("sight_md5", strQ);
            if (((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_sns_open_timeline_after_thirdapp_post_video, true)) {
                intent.putExtra("K_go_to_SnsTimeLineUI", true);
            }
            return intent;
        }
        if (iType2 == 39) {
            WXGameVideoFileObject wXGameVideoFileObject = (WXGameVideoFileObject) iMediaObject;
            intent.putExtra("KBlockAdd", true);
            intent.putExtra("Ksnsupload_type", 14);
            String str9 = wXGameVideoFileObject.filePath;
            String str10 = wXGameVideoFileObject.videoUrl;
            String str11 = wXGameVideoFileObject.thumbUrl;
            m2.j("MicroMsg.ShareSnsImpl", "videoPath %s,thumbPath %s,cdnUrl %s,cdnThumbUrl %s", str9, "", str10, str11);
            String strQ2 = w6.q(str9);
            if (x8.K0("") || !w6.k("")) {
                StringBuilder sb7 = new StringBuilder();
                n8.b();
                sb7.append(((p2) ((a0) n0.c(a0.class))).da());
                sb7.append(strQ2);
                string = sb7.toString();
                try {
                    SnsGetVideoThumbEvent snsGetVideoThumbEvent2 = new SnsGetVideoThumbEvent();
                    snsGetVideoThumbEvent2.f52154g.f214298a = str9;
                    snsGetVideoThumbEvent2.e();
                    Bitmap bitmap2 = (Bitmap) snsGetVideoThumbEvent2.f52155h.f214410a;
                    if (bitmap2 == null) {
                        m2.e("MicroMsg.ShareSnsImpl", "thumb null , videoPath %s ", str9);
                        return null;
                    }
                    m2.j("MicroMsg.ShareSnsImpl", "getBitmap1 %d %d", Integer.valueOf(bitmap2.getWidth()), Integer.valueOf(bitmap2.getHeight()));
                    com.tencent.mm.sdk.platformtools.x.z0(bitmap2, 80, Bitmap.CompressFormat.JPEG, string, true);
                    BitmapFactory.Options optionsJ02 = com.tencent.mm.sdk.platformtools.x.j0(string);
                    m2.j("MicroMsg.ShareSnsImpl", "getBitmap2 %d %d", Integer.valueOf(optionsJ02.outWidth), Integer.valueOf(optionsJ02.outHeight));
                } catch (Exception e17) {
                    m2.e("MicroMsg.ShareSnsImpl", "savebitmap error %s", e17.getMessage());
                }
            }
            intent.putExtra("KSightPath", str9);
            intent.putExtra("KSightThumbPath", string);
            intent.putExtra("sight_md5", strQ2);
            intent.putExtra("KSightCdnUrl", str10);
            intent.putExtra("KSightCdnThumbUrl", str11);
            return intent;
        }
        switch (iType2) {
            case 1:
                intent.putExtra("Kdescription", ((WXTextObject) iMediaObject).text);
                intent.putExtra("Ksnsupload_type", 8);
                break;
            case 2:
                intent.putExtra("KBlockAdd", true);
                intent.putExtra("Ksnsupload_type", 0);
                intent.putExtra("sns_kemdia_path", ((WXImageObject) iMediaObject).imagePath);
                break;
            case 3:
                WXMusicObject wXMusicObject = (WXMusicObject) iMediaObject;
                String str12 = !x8.K0(wXMusicObject.musicUrl) ? wXMusicObject.musicUrl : wXMusicObject.musicLowBandUrl;
                if (str12 == null) {
                    str12 = "";
                }
                if (iA != -1) {
                    intent.putExtra("Ksnsupload_link", str12);
                    intent.putExtra("Ksnsupload_title", "");
                    intent.putExtra("Ksnsupload_type", 2);
                    intent.putExtra("ksnsis_music", true);
                    break;
                }
                break;
            case 4:
                WXVideoObject wXVideoObject = (WXVideoObject) iMediaObject;
                String str13 = !x8.K0(wXVideoObject.videoUrl) ? wXVideoObject.videoUrl : wXVideoObject.videoLowBandUrl;
                if (str13 == null) {
                    str13 = "";
                }
                if (iA != -1) {
                    intent.putExtra("Ksnsupload_link", str13);
                    intent.putExtra("Ksnsupload_title", "");
                    intent.putExtra("Ksnsupload_type", 1);
                    intent.putExtra("ksnsis_video", true);
                    break;
                }
                break;
            case 5:
                intent.putExtra("Ksnsupload_link", ((WXWebpageObject) iMediaObject).webpageUrl);
                String str14 = wXMediaMessage.title;
                boolean z26 = x8.f182599a;
                intent.putExtra("Ksnsupload_title", str14 != null ? str14 : "");
                intent.putExtra("Ksnsupload_imgbuf", wXMediaMessage.thumbData);
                intent.putExtra("Ksnsupload_type", 1);
                break;
            case 6:
                m2.e("MicroMsg.ShareSnsImpl", "file is not support!", null);
                break;
            case 7:
                break;
            default:
                m2.e("MicroMsg.ShareSnsImpl", "none type not support!", null);
                break;
        }
        return null;
    }
}
