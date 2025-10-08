package ac1;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.appbrand.shortlink.AbsWxaShortLinkLauncher$WxaShortLinkLaunchParams;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f2342a;

    static {
        Pattern patternCompile = Pattern.compile("^mp://\\w+");
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        f2342a = patternCompile;
    }

    public abstract v a();

    public abstract void b(Context context, AbsWxaShortLinkLauncher$WxaShortLinkLaunchParams absWxaShortLinkLauncher$WxaShortLinkLaunchParams, di5.l lVar);

    public void c(Activity ctx, String url, boolean z16) {
        kotlin.jvm.internal.o.g(ctx, "ctx");
        kotlin.jvm.internal.o.g(url, "url");
    }

    public abstract boolean d(Activity activity, boolean z16);

    public void e(Activity ctx, String url) {
        kotlin.jvm.internal.o.g(ctx, "ctx");
        kotlin.jvm.internal.o.g(url, "url");
    }
}
