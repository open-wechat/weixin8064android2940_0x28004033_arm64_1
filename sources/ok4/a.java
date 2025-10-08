package ok4;

import com.tencent.mm.plugin.webview.ui.tools.newjsapi.y4;
import gj4.i;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.q;
import ph5.c0;

/* loaded from: classes.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f320352d = new a();

    public a() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = i.f247392a;
        List<jj4.a> listI = c0.i(f.f320358d, c.f320354d, y4.f176528d);
        HashMap map = new HashMap();
        for (jj4.a aVar : listI) {
            map.put(aVar.c(), aVar);
        }
        return map;
    }
}
