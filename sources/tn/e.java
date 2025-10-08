package tn;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f365937d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f365938e;

    public e(Context context, di5.a aVar) {
        this.f365937d = context;
        this.f365938e = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f365937d;
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            return;
        }
        di5.a aVar = this.f365938e;
        if (aVar != null) {
            aVar.invoke();
        }
        m2.s("MicroMsg.CameraCompat", "showFailView", null);
        zn.a.a(1, "openCameraErrAlert", new Throwable(), null, new String[0]);
    }
}
