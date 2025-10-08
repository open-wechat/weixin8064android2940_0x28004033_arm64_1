package com.tencent.mm.plugin.subapp.ui.gallery;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ScanTranslationResultEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.w6;
import dl.ct;
import java.util.ArrayList;
import java.util.Collections;
import tw4.e1;

/* loaded from: classes3.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanTranslationResultEvent f162473d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GestureGalleryTransAndOcrLogic$1 f162474e;

    public a(GestureGalleryTransAndOcrLogic$1 gestureGalleryTransAndOcrLogic$1, ScanTranslationResultEvent scanTranslationResultEvent) {
        this.f162474e = gestureGalleryTransAndOcrLogic$1;
        this.f162473d = scanTranslationResultEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f162474e.f162278d.f162484c == this.f162473d.f52085g.f212513a) {
            this.f162474e.f162278d.e();
            ScanTranslationResultEvent scanTranslationResultEvent = this.f162473d;
            if (scanTranslationResultEvent.f52085g.f212515c) {
                j jVar = this.f162474e.f162278d;
                jVar.getClass();
                boolean zK = w6.k(scanTranslationResultEvent.f52085g.f212516d);
                ct ctVar = scanTranslationResultEvent.f52085g;
                if (zK) {
                    i iVar = jVar.f162486e;
                    if (iVar == null) {
                        m2.s("MicroMsg.GestureGalleryTransLogic", "transCallback is null", null);
                    } else {
                        String str = ((GestureGalleryUI) iVar).f162291h;
                        Intent intent = new Intent();
                        intent.putExtra("original_file_path", str);
                        intent.putExtra("translate_source", ctVar.f212514b);
                        intent.setClassName(jVar.f162487f, "com.tencent.mm.plugin.scanner.ui.TranslationResultUI");
                        MMActivity mMActivity = jVar.f162487f;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(intent);
                        Collections.reverse(arrayList);
                        ie0.a.d(mMActivity, arrayList.toArray(), "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryTransAndOcrLogic", "handleTranslationReusltEvent", "(Lcom/tencent/mm/autogen/events/ScanTranslationResultEvent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        mMActivity.startActivity((Intent) arrayList.get(0));
                        ie0.a.f(mMActivity, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryTransAndOcrLogic", "handleTranslationReusltEvent", "(Lcom/tencent/mm/autogen/events/ScanTranslationResultEvent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        jVar.f162487f.finish();
                        jVar.f162487f.overridePendingTransition(R.anim.f34573p, R.anim.f34573p);
                    }
                } else {
                    m2.s("MicroMsg.GestureGalleryTransLogic", "trans result path %s not exist!", ctVar.f212516d);
                }
            }
            this.f162474e.f162278d.f162484c = 0;
            MMActivity mMActivity2 = this.f162474e.f162278d.f162487f;
            e1.F(mMActivity2, mMActivity2.getString(R.string.iaw), "", false, null);
        }
    }
}
