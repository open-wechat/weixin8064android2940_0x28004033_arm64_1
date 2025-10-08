package nn5;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class c extends f {

    /* renamed from: g, reason: collision with root package name */
    public final Map f312914g;

    public c(j jVar, String str) {
        super(jVar, str);
        this.f312914g = new HashMap();
    }

    public void d(String str, String str2) {
        Map map = this.f312914g;
        if (!str.startsWith("oauth_") && !str.equals("scope")) {
            throw new IllegalArgumentException(String.format("OAuth parameters must either be '%s' or start with '%s'", "scope", "oauth_"));
        }
        ((HashMap) map).put(str, str2);
    }

    public String toString() {
        return String.format("@OAuthRequest(%s, %s)", this.f312919b, this.f312918a);
    }
}
