package x15;

import android.text.TextUtils;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import b53.b;
import b53.g;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.ChangeTranslateLanguageEvent;
import com.tencent.mm.feature.setting.api.SettingsTranslateLanguageRequest;
import com.tencent.mm.plugin.scanner.p0;
import com.tencent.mm.plugin.scanner.y;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.media.base.image.TranslateMenuListener$changeTransLangListener$1;
import com.tencent.mm.ui.widget.dialog.y0;
import com.tencent.mm.vfs.w6;
import dl.a2;
import gl.s9;
import h90.h1;
import i90.c1;
import i90.x0;
import kotlin.jvm.internal.o;
import l43.k;
import l43.p;
import l43.r;
import q43.e;
import q43.f;
import q43.j;
import tw4.t4;
import x15.n;

/* loaded from: classes3.dex */
public final class n implements t4, y0 {

    /* renamed from: d */
    public final AppCompatActivity f419459d;

    /* renamed from: e */
    public final l43.k f419460e;

    /* renamed from: f */
    public final p f419461f;

    /* renamed from: g */
    public SettingsTranslateLanguageRequest f419462g;

    /* renamed from: h */
    public final TranslateMenuListener$changeTransLangListener$1 f419463h;

    /* JADX WARN: Type inference failed for: r3v1, types: [com.tencent.mm.ui.media.base.image.TranslateMenuListener$changeTransLangListener$1] */
    public n(AppCompatActivity activity, l43.k mediaInfo, p apiCenter) {
        o.g(activity, "activity");
        o.g(mediaInfo, "mediaInfo");
        o.g(apiCenter, "apiCenter");
        this.f419459d = activity;
        this.f419460e = mediaInfo;
        this.f419461f = apiCenter;
        final b0 b0Var = b0.f50648d;
        this.f419463h = new IListener<ChangeTranslateLanguageEvent>(b0Var) { // from class: com.tencent.mm.ui.media.base.image.TranslateMenuListener$changeTransLangListener$1
            {
                this.__eventId = -348375692;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ChangeTranslateLanguageEvent event = (ChangeTranslateLanguageEvent) iEvent;
                o.g(event, "event");
                n nVar = this.f195991d;
                SettingsTranslateLanguageRequest settingsTranslateLanguageRequest = nVar.f419462g;
                String str = settingsTranslateLanguageRequest != null ? settingsTranslateLanguageRequest.f63859e : null;
                k kVar = nVar.f419460e;
                String id6 = kVar.getId();
                f fVarE = kVar.e();
                String strC = fVarE != null ? fVarE.c() : null;
                String str2 = id6 + strC;
                p pVar = nVar.f419461f;
                e eVar = (e) pVar.b(e.class);
                j jVarI2 = eVar != null ? eVar.I2(kVar) : null;
                StringBuilder sb6 = new StringBuilder("changeTransLangListener, eventSessionId: ");
                a2 a2Var = event.f51382g;
                sb6.append(a2Var.f212272a);
                sb6.append(", requestSessionId: ");
                sb6.append(str);
                sb6.append(", currentMediaInfoId: ");
                sb6.append(id6);
                sb6.append(", currentImgPath: ");
                sb6.append(strC);
                sb6.append(", currentState: ");
                sb6.append(jVarI2);
                m2.j("MediaGallery.TranslateMenu", sb6.toString(), null);
                if (str == null || !TextUtils.equals(str, a2Var.f212272a) || !TextUtils.equals(str, str2) || jVarI2 != j.f333075g) {
                    return false;
                }
                nVar.f419462g = null;
                b bVar = (b) pVar.a(b.class);
                if (bVar == null) {
                    return false;
                }
                ((g) bVar).N();
                return false;
            }
        };
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        dead();
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        p43.n nVar;
        r rVar;
        alive();
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        p pVar = this.f419461f;
        if (numValueOf != null && numValueOf.intValue() == 16) {
            b53.b bVar = (b53.b) pVar.a(b53.b.class);
            if (bVar != null) {
                p pVar2 = ((b53.g) bVar).f12676o;
                p43.j jVar = (p43.j) pVar2.a(p43.j.class);
                if (jVar != null && (rVar = (nVar = (p43.n) jVar).f295706m) != null) {
                    nVar.b(rVar);
                }
                p43.b bVar2 = (p43.b) pVar2.a(p43.b.class);
                if (bVar2 != null) {
                    bVar2.A();
                    return;
                }
                return;
            }
            return;
        }
        AppCompatActivity appCompatActivity = this.f419459d;
        l43.k kVar = this.f419460e;
        if (numValueOf != null && numValueOf.intValue() == 18) {
            m2.j("MediaGallery.TranslateMenu", "longClickMenu_translateFeedback", null);
            q43.f fVarE = kVar.e();
            String strC = fVarE != null ? fVarE.c() : null;
            if (strC == null || !w6.k(strC)) {
                m2.e("MediaGallery.TranslateMenu", "originalImagePath invalid: " + strC, null);
                return;
            } else {
                s9 s9VarIa = ((p0) ((y) n0.c(y.class))).Ia(strC);
                o.f(s9VarIa, "getTranslationResult(...)");
                ((ha4.b0) ((ea4.f) n0.c(ea4.f.class))).aa(ea4.e.CHAT, s9VarIa.field_originalImageFileId, s9VarIa.field_originalImageAesKey, s9VarIa.field_resultImageFileId, s9VarIa.field_resultImageAesKey);
                co.a.makeText(appCompatActivity, appCompatActivity.getResources().getString(R.string.lwg), 1).show();
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == 19) {
            y43.f fVar = (y43.f) pVar.b(y43.f.class);
            if (fVar != null) {
                ((y43.e) fVar).L3(kVar);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 17) {
            String id6 = kVar.getId();
            q43.f fVarE2 = kVar.e();
            String strC2 = fVarE2 != null ? fVarE2.c() : null;
            String str = id6 + strC2;
            m2.j("MediaGallery.TranslateMenu", "changeLanguage, currentMediaInfoId: " + id6 + ", currentImgPath: " + strC2, null);
            SettingsTranslateLanguageRequest settingsTranslateLanguageRequest = new SettingsTranslateLanguageRequest();
            settingsTranslateLanguageRequest.f63858d = c1.IMAGE_OCR_TRANSLATE_RESULT;
            settingsTranslateLanguageRequest.f63859e = str;
            this.f419462g = settingsTranslateLanguageRequest.clone();
            ((h1) ((x0) n0.c(x0.class))).Ka(appCompatActivity, settingsTranslateLanguageRequest);
        }
    }
}
