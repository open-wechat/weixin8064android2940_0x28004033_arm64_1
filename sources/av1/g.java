package av1;

import android.content.Context;
import com.google.android.gms.common.util.GmsVersion;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.emojicapture.api.EmojiCaptureReporter;
import com.tencent.mm.plugin.mmsight.model.CaptureMMProxy;
import com.tencent.mm.sdk.platformtools.e4;
import v63.f0;
import v63.w;

/* loaded from: classes10.dex */
public final class g implements vu1.a {

    /* renamed from: a, reason: collision with root package name */
    public final Context f9541a;

    /* renamed from: b, reason: collision with root package name */
    public final vu1.b f9542b;

    /* renamed from: c, reason: collision with root package name */
    public final cv1.h f9543c;

    /* renamed from: d, reason: collision with root package name */
    public final EmojiCaptureReporter f9544d;

    /* renamed from: e, reason: collision with root package name */
    public b f9545e;

    /* renamed from: f, reason: collision with root package name */
    public long f9546f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f9547g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f9548h;

    /* renamed from: i, reason: collision with root package name */
    public String f9549i;

    /* renamed from: j, reason: collision with root package name */
    public final yu1.b f9550j;

    /* renamed from: k, reason: collision with root package name */
    public final or4.k f9551k;

    /* renamed from: l, reason: collision with root package name */
    public final bv1.f f9552l;

    /* renamed from: m, reason: collision with root package name */
    public final e4 f9553m;

    public g(Context context, vu1.b view, VideoTransPara videoPara, cv1.h uiNavigation, EmojiCaptureReporter reporter) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(videoPara, "videoPara");
        kotlin.jvm.internal.o.g(uiNavigation, "uiNavigation");
        kotlin.jvm.internal.o.g(reporter, "reporter");
        this.f9541a = context;
        this.f9542b = view;
        this.f9543c = uiNavigation;
        this.f9544d = reporter;
        this.f9545e = b.f9532d;
        yu1.b bVar = new yu1.b();
        this.f9550j = bVar;
        or4.k kVar = new or4.k(context);
        this.f9551k = kVar;
        this.f9552l = new bv1.f(new f(this));
        this.f9553m = new e4(new e(this), true);
        CaptureMMProxy.createProxy(new CaptureMMProxy(kVar));
        kVar.a(a.f9531d);
        int i16 = xu1.o.f427660d;
        videoPara.f66753d = i16;
        videoPara.f66754e = i16;
        videoPara.f66756g = GmsVersion.VERSION_LONGHORN;
        f0 f0Var = w.f379439d;
        f0Var.f379372d = GmsVersion.VERSION_LONGHORN;
        f0Var.f379370b = videoPara;
        bVar.f439720a = reporter.G;
        bVar.f439721b = reporter.f93041d;
    }
}
