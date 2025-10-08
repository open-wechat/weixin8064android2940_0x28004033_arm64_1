package s54;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import d30.m0;
import d30.z;
import iw1.d0;
import iw1.e0;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import p64.z0;
import s44.r1;
import wk5.n0;

/* loaded from: classes7.dex */
public final class u {

    /* renamed from: a */
    public static final u f352096a = new u();

    /* renamed from: b */
    public static final Map f352097b = new LinkedHashMap();

    public static /* synthetic */ void c(u uVar, Context context, ImageView imageView, String str, b64.f fVar, String str2, String str3, a aVar, int i16, boolean z16, int i17, Object obj) {
        uVar.b(context, imageView, str, fVar, str2, str3, (i17 & 64) != 0 ? null : aVar, i16, (i17 & 256) != 0 ? true : z16);
    }

    public static void i(u uVar, ImageView imageView, Bitmap bitmap, boolean z16, Context context, float f16, String str, int i16, Object obj) {
        if ((i16 & 16) != 0) {
            f16 = 1.5f;
        }
        float f17 = f16;
        if ((i16 & 32) != 0) {
            str = "";
        }
        String str2 = str;
        uVar.getClass();
        imageView.hashCode();
        Objects.toString(bitmap);
        Objects.toString(context);
        if (bitmap == null) {
            return;
        }
        imageView.post(new r(str2, imageView, z16, bitmap, f17));
    }

    public final String a(ImageView iv5, b64.f info) {
        kotlin.jvm.internal.o.g(iv5, "iv");
        kotlin.jvm.internal.o.g(info, "info");
        Object tag = iv5.getTag(R.id.rrh);
        String str = tag instanceof String ? (String) tag : null;
        String strF = f(info);
        if ((str == null || n0.K(str)) || !kotlin.jvm.internal.o.b(str, strF)) {
            m2.j("MicroMsg.TextStatus.StatusImgHandler", "setHeaderView: img old oldIvBindInfo=" + str + ", newIvBindInfo=" + strF + ", iv = " + iv5.hashCode(), null);
            iv5.setImageBitmap(null);
        }
        f352097b.put(String.valueOf(iv5.hashCode()), strF);
        return strF;
    }

    public final void b(Context context, ImageView iv5, String username, b64.f info, String str, String filePath, a aVar, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(iv5, "iv");
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(filePath, "filePath");
        m2.j("MicroMsg.TextStatus.StatusImgHandler", "downloadImgAndSet called with: context = " + context + ", iv = " + iv5.hashCode() + ", statusId = " + info.field_StatusID + ", username = " + username + ", imgUrl = " + str + ", filePath = " + filePath + ", listener = " + aVar + ", infoHash = " + i16 + ", needSetDefWhenDownload = " + z16, null);
        WeakReference weakReference = new WeakReference(context);
        String strF = f(info);
        if (x8.K0(str)) {
            if (!x8.K0(info.field_backgroundId)) {
                m2.j("MicroMsg.TextStatus.StatusImgHandler", "downloadImgAndSet: no imgUrl, had default back", null);
                g(iv5, info);
            } else if (w6.k(filePath)) {
                m2.j("MicroMsg.TextStatus.StatusImgHandler", "downloadImgAndSet: no imgUrl, exist file=".concat(filePath), null);
                w.a(new f(filePath, iv5, info, weakReference, strF));
            } else {
                m2.s("MicroMsg.TextStatus.StatusImgHandler", "downloadImgAndSet: hardcode default back, no imgUrl, no backgroundId, not exist file=".concat(filePath), null);
                iv5.setImageResource(z0.f325517a.b("text_state_default_image_11"));
            }
            if (aVar != null) {
                ((h) aVar).a();
                return;
            }
            return;
        }
        Bitmap bitmapFa = ((c30.i) ((z) bv4.n0.c(z.class))).fa(str);
        StringBuilder sb6 = new StringBuilder("downloadImgAndSet: memory cache exists=");
        sb6.append(bitmapFa != null);
        m2.j("MicroMsg.TextStatus.StatusImgHandler", sb6.toString(), null);
        if (bitmapFa != null) {
            i(this, iv5, bitmapFa, info.J0(), (Context) weakReference.get(), 0.0f, strF, 16, null);
            if (aVar != null) {
                ((h) aVar).a();
                return;
            }
            return;
        }
        m2.j("MicroMsg.TextStatus.StatusImgHandler", "downloadImgAndSet: img==null fileExists:" + w6.k(filePath), null);
        if (w6.k(filePath)) {
            w.a(new b(filePath, str, iv5, info, weakReference, strF, aVar));
            return;
        }
        if (z16) {
            g(iv5, info);
        }
        ((c30.i) ((m0) bv4.n0.c(m0.class))).sa(str, new e(System.currentTimeMillis(), info.field_StatusID, filePath, info, str, iv5, i16, weakReference, strF, aVar));
    }

