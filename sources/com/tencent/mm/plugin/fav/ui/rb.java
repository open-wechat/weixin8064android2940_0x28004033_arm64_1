package com.tencent.mm.plugin.fav.ui;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ScanTranslationResultEvent;
import com.tencent.mm.ui.MMActivity;
import dl.ct;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class rb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanTranslationResultEvent f95740d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PhotoTransControl$1 f95741e;

    public rb(PhotoTransControl$1 photoTransControl$1, ScanTranslationResultEvent scanTranslationResultEvent) {
        this.f95741e = photoTransControl$1;
        this.f95740d = scanTranslationResultEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f95741e.f94891d.f95920c == this.f95740d.f52085g.f212513a) {
            this.f95741e.f94891d.b();
            ct ctVar = this.f95740d.f52085g;
            if (ctVar.f212515c) {
                if (com.tencent.mm.vfs.w6.k(ctVar.f212516d)) {
                    String strO2 = this.f95741e.f94891d.f95922e.o2();
                    Intent intent = new Intent();
                    intent.putExtra("original_file_path", strO2);
                    intent.putExtra("translate_source", this.f95740d.f52085g.f212514b);
                    intent.setClassName(this.f95741e.f94891d.f95923f, "com.tencent.mm.plugin.scanner.ui.TranslationResultUI");
                    intent.putExtra("fileid", this.f95741e.f94891d.f95922e.u3());
                    intent.putExtra("aeskey", this.f95741e.f94891d.f95922e.getAesKey());
                    MMActivity mMActivity = this.f95741e.f94891d.f95923f;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(mMActivity, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/PhotoTransControl$1$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    mMActivity.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(mMActivity, "com/tencent/mm/plugin/fav/ui/PhotoTransControl$1$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    this.f95741e.f94891d.f95923f.finish();
                    this.f95741e.f94891d.f95923f.overridePendingTransition(R.anim.f34573p, R.anim.f34573p);
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PhotoTransControl", "trans result path %s not exist!", this.f95740d.f52085g.f212516d);
            }
            this.f95741e.f94891d.f95920c = 0;
            MMActivity mMActivity2 = this.f95741e.f94891d.f95923f;
            tw4.e1.F(mMActivity2, mMActivity2.getString(R.string.iaw), "", false, null);
        }
    }
}
