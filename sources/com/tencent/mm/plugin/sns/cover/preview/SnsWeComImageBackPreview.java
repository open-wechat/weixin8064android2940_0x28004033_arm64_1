package com.tencent.mm.plugin.sns.cover.preview;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview;
import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.h0;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.s1;
import com.tencent.mm.plugin.sns.storage.y1;
import com.tencent.mm.plugin.sns.storage.z1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nw3.a0;
import nw3.b0;
import nw3.c0;
import oh5.g;
import oh5.h;
import pw3.x0;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 -2\u00020\u00012\u00020\u0002:\u0001.B\u000f\u0012\u0006\u0010*\u001a\u00020)\u00a2\u0006\u0004\b+\u0010,J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\u0012\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\"\u0010\u0015\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0016\u001a\u00020\u0005H\u0016J\u001a\u0010\u0017\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\u000e\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0018R#\u0010\"\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001c8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R#\u0010'\u001a\n \u001d*\u0004\u0018\u00010#0#8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010&R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0019\u0010(\u00a8\u0006/"}, d2 = {"Lcom/tencent/mm/plugin/sns/cover/preview/SnsWeComImageBackPreview;", "Lcom/tencent/mm/plugin/sns/cover/api/AbsSnsBackPreview;", "Lcom/tencent/mm/plugin/sns/model/h0;", "", "getLayoutId", "Loh5/f0;", "onResume", "onPause", "onDestroy", "getType", "onPreClose", "onPreOpen", "onPostOpen", "onPostClose", "", "mediaId", "onThumbFinish", "snsId", "downloadType", "", "isOk", "onImageFinish", "onSetbg", "onSightFinish", "Liw3/g;", "coverInfo", "loadCover", "downloadCover", "Lcom/tencent/mm/plugin/sns/cover/preview/SnsCoverFadeImageView;", "kotlin.jvm.PlatformType", "thumbView$delegate", "Loh5/g;", "getThumbView", "()Lcom/tencent/mm/plugin/sns/cover/preview/SnsCoverFadeImageView;", "thumbView", "Landroid/widget/ImageView;", "coverFoldImageView$delegate", "getCoverFoldImageView", "()Landroid/widget/ImageView;", "coverFoldImageView", "Liw3/g;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Companion", "nw3/a0", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class SnsWeComImageBackPreview extends AbsSnsBackPreview implements h0 {
    public static final a0 Companion = new a0(null);
    private static final float PREVIEW_RATIO = 1.7777778f;
    private static final String TAG = "MicroMsg.SnsWeComImageBackPreview";

    /* renamed from: coverFoldImageView$delegate, reason: from kotlin metadata */
    private final g coverFoldImageView;
    private iw3.g coverInfo;

    /* renamed from: thumbView$delegate, reason: from kotlin metadata */
    private final g thumbView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnsWeComImageBackPreview(Context context) {
        super(context);
        o.g(context, "context");
        this.thumbView = h.a(new c0(this));
        this.coverFoldImageView = h.a(new b0(this));
    }

    private final ImageView getCoverFoldImageView() {
        SnsMethodCalculate.markStartTimeMs("getCoverFoldImageView", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
        ImageView imageView = (ImageView) this.coverFoldImageView.getValue();
        SnsMethodCalculate.markEndTimeMs("getCoverFoldImageView", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
        return imageView;
    }

    private final SnsCoverFadeImageView getThumbView() {
        SnsMethodCalculate.markStartTimeMs("getThumbView", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
        SnsCoverFadeImageView snsCoverFadeImageView = (SnsCoverFadeImageView) this.thumbView.getValue();
        SnsMethodCalculate.markEndTimeMs("getThumbView", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
        return snsCoverFadeImageView;
    }

    public final void downloadCover(iw3.g coverInfo) throws Throwable {
        String str;
        String str2;
        Bitmap bitmapN;
        SnsMethodCalculate.markStartTimeMs("downloadCover", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
        o.g(coverInfo, "coverInfo");
        String strGa = l4.ga();
        o.f(strGa, "getAccSnsPath(...)");
        s1 s1Var = (s1) coverInfo;
        y1 y1VarR0 = l4.hc().R0(s1Var.getUserName());
        String str3 = y1VarR0.field_bgId;
        m2.j(TAG, "downloadCover, userName:" + s1Var.getUserName() + ", bgId:" + str3 + ", olderBgId:" + y1VarR0.field_older_bgId, null);
        String strM = x0.M(str3);
        o.f(strM, "getSnsBigNameWithoutEnc(...)");
        String str4 = s1Var.getUserName() + "bg_";
        String str5 = s1Var.getUserName() + "tbg_";
        String strD = f6.d(strGa, s1Var.getUserName());
        o.f(strD, "getMediaFilePath(...)");
        w6.v(strD);
        SnsMethodCalculate.markStartTimeMs("isChange", "com.tencent.mm.plugin.sns.storage.SnsExt");
        boolean z16 = (y1VarR0.field_local_flag & 1) > 0;
        SnsMethodCalculate.markEndTimeMs("isChange", "com.tencent.mm.plugin.sns.storage.SnsExt");
        if (z16) {
            z1 z1VarHc = l4.hc();
            String userName = s1Var.getUserName();
            z1VarHc.getClass();
            SnsMethodCalculate.markStartTimeMs("unChnage", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
            y1 y1VarR02 = z1VarHc.R0(userName);
            y1VarR02.field_userName = userName;
            y1VarR02.field_local_flag &= -2;
            z1VarHc.c2(y1VarR02);
            SnsMethodCalculate.markEndTimeMs("unChnage", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
            if (w6.k(f6.d(strGa, s1Var.getUserName()) + str4)) {
                w6.h(f6.d(strGa, s1Var.getUserName()) + str5);
                w6.Q(f6.d(strGa, s1Var.getUserName()), str4, str5);
            }
            SnsMethodCalculate.markStartTimeMs("unChange", "com.tencent.mm.plugin.sns.storage.SnsExt");
            y1VarR0.field_local_flag &= -2;
            SnsMethodCalculate.markEndTimeMs("unChange", "com.tencent.mm.plugin.sns.storage.SnsExt");
            l4.hc().c2(y1VarR0);
        }
        if (w6.k(f6.d(l4.ga(), str3) + strM)) {
            if (!w6.k(f6.d(strGa, s1Var.getUserName()) + str4)) {
                w6.c(f6.d(strGa, str3) + strM, f6.d(strGa, s1Var.getUserName()) + str4);
            }
        }
        com.tencent.mm.storage.w6 w6Var = com.tencent.mm.storage.w6.f183865k;
        if (str3 != null) {
            str = "downloadCover";
            str2 = strD;
            bitmapN = l4.Na().n(strD + str4, y1VarR0.field_bgUrl, str3, true, w6Var, y1VarR0.field_imBGaeskey, y1VarR0.field_imBGauthkey);
            if (bitmapN == null) {
                w6.h(str2 + str4);
            }
        } else {
            str = "downloadCover";
            str2 = strD;
            bitmapN = null;
        }
        if (bitmapN == null && str3 != null) {
            bitmapN = l4.Na().n(str2 + str5, y1VarR0.field_bgUrl, str3, false, w6Var, y1VarR0.field_imBGaeskey, y1VarR0.field_imBGauthkey);
        }
        getThumbView().setImageBitmapWithFade(bitmapN);
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
    }

    @Override // com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview, com.tencent.mm.plugin.sns.cover.api.IAbsSnsBackPreview
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
        return R.layout.cra;
    }

    @Override // com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview, com.tencent.mm.plugin.sns.cover.api.IAbsSnsBackPreview
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
        return 6;
    }

    @Override // com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview, com.tencent.mm.plugin.sns.cover.api.IAbsSnsBackPreview
    public void loadCover(iw3.g coverInfo) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("loadCover", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
        o.g(coverInfo, "coverInfo");
        l4.Zb().w(this);
        l4.Zb().c(this);
        this.coverInfo = coverInfo;
        downloadCover(coverInfo);
        SnsMethodCalculate.markEndTimeMs("loadCover", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
    }

    @Override // com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview, com.tencent.mm.plugin.sns.cover.api.IAbsSnsBackPreview
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
        l4.Zb().w(this);
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onImageFinish(String str, int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
        SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
    }

    @Override // com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview, com.tencent.mm.plugin.sns.cover.api.IAbsSnsBackPreview
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
    }

    @Override // com.tencent.mm.feature.sns.api.ICoverStatusChanged
    public void onPostClose() {
        SnsMethodCalculate.markStartTimeMs("onPostClose", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
        m2.j(TAG, "[onPostClose]", null);
        getCoverFoldImageView().setVisibility(0);
        SnsMethodCalculate.markEndTimeMs("onPostClose", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
    }

    @Override // com.tencent.mm.feature.sns.api.ICoverStatusChanged
    public void onPostOpen() {
        SnsMethodCalculate.markStartTimeMs("onPostOpen", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
        SnsMethodCalculate.markEndTimeMs("onPostOpen", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
    }

    @Override // com.tencent.mm.feature.sns.api.ICoverStatusChanged
    public void onPreClose() {
        SnsMethodCalculate.markStartTimeMs("onPreClose", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
        m2.j(TAG, "[onPreClose]", null);
        SnsMethodCalculate.markEndTimeMs("onPreClose", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
    }

    @Override // com.tencent.mm.feature.sns.api.ICoverStatusChanged
    public void onPreOpen() {
        SnsMethodCalculate.markStartTimeMs("onPreOpen", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
        m2.j(TAG, "[onPreOpen]", null);
        getCoverFoldImageView().setVisibility(4);
        SnsMethodCalculate.markEndTimeMs("onPreOpen", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
    }

    @Override // com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview, com.tencent.mm.plugin.sns.cover.api.IAbsSnsBackPreview
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSetbg() throws Throwable {
        SnsMethodCalculate.markStartTimeMs("onSetbg", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
        iw3.g gVar = this.coverInfo;
        if (gVar != null) {
            downloadCover(gVar);
        }
        l4.Zb().w(this);
        SnsMethodCalculate.markEndTimeMs("onSetbg", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSightFinish(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
        SnsMethodCalculate.markEndTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onThumbFinish(String str) {
        SnsMethodCalculate.markStartTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
        SnsMethodCalculate.markEndTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview");
    }
}