    public final void d(Context context, ImageView iv5, String username, b64.f info, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(iv5, "iv");
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(info, "info");
        m2.j("MicroMsg.TextStatus.StatusImgHandler", "handleImgOnlyByUrl called with: context = " + context + ", iv = " + iv5 + ", username = " + username + ", useThumb = " + z16, null);
        StringBuilder sb6 = new StringBuilder("handleImgOnlyByUrl info = ");
        sb6.append(info);
        m2.j("MicroMsg.TextStatus.StatusImgHandler", sb6.toString(), null);
        int iHashCode = info.hashCode();
        iv5.setTag(R.id.d41, Integer.valueOf(iHashCode));
        String strA = a(iv5, info);
        String str = z16 ? info.field_MediaThumbUrl : info.field_MediaUrl;
        if (x8.K0(str)) {
            m2.j("MicroMsg.TextStatus.StatusImgHandler", "handleImgOnlyByUrl: no imgUrl, try default back", null);
            g(iv5, info);
        } else {
            Bitmap bitmapFa = ((c30.i) ((z) bv4.n0.c(z.class))).fa(str);
            StringBuilder sb7 = new StringBuilder("handleImgOnlyByUrl: cache bitmap exist=");
            sb7.append(bitmapFa != null);
            sb7.append(", had imgUrl ");
            sb7.append(str);
            m2.j("MicroMsg.TextStatus.StatusImgHandler", sb7.toString(), null);
            if (bitmapFa == null) {
                p64.n nVar = p64.n.f325388a;
                kotlin.jvm.internal.o.d(str);
                String strB = nVar.b(str);
                if (w6.k(strB)) {
                    w.a(new i(strB, str, iv5, info, context, strA));
                } else {
                    m2.s("MicroMsg.TextStatus.StatusImgHandler", "handleImgOnlyByUrl: try default back, load imgUrl, no bitmap, no file " + strB + ", ", null);
                    g(iv5, info);
                    ((c30.i) ((m0) bv4.n0.c(m0.class))).sa(str, new l(iv5, strB, info, str, iHashCode, context, strA));
                }
            } else {
                i(this, iv5, bitmapFa, info.J0(), context, 0.0f, strA, 16, null);
            }
        }
        iv5.setTag(R.id.rrh, strA);
    }

