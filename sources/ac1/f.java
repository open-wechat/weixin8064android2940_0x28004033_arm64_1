package ac1;

import android.app.Activity;
import com.tencent.mm.plugin.appbrand.shortlink.AbsWxaShortLinkLauncher$WxaShortLinkLaunchParams;
import com.tencent.mm.plugin.appbrand.shortlink.cgi.WxaShortLinkInfo;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f2290d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f2291e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WxaShortLinkInfo f2292f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f2293g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f2294h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(m mVar, Activity activity, WxaShortLinkInfo wxaShortLinkInfo, String str, di5.l lVar) {
        super(0);
        this.f2290d = mVar;
        this.f2291e = activity;
        this.f2292f = wxaShortLinkInfo;
        this.f2293g = str;
        this.f2294h = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        WxaShortLinkInfo wxaShortLinkInfo = this.f2292f;
        AbsWxaShortLinkLauncher$WxaShortLinkLaunchParams absWxaShortLinkLauncher$WxaShortLinkLaunchParams = new AbsWxaShortLinkLauncher$WxaShortLinkLaunchParams(wxaShortLinkInfo.f83679d, wxaShortLinkInfo.f83681f, wxaShortLinkInfo.f83682g, wxaShortLinkInfo.f83683h, this.f2293g, "");
        Pattern pattern = m.f2342a;
        m mVar = this.f2290d;
        mVar.getClass();
        Activity activity = this.f2291e;
        mVar.b(activity, absWxaShortLinkLauncher$WxaShortLinkLaunchParams, new b(mVar, activity, absWxaShortLinkLauncher$WxaShortLinkLaunchParams, this.f2294h));
        return oh5.f0.f319900a;
    }
}
