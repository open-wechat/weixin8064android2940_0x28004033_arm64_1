package com.tencent.mm.plugin.scanner.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.feature.setting.api.SettingsTranslateLanguageRequest;
import com.tencent.mm.vfs.w6;
import gl.s9;
import tw4.t4;

/* loaded from: classes3.dex */
public final class s3 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanTranslationResultUI f150286d;

    public s3(ScanTranslationResultUI scanTranslationResultUI) {
        this.f150286d = scanTranslationResultUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        ScanTranslationResultUI scanTranslationResultUI = this.f150286d;
        if (scanTranslationResultUI.isDestroyed() || scanTranslationResultUI.isFinishing()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanTranslationResultUI", "receive onMMMenuItemSelected but activity is invalid", null);
            return;
        }
        boolean z16 = true;
        switch (menuItem.getItemId()) {
            case 32769:
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationResultUI", "longClickMenu_cancelTranslation", null);
                ScanTranslationResultUI.K6(scanTranslationResultUI);
                break;
            case 32770:
                String str = scanTranslationResultUI.f150039t;
                String str2 = "ScanTranslationResultUI.SettingsRequestSessionId_" + str;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationResultUI", "longClickMenu_changeTranslateLanguage, currentImgPath: " + str, null);
                if (str != null && str.length() != 0) {
                    z16 = false;
                }
                if (!z16) {
                    SettingsTranslateLanguageRequest settingsTranslateLanguageRequest = new SettingsTranslateLanguageRequest();
                    settingsTranslateLanguageRequest.f63858d = i90.c1.IMAGE_OCR_TRANSLATE_RESULT;
                    settingsTranslateLanguageRequest.f63859e = str2;
                    scanTranslationResultUI.F = settingsTranslateLanguageRequest.clone();
                    ((h90.h1) ((i90.x0) bv4.n0.c(i90.x0.class))).Ka(scanTranslationResultUI, settingsTranslateLanguageRequest);
                    break;
                }
                break;
            case 32771:
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationResultUI", "longClickMenu_translateFeedback", null);
                s9 s9VarX0 = scanTranslationResultUI.B == 1 ? ((com.tencent.mm.plugin.scanner.p0) bv4.n0.c(com.tencent.mm.plugin.scanner.p0.class)).Ka().x0(com.tencent.mm.sdk.platformtools.z2.a(scanTranslationResultUI.f150039t + w6.m(scanTranslationResultUI.f150039t))) : scanTranslationResultUI.f150042w;
                if (s9VarX0 == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanTranslationResultUI", "longClickMenu_translateFeedback, TranslationResult is null, source: " + scanTranslationResultUI.B, null);
                } else {
                    ((ha4.b0) ((ea4.f) bv4.n0.c(ea4.f.class))).aa(ea4.e.SCAN, s9VarX0.field_originalImageFileId, s9VarX0.field_originalImageAesKey, s9VarX0.field_resultImageFileId, s9VarX0.field_resultImageAesKey);
                }
                co.a.makeText(scanTranslationResultUI, scanTranslationResultUI.getResources().getString(R.string.lwg), 1).show();
                break;
            case 32772:
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationResultUI", "longClickMenu_saveTranslateResult", null);
                ScanTranslationResultUI.M6(scanTranslationResultUI);
                break;
        }
    }
}