    public final void e(Context context, ImageView iv5, String imgUrl, String tag, boolean z16, float f16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(iv5, "iv");
        kotlin.jvm.internal.o.g(imgUrl, "imgUrl");
        kotlin.jvm.internal.o.g(tag, "tag");
        m2.j("MicroMsg.TextStatus.StatusImgHandler", "loadByUrl() called with: context = " + context + ", iv = " + iv5 + ", imgUrl = " + imgUrl + ", tag = " + tag + ", isBlur = " + z16 + ", blurRadius = " + f16, null);
        iv5.setTag(R.id.d41, tag);
        if (x8.K0(imgUrl)) {
            return;
        }
        Bitmap bitmapFa = ((c30.i) ((z) bv4.n0.c(z.class))).fa(imgUrl);
        if (bitmapFa != null) {
            i(this, iv5, bitmapFa, z16, context, f16, null, 32, null);
            return;
        }
        String strB = p64.n.f325388a.b(imgUrl);
        if (!w6.k(strB)) {
            ((c30.i) ((m0) bv4.n0.c(m0.class))).sa(imgUrl, new p(strB, imgUrl, iv5, tag, z16, context, f16));
        } else {
            m2.j("MicroMsg.TextStatus.StatusImgHandler", "loadByUrl: filePath:" + strB, null);
            w.a(new m(strB, imgUrl, iv5, z16, context, f16));
        }
    }

    public final String f(b64.f info) {
        kotlin.jvm.internal.o.g(info, "info");
        return info.field_UserName + '_' + info.field_CreateTime;
    }

    public final void g(ImageView imageView, b64.f fVar) {
        StringBuilder sb6 = new StringBuilder("setDefaultBackGround: hash=");
        sb6.append(imageView.hashCode());
        sb6.append(", statusId=");
        sb6.append(fVar.field_StatusID);
        sb6.append(", backgroundId:");
        sb6.append(fVar.field_backgroundId);
        sb6.append(", old drawable: ");
        Drawable drawable = imageView.getDrawable();
        sb6.append(drawable != null ? Integer.valueOf(drawable.hashCode()) : null);
        m2.j("MicroMsg.TextStatus.StatusImgHandler", sb6.toString(), null);
        if (!x8.K0(fVar.field_backgroundId)) {
            String field_backgroundId = fVar.field_backgroundId;
            kotlin.jvm.internal.o.f(field_backgroundId, "field_backgroundId");
            imageView.setImageResource(z0.f325517a.b(field_backgroundId));
        } else if (imageView.getDrawable() == null) {
            String field_backgroundId2 = fVar.field_backgroundId;
            kotlin.jvm.internal.o.f(field_backgroundId2, "field_backgroundId");
            imageView.setImageResource(z0.f325517a.b(field_backgroundId2));
        }
        imageView.hashCode();
        Drawable drawable2 = imageView.getDrawable();
        if (drawable2 != null) {
            drawable2.hashCode();
        }
    }

