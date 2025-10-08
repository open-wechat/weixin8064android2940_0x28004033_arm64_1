package bx3;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.finder.assist.r7;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.sns.model.h8;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.statistics.l0;
import com.tencent.mm.plugin.sns.storage.v1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.vfs.w6;
import com.tencent.tavkit.component.TAVPlayer;
import iw1.d0;
import iw1.e0;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import oy1.e;
import pp2.f5;
import tv0.k;
import wq4.um2;
import xu0.d;

/* loaded from: classes4.dex */
public final class a implements d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f18618a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f18619b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FinderObject f18620c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f18621d;

    public a(String str, String str2, FinderObject finderObject, String str3) {
        this.f18618a = str;
        this.f18619b = str2;
        this.f18620c = finderObject;
        this.f18621d = str3;
    }

    @Override // xu0.d
    public final void a(boolean z16, Object[] objArr) throws Throwable {
        JSONObject jSONObject;
        SnsMethodCalculate.markStartTimeMs("onImageDownload", "com.tencent.mm.plugin.sns.model.upload.SnsCoverUploadHelper$uploadFinderVideoCover$1$1$1");
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("getCoverImageParam", "com.tencent.mm.plugin.sns.cover.config.SnsCoverConfig");
            VideoTransPara videoTransPara = new VideoTransPara();
            videoTransPara.f66753d = TAVPlayer.VIDEO_PLAYER_HEIGHT;
            videoTransPara.f66754e = TAVPlayer.VIDEO_PLAYER_HEIGHT;
            try {
                String strFa = ((e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_sns_cover_finder_image_config, "", true);
                m2.j("MicroMsg.SnsCoverConfig", "getCoverImageParam:" + strFa, null);
                jSONObject = new JSONObject(strFa);
            } catch (Exception unused) {
                m2.e("MicroMsg.SnsCoverConfig", "getCoverImageParam get config error", null);
            }
            if (jSONObject.optInt("width", 0) <= 0 || jSONObject.optInt("height", 0) <= 0) {
                SnsMethodCalculate.markEndTimeMs("getCoverImageParam", "com.tencent.mm.plugin.sns.cover.config.SnsCoverConfig");
            } else {
                videoTransPara.f66753d = jSONObject.optInt("width", 0);
                videoTransPara.f66754e = jSONObject.optInt("height", 0);
                SnsMethodCalculate.markEndTimeMs("getCoverImageParam", "com.tencent.mm.plugin.sns.cover.config.SnsCoverConfig");
            }
            int i16 = videoTransPara.f66753d;
            int i17 = videoTransPara.f66754e;
            String localPath = this.f18618a;
            Bitmap bitmapI = x.I(localPath, i16, i17, true, null);
            mw3.a aVar = mw3.a.f307398a;
            o.d(bitmapI);
            String strA = mw3.a.a(aVar, bitmapI, null, 2, null);
            v1 v1VarRb = l4.Rb();
            o.f(localPath, "$localPath");
            v1VarRb.R0(this.f18619b, -1L, localPath);
            SnsMethodCalculate.markStartTimeMs("access$postFinderWithThumb", "com.tencent.mm.plugin.sns.model.upload.SnsCoverUploadHelper");
            SnsMethodCalculate.markStartTimeMs("postFinderWithThumb", "com.tencent.mm.plugin.sns.model.upload.SnsCoverUploadHelper");
            h8 h8Var = new h8(7, null);
            if (w6.k(strA)) {
                h8Var.a(strA, "");
            }
            ((dz0.w6) ((f5) n0.c(f5.class))).getClass();
            FinderObject finderObject = this.f18620c;
            o.g(finderObject, "finderObject");
            um2 um2VarK = r7.k(r7.f97042a, FinderItem.Companion.a(finderObject, finderObject.getObjectType()), true, null, 4, null);
            k kVar = new k();
            kVar.f367127a = um2VarK;
            h8Var.M(kVar);
            h8Var.F(1);
            int i18 = h8Var.i();
            l0.f155111l0.X = i18;
            SnsMethodCalculate.markStartTimeMs("setLocalId", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
            ow3.b.f322762c = i18;
            ow3.b.f322761b = System.currentTimeMillis();
            SnsMethodCalculate.markEndTimeMs("setLocalId", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
            SnsMethodCalculate.markEndTimeMs("postFinderWithThumb", "com.tencent.mm.plugin.sns.model.upload.SnsCoverUploadHelper");
            SnsMethodCalculate.markEndTimeMs("access$postFinderWithThumb", "com.tencent.mm.plugin.sns.model.upload.SnsCoverUploadHelper");
        } else {
            m2.e("MicroMsg.SnsCoverUploadHelper", "downloadImage error:" + this.f18621d, null);
        }
        SnsMethodCalculate.markEndTimeMs("onImageDownload", "com.tencent.mm.plugin.sns.model.upload.SnsCoverUploadHelper$uploadFinderVideoCover$1$1$1");
    }
}
