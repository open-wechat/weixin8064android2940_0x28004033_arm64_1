package bd4;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f14530d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f14531e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f14532f;

    public a(View view, Intent intent, y yVar) {
        this.f14530d = view;
        this.f14531e = intent;
        this.f14532f = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f14530d;
        try {
            Context context = view.getContext();
            Intent intent = this.f14531e;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/voip/floatcard/AnimatedVoipBaseFloatCardManager$onAccept$1$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/voip/floatcard/AnimatedVoipBaseFloatCardManager$onAccept$1$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (Exception e16) {
            m2.e("VoipFloatCardManager", "unable to start Activity: " + e16, null);
        }
        this.f14532f.u(view);
    }
}
