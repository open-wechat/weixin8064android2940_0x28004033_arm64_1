package j85;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.widget.RemoteViews;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.x;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import h70.j;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import nt0.x1;
import oh5.f0;
import p53.u0;
import pp4.u;
import r53.i3;
import rg0.j1;
import rt.c0;

/* loaded from: classes13.dex */
public final class h {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f278565b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f278566c;

    /* renamed from: d, reason: collision with root package name */
    public static Intent f278567d;

    /* renamed from: e, reason: collision with root package name */
    public static long f278568e;

    /* renamed from: a, reason: collision with root package name */
    public static final h f278564a = new h();

    /* renamed from: f, reason: collision with root package name */
    public static final g f278569f = new g();

    public final boolean a() {
        boolean z16 = eo.h.b(28) || o.b(Build.VERSION.CODENAME, "Q");
        boolean z17 = !x.INSTANCE.f51246n;
        m2.j("MicroMsg.ILinkVoIPNotificationHelper", "canShowNotification() called Q: " + z16 + " bg: " + z17, null);
        return z16 && z17;
    }

    public final RemoteViews b(String str, boolean z16, boolean z17) throws Resources.NotFoundException {
        RemoteViews remoteViews;
        String string = a3.f181964e.getString(z16 ? R.string.f49214kc3 : R.string.f49213kc2);
        o.f(string, "getString(...)");
        if (!ho.b.a()) {
            if (!eo.h.c(31) || a3.f181960a.getApplicationInfo().targetSdkVersion < 31) {
                remoteViews = new RemoteViews(a3.f181961b, R.layout.d4p);
                remoteViews.setTextViewText(R.id.pjm, a3.f181964e.getString(R.string.f46466wp));
                remoteViews.setTextViewText(R.id.kfu, string);
            } else if (z17) {
                remoteViews = new RemoteViews(a3.f181961b, R.layout.f45587ed1);
                remoteViews.setTextViewText(R.id.kfu, string);
            } else {
                remoteViews = new RemoteViews(a3.f181961b, R.layout.f45586ed0);
                remoteViews.setTextViewText(R.id.pjm, a3.f181964e.getString(R.string.f46466wp));
                remoteViews.setTextViewText(R.id.kfu, string);
            }
            return remoteViews;
        }
        RemoteViews remoteViews2 = new RemoteViews(a3.f181961b, R.layout.d4o);
        u0 u0Var = (u0) n0.c(u0.class);
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
        String strH1 = d3VarN != null ? d3VarN.h1() : null;
        ((o53.a) u0Var).getClass();
        String strC = x1.c(strH1);
        ((w) ((c0) n0.c(c0.class))).getClass();
        Bitmap bitmapB = com.tencent.mm.modelavatar.g.b(str, false, 20, null);
        remoteViews2.setTextViewText(R.id.f42515kg0, strC);
        remoteViews2.setTextViewText(R.id.kg7, string);
        remoteViews2.setImageViewBitmap(R.id.kfq, bitmapB);
        remoteViews2.setImageViewResource(R.id.pjk, R.drawable.btt);
        remoteViews2.setImageViewResource(R.id.kfv, z16 ? R.drawable.btp : R.drawable.btq);
        return remoteViews2;
    }

    public final void c() {
        Intent intent;
        Object objM311constructorimpl;
        Object objM311constructorimpl2;
        m2.o("MicroMsg.ILinkVoIPNotificationHelper", "refreshService isBindVoIPForegroundService " + f278565b, new Object[0]);
        if (!eo.h.c(26) || f278566c || (intent = f278567d) == null || intent == null) {
            return;
        }
        boolean booleanExtra = intent.getBooleanExtra("Voip_VideoCall", false);
        if (booleanExtra) {
            ((g70.f) ((j) n0.c(j.class))).getClass();
            if (!u.h(a3.f181960a, "android.permission.CAMERA", "android.permission.RECORD_AUDIO")) {
                return;
            }
        }
        if (!booleanExtra) {
            ((g70.f) ((j) n0.c(j.class))).getClass();
            if (!u.h(a3.f181960a, "android.permission.RECORD_AUDIO")) {
                return;
            }
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            a3.f181960a.startService(f278567d);
            f278565b = true;
            objM311constructorimpl = Result.m311constructorimpl(Boolean.TRUE);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl == null) {
            return;
        }
        m2.e("MicroMsg.ILinkVoIPNotificationHelper", "refreshService: startService err", thM314exceptionOrNullimpl);
        try {
            a3.f181960a.startForegroundService(f278567d);
            f278565b = true;
            objM311constructorimpl2 = Result.m311constructorimpl(f0.f319900a);
        } catch (Throwable th7) {
            Result.Companion companion3 = Result.INSTANCE;
            objM311constructorimpl2 = Result.m311constructorimpl(ResultKt.createFailure(th7));
        }
        Throwable thM314exceptionOrNullimpl2 = Result.m314exceptionOrNullimpl(objM311constructorimpl2);
        if (thM314exceptionOrNullimpl2 != null) {
            m2.e("MicroMsg.ILinkVoIPNotificationHelper", "refreshService: startForegroundService err", thM314exceptionOrNullimpl2);
        }
        f278565b = false;
    }
}
