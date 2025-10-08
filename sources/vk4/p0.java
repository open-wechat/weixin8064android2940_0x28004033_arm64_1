package vk4;

import com.tencent.mm.R;
import com.tencent.mm.app.MMBugReportContents;
import com.tencent.mm.app.MMCrashReportContents;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.w9;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public abstract class p0 {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f384078a = {w9.a(R.string.fyt), w9.a(R.string.fyx), w9.a(R.string.fyr)};

    /* renamed from: b, reason: collision with root package name */
    public static Pattern f384079b = null;

    /* renamed from: c, reason: collision with root package name */
    public static String f384080c = null;

    /* renamed from: d, reason: collision with root package name */
    public static Boolean f384081d = null;

    public static void a(String str) {
        MMCrashReportContents.Q.e(str);
        MMBugReportContents.f50583l.f50739l.e(str);
        r4.G().putString("webview_url_prefs_url", str);
    }
}
