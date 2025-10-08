package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.graphics.Color;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.i24;

/* loaded from: classes4.dex */
public class SnsUploadConfigView extends LinearLayout implements com.tencent.mm.modelbase.u0 {

    /* renamed from: q */
    public static final /* synthetic */ int f157780q = 0;

    /* renamed from: d */
    public ImageView f157781d;

    /* renamed from: e */
    public ImageView f157782e;

    /* renamed from: f */
    public boolean f157783f;

    /* renamed from: g */
    public boolean f157784g;

    /* renamed from: h */
    public boolean f157785h;

    /* renamed from: i */
    public boolean f157786i;

    /* renamed from: m */
    public boolean f157787m;

    /* renamed from: n */
    public boolean f157788n;

    /* renamed from: o */
    public Context f157789o;

    /* renamed from: p */
    public final i24 f157790p;

    /* JADX WARN: Removed duplicated region for block: B:82:0x01c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public SnsUploadConfigView(android.content.Context r12, android.util.AttributeSet r13) throws android.content.res.Resources.NotFoundException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 494
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsUploadConfigView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public final void a() {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("setSyncQQZone", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
        if (this.f157786i) {
            SnsMethodCalculate.markStartTimeMs("isHasQQ", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
            rg0.j1.i();
            int iQ1 = com.tencent.mm.sdk.platformtools.x8.q1((Integer) rg0.j1.u().d().l(9, null));
            if (iQ1 == 0) {
                tw4.e1.n(getContext(), R.string.j1a, R.string.yv, new gu(this), new hu(this));
                SnsMethodCalculate.markEndTimeMs("isHasQQ", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
                z16 = false;
            } else {
                z16 = iQ1 != 0;
                SnsMethodCalculate.markEndTimeMs("isHasQQ", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
            }
            if (!z16) {
                this.f157786i = false;
                SnsMethodCalculate.markEndTimeMs("setSyncQQZone", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
                return;
            }
            this.f157781d.setImageDrawable(com.tencent.mm.ui.gk.e(this.f157789o, R.raw.album_qzone_icon_normal, Color.parseColor("#FFC300")));
        } else {
            ImageView imageView = this.f157781d;
            Context context = this.f157789o;
            imageView.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.album_qzone_icon_normal, context.getResources().getColor(R.color.eb)));
        }
        SnsMethodCalculate.markEndTimeMs("setSyncQQZone", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
    }

    public final void b() {
        SnsMethodCalculate.markStartTimeMs("setSyncWeishi", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
        if (this.f157782e == null) {
            SnsMethodCalculate.markEndTimeMs("setSyncWeishi", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
            return;
        }
        if (this.f157788n) {
            rg0.j1.i();
            if (rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_SNS_OPEN_UPLOAD_WEISHI_BOOLEAN_SYNC, false)) {
                this.f157782e.setVisibility(0);
                if (this.f157787m) {
                    this.f157782e.setImageDrawable(com.tencent.mm.ui.gk.e(this.f157789o, R.raw.album_wesee_icon_normal, Color.parseColor("#FF0F80")));
                } else {
                    ImageView imageView = this.f157782e;
                    Context context = this.f157789o;
                    imageView.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.album_wesee_icon_normal, context.getResources().getColor(R.color.eb)));
                }
                SnsMethodCalculate.markEndTimeMs("setSyncWeishi", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
                return;
            }
        }
        this.f157787m = false;
        this.f157782e.setVisibility(8);
        SnsMethodCalculate.markEndTimeMs("setSyncWeishi", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
    }

    public int getPrivated() {
        SnsMethodCalculate.markStartTimeMs("getPrivated", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
        boolean z16 = this.f157785h;
        SnsMethodCalculate.markEndTimeMs("getPrivated", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
        return z16 ? 1 : 0;
    }

    public int getSyncFlag() {
        SnsMethodCalculate.markStartTimeMs("getSyncFlag", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
        int i16 = this.f157786i ? 4 : 0;
        if (this.f157787m) {
            i16 |= 16;
        }
        SnsMethodCalculate.markEndTimeMs("getSyncFlag", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
        return i16;
    }

    public nn5.i getTwitterAccessToken() {
        SnsMethodCalculate.markStartTimeMs("getTwitterAccessToken", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
        SnsMethodCalculate.markEndTimeMs("getTwitterAccessToken", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
        return null;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
        if (i16 != 0 || i17 != 0 || n1Var == null) {
            SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
        } else {
            b();
            SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
        }
    }

    public void setPrivated(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setPrivated", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
        this.f157785h = z16;
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("offAllSync", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
            this.f157786i = false;
            this.f157787m = false;
            ImageView imageView = this.f157781d;
            Context context = this.f157789o;
            imageView.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.album_qzone_icon_normal, context.getResources().getColor(R.color.eb)));
            ImageView imageView2 = this.f157782e;
            Context context2 = this.f157789o;
            imageView2.setImageDrawable(com.tencent.mm.ui.gk.e(context2, R.raw.album_wesee_icon_normal, context2.getResources().getColor(R.color.eb)));
            SnsMethodCalculate.markEndTimeMs("offAllSync", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
        }
        SnsMethodCalculate.markEndTimeMs("setPrivated", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
    }
}
