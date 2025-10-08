package uv2;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.game.commlib.util.m;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.c9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import rj.k;
import vt2.k1;
import wv.l;
import xv.z;

/* loaded from: classes9.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final k1 f376261a;

    /* renamed from: b, reason: collision with root package name */
    public final int f376262b;

    /* renamed from: c, reason: collision with root package name */
    public a f376263c;

    /* renamed from: d, reason: collision with root package name */
    public String f376264d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f376265e;

    public i(k1 videoFile, int i16) {
        o.g(videoFile, "videoFile");
        this.f376261a = videoFile;
        this.f376262b = i16;
    }

    public final void a() {
        m2.j("MiniGameVideoShareProcessor", "gamelog.share , share video , user cancel", null);
        String str = this.f376264d;
        if (str != null) {
            ((l) ((z) n0.c(z.class))).ma(str);
        }
        this.f376265e = true;
        a aVar = this.f376263c;
        if (aVar != null) {
            aVar.onCancel();
        }
        this.f376263c = null;
    }

    public final void b(Context context, a aVar) throws ClassNotFoundException {
        b bVar;
        a aVar2;
        o.g(context, "context");
        this.f376263c = aVar;
        k1 k1Var = this.f376261a;
        String absFilePath = k1Var.f386086c;
        o.f(absFilePath, "absFilePath");
        HashMap map = c.f376241a;
        if (map != null) {
            r6 r6Var = new r6(z7.a(absFilePath));
            char[] cArr = z2.f182641a;
            bVar = (b) map.get(k.a(r6Var));
        } else {
            bVar = null;
        }
        if (bVar != null) {
            String str = bVar.f376239b;
            if (!(str == null || str.length() == 0)) {
                String str2 = bVar.f376240c;
                if (!(str2 == null || str2.length() == 0)) {
                    int i16 = this.f376262b;
                    if (i16 == 1) {
                        c(context, str, str2);
                        return;
                    }
                    if (i16 == 2) {
                        d(context, str, str2);
                        return;
                    } else {
                        if (i16 == 3 && (aVar2 = this.f376263c) != null) {
                            aVar2.b(str, str2);
                            return;
                        }
                        return;
                    }
                }
            }
        }
        String str3 = (m.b(com.tencent.mm.plugin.game.commlib.util.l.ONE_MONTH) + "haowan/") + "vsg_thumb_" + System.currentTimeMillis() + ResourcesUtils.JPG;
        if (!Boolean.valueOf(x.z0(ThumbnailUtils.createVideoThumbnail(k1Var.f386086c, 1), 50, Bitmap.CompressFormat.JPEG, str3, true)).booleanValue()) {
            a aVar3 = this.f376263c;
            if (aVar3 != null) {
                aVar3.a("thumbPic create error");
                return;
            }
            return;
        }
        String str4 = k1Var.f386086c;
        h hVar = new h(this, context);
        String str5 = z2.a(k1Var.f386086c) + System.currentTimeMillis();
        this.f376264d = str5;
        dm.l lVar = new dm.l();
        lVar.field_fileType = CdnLogic.kMediaTypeAppVideo;
        String str6 = k1Var.f386086c;
        lVar.field_fullpath = str6;
        lVar.field_appType = com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX;
        lVar.field_mediaId = str5;
        lVar.field_totalLen = w6.l(str6);
        lVar.field_priority = 3;
        lVar.f214949f = hVar;
        lVar.f214948e = true;
        lVar.field_needStorage = true;
        lVar.field_bzScene = 2;
        lVar.field_thumbpath = str3;
        ((l) ((z) n0.c(z.class))).fa(lVar);
    }

    public final void c(Context context, String str, String str2) {
        if (!(context instanceof MMFragmentActivity)) {
            a aVar = this.f376263c;
            if (aVar != null) {
                aVar.a("shareToFriend context need MMFragmentActivity");
                return;
            }
            return;
        }
        MMFragmentActivity mMFragmentActivity = (MMFragmentActivity) context;
        a aVar2 = this.f376263c;
        if (aVar2 != null) {
            aVar2.c();
        }
        HashMap map = new HashMap();
        map.put("url", str);
        map.put("img_url", str2);
        k1 k1Var = this.f376261a;
        String str3 = k1Var.f386088e;
        if (str3 == null) {
            str3 = "";
        }
        map.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, str3);
        String str4 = k1Var.f386089f;
        map.put("desc", str4 != null ? str4 : "");
        Intent intent = new Intent();
        intent.putExtra("Select_Conv_Type", 3);
        intent.putExtra("scene_from", 2);
        intent.putExtra("mutil_select_is_ret", true);
        intent.putExtra("webview_params", map);
        intent.putExtra("Retr_Msg_Type", 2);
        c9.a(str2);
        oq4.l.x(mMFragmentActivity, ".ui.transmit.SelectConversationUI", intent, 1001, new f(this, str2, mMFragmentActivity, str, map));
    }

    public final void d(Context context, String str, String str2) throws ClassNotFoundException {
        a aVar = this.f376263c;
        if (aVar != null) {
            aVar.c();
        }
        Intent intent = new Intent();
        intent.putExtra("Ksnsupload_link", str);
        String str3 = this.f376261a.f386088e;
        if (str3 == null) {
            str3 = "";
        }
        intent.putExtra("Ksnsupload_title", str3);
        intent.putExtra("Ksnsupload_imgurl", str2);
        intent.putExtra("ShareUrlOriginal", str);
        intent.putExtra("need_result", true);
        intent.putExtra("Ksnsupload_type", 1);
        if (!(context instanceof MMFragmentActivity)) {
            oq4.l.k(context, "sns", ".ui.SnsUploadUI", intent, false);
        } else {
            ((MMFragmentActivity) context).setMMOnFragmentActivityResult(new g(this, context));
            oq4.l.o(context, "sns", ".ui.SnsUploadUI", intent, 1002, false);
        }
    }
}