    public final void h(Context context, String username, ImageView iv5, b64.f fVar, boolean z16) {
        String str;
        String str2;
        p64.n nVar;
        String str3;
        h hVar;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(iv5, "iv");
        m2.o("MicroMsg.TextStatus.StatusImgHandler", "setHeaderView() called with: context = " + context + ", username = " + username + ", iv = " + iv5 + ", onlyUseThumb = " + z16, new Object[0]);
        StringBuilder sb6 = new StringBuilder("setHeaderView statusItem = ");
        sb6.append(fVar);
        m2.j("MicroMsg.TextStatus.StatusImgHandler", sb6.toString(), null);
        if (fVar == null) {
            return;
        }
        int iHashCode = fVar.hashCode();
        iv5.setTag(R.id.d41, Integer.valueOf(iHashCode));
        String strA = a(iv5, fVar);
        p64.n nVar2 = p64.n.f325388a;
        if (z16) {
            String str4 = fVar.field_MediaThumbUrl;
            String strG = nVar2.g("thumb", fVar.field_StatusID, str4);
            str2 = strA;
            c(this, context, iv5, username, fVar, str4, strG == null ? "" : strG, null, iHashCode, false, 256, null);
        } else {
            String strF = f(fVar);
            String str5 = fVar.field_MediaType == 2 ? "" : fVar.field_MediaUrl;
            String strG2 = nVar2.g("image", fVar.field_StatusID, str5);
            m2.j("MicroMsg.TextStatus.StatusImgHandler", "downloadPicsAndSet>> called with: context = " + context + ", iv = " + iv5.hashCode() + ", statusId = " + fVar.field_StatusID + ", username = " + username + ", infoHash = " + iHashCode + ", picUrl = " + str5 + ", picFilePath = " + strG2, null);
            if (TextUtils.isEmpty(str5) || TextUtils.isEmpty(strG2)) {
                str = str5;
                str2 = strA;
            } else {
                Bitmap bitmapFa = ((c30.i) ((z) bv4.n0.c(z.class))).fa(str5);
                StringBuilder sb7 = new StringBuilder("downloadPicsAndSet>> memory cache exist=");
                sb7.append(bitmapFa != null);
                sb7.append(", url:");
                sb7.append(str5);
                m2.j("MicroMsg.TextStatus.StatusImgHandler", sb7.toString(), null);
                if (bitmapFa != null) {
                    str2 = strA;
                    i(this, iv5, bitmapFa, fVar.J0(), context, 0.0f, strF, 16, null);
                } else {
                    str2 = strA;
                    boolean zK = w6.k(strG2);
                    m2.j("MicroMsg.TextStatus.StatusImgHandler", "downloadPicsAndSet>> imgFileExist exist=" + zK + ", path=" + strG2, null);
                    if (zK) {
                        w.a(new g(strG2, str5, iv5, fVar, context, strF));
                    } else {
                        str = str5;
                    }
                }
            }
            if (TextUtils.isEmpty(str)) {
                nVar = nVar2;
                str3 = "thumb";
                hVar = null;
            } else {
                nVar = nVar2;
                str3 = "thumb";
                hVar = new h(context, iv5, username, fVar, str, strG2, iHashCode);
            }
            String str6 = fVar.field_MediaThumbUrl;
            String strG3 = nVar.g(str3, fVar.field_StatusID, str6);
            String str7 = strG3 == null ? "" : strG3;
            m2.j("MicroMsg.TextStatus.StatusImgHandler", "begin download thumb:".concat(str7), null);
            c(this, context, iv5, username, fVar, str6, str7, hVar, iHashCode, false, 256, null);
        }
        iv5.setTag(R.id.rrh, str2);
    }

    public final void j(String username, b64.f info) {
        String str;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(info, "info");
        m2.j("MicroMsg.TextStatus.StatusImgHandler", "triggerDownloadThumb() called with: username = " + username + ", info = " + info, null);
        SimpleDateFormat simpleDateFormat = r1.f351856a;
        int iSa = ((oy1.e) ((e0) bv4.n0.c(e0.class))).sa(d0.clicfg_text_status_pic_preload_strategy_and, 1);
        if (iSa == 2) {
            m2.j("MicroMsg.TextStatus.StatusImgHandler", "do not triggerDownloadThumb", null);
            return;
        }
        boolean z16 = (iSa == 0 && info.field_MediaType == 1) ? false : true;
        if (z16) {
            str = info.field_MediaThumbUrl;
        } else {
            if (z16) {
                throw new oh5.j();
            }
            str = info.field_MediaUrl;
        }
        m2.j("MicroMsg.TextStatus.StatusImgHandler", "triggerDownloadThumb preloadStrategy=" + iSa + ", useThumb=" + z16, null);
        if (x8.K0(str) || ((c30.i) ((z) bv4.n0.c(z.class))).fa(str) != null) {
            return;
        }
        String strG = p64.n.f325388a.g(z16 ? "thumb" : "image", info.field_StatusID, str);
        boolean zK = w6.k(strG);
        m2.j("MicroMsg.TextStatus.StatusImgHandler", "triggerDownloadThumb: no memory cache, fileExists=" + zK + ", filePath=" + strG + ", statusId=" + info.field_StatusID, null);
        if (zK || strG == null) {
            return;
        }
        ((c30.i) ((m0) bv4.n0.c(m0.class))).sa(str, new t(info.field_StatusID, strG, info, str));
    }
}
