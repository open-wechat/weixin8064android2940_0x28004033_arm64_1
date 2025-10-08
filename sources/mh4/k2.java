package mh4;

import android.text.TextUtils;
import com.tencent.mm.repairer.config.search.RepairerConfigWebSearchPreloadWebView;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class k2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f305191d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f305192e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f305193f;

    public k2(boolean z16, int i16, boolean z17) {
        this.f305191d = z16;
        this.f305192e = i16;
        this.f305193f = z17;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (v55.c1.f378898a.g(new RepairerConfigWebSearchPreloadWebView()) != 1) {
            return;
        }
        String strF = l2.f(-1);
        Map mapB = l2.b(-1, this.f305191d, 0);
        HashMap map = (HashMap) mapB;
        map.put("sessionId", strF);
        map.put("inputMarginTop", "32");
        map.put("inputMarginLeftRight", "24");
        map.put("inputHeight", "48");
        map.put("isPreload", "1");
        StringBuilder sb6 = new StringBuilder();
        int i16 = this.f305192e;
        sb6.append(i16);
        sb6.append("");
        map.put("preloadForScene", sb6.toString());
        String strE = l2.e(mapB, 0);
        if (TextUtils.isEmpty(strE)) {
            return;
        }
        p2.a().b(strE, this.f305193f, i16);
    }
}
