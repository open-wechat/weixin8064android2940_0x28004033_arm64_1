package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class pn implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f160238d;

    /* renamed from: e */
    public final /* synthetic */ String f160239e;

    /* renamed from: f */
    public final /* synthetic */ rn f160240f;

    public pn(rn rnVar, Bitmap bitmap, String str) {
        this.f160240f = rnVar;
        this.f160238d = bitmap;
        this.f160239e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$4$1");
        rn rnVar = this.f160240f;
        ImageView imageView = (ImageView) rnVar.f160473d.findViewById(R.id.p12);
        if (imageView != null) {
            imageView.setImageBitmap(this.f160238d);
            imageView.setVisibility(0);
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        com.tencent.mm.sdk.platformtools.i1.e(rnVar.f160473d.getContext(), intent, new com.tencent.mm.vfs.r6(this.f160239e), "video/*", false);
        try {
            AppCompatActivity context = rnVar.f160473d.getContext();
            Intent intentCreateChooser = Intent.createChooser(intent, rnVar.f160473d.getContext().getString(R.string.cdy));
            ArrayList arrayList = new ArrayList();
            arrayList.add(intentCreateChooser);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsSightPlayerUI$4$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/sns/ui/SnsSightPlayerUI$4$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsSightPlayerUI", "startActivity fail, activity not found", null);
            tw4.e1.i(rnVar.f160473d.getContext(), R.string.cbm, R.string.cbn);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$4$1");
    }
}
