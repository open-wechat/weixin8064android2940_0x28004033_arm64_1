package vc;

import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class n implements m {

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f380925b = Pattern.compile("^<<//([a-z]{0,10})//>>");

    /* renamed from: a, reason: collision with root package name */
    public final l f380926a;

    public n(l lVar) {
        this.f380926a = lVar;
    }

    public String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Matcher matcher = f380925b.matcher(str);
        String strGroup = matcher.find() ? matcher.group(1) : null;
        if (strGroup == null) {
            return null;
        }
        return this.f380926a.f380919b.a(str.replaceFirst("^<<//([a-z]{0,10})//>>", ""), strGroup.equals("sync"));
    }
}
