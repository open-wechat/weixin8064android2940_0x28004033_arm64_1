package t85;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.g0;
import tw4.e1;

/* loaded from: classes13.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f362400d;

    public i(e eVar) {
        this.f362400d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g0 g0VarX;
        try {
            Context context = a3.f181960a;
            g0VarX = e1.x(context, context.getString(R.string.f49216kc5), null, a3.f181960a.getString(R.string.f46425vi), new h(this.f362400d));
        } catch (Exception e16) {
            m2.n("MicroMsg.VoIPMPAudioCapturer", e16, "failed to show alert", new Object[0]);
            g0VarX = null;
        }
        if (g0VarX == null) {
            m2.e("MicroMsg.VoIPMPAudioCapturer", "new dialog failed", null);
            return;
        }
        g0VarX.setCancelable(false);
        g0VarX.setCanceledOnTouchOutside(false);
        g0VarX.show();
    }
}
