package xe;

import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebResourceResponse;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f422835a = new LinkedList();

    public void a(c cVar) {
        String strB = cVar.b();
        this.f422835a.add(new Pair(cVar, TextUtils.isEmpty(strB) ? null : Pattern.compile(strB)));
    }

    public WebResourceResponse b(String str) {
        WebResourceResponse webResourceResponseA;
        Iterator it = this.f422835a.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            c cVar = (c) pair.first;
            Pattern pattern = (Pattern) pair.second;
            if (pattern != null && pattern.matcher(str).matches() && (webResourceResponseA = cVar.a(str)) != null) {
                return webResourceResponseA;
            }
        }
        return null;
    }
}
