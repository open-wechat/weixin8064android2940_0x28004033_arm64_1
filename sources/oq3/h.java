package oq3;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.i1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import java.util.ArrayList;
import java.util.Collections;
import tw4.e1;

/* loaded from: classes3.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f321424d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f321425e;

    public h(j jVar, Bitmap bitmap, String str) {
        this.f321425e = jVar;
        this.f321424d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = this.f321425e;
        ((ImageView) jVar.f321427d.findViewById(R.id.f43706p12)).setVisibility(0);
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        i1.e(jVar.f321427d.getContext(), intent, new r6(this.f321424d), "video/*", false);
        try {
            Context context = jVar.f321427d.getContext();
            Intent intentCreateChooser = Intent.createChooser(intent, jVar.f321427d.getContext().getString(R.string.f46569zj));
            ArrayList arrayList = new ArrayList();
            arrayList.add(intentCreateChooser);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/sight/decode/ui/SightPopupHelper$1$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/sight/decode/ui/SightPopupHelper$1$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (Exception unused) {
            m2.e("MicroMsg.VideoPopupHelper", "startActivity fail, activity not found", null);
            e1.i(jVar.f321427d.getContext(), R.string.h_1, R.string.h_2);
        }
    }
}
