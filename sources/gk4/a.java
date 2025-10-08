package gk4;

import com.tencent.mm.sdk.platformtools.m2;
import gj4.m;
import java.util.HashMap;
import yb0.r2;
import yb0.y2;

/* loaded from: classes6.dex */
public final class a implements y2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f247930a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r2 f247931b;

    public a(b bVar, r2 r2Var) {
        this.f247930a = bVar;
        this.f247931b = r2Var;
    }

    public void a(int i16, int i17) {
        boolean z16;
        int i18 = this.f247930a.f247932a;
        if (i18 != i16) {
            m2.s("MicroMsg.WebViewExtEventHandler", "checkWebViewIdValid failed %s, %s", Integer.valueOf(i18), Integer.valueOf(i16));
            z16 = false;
        } else {
            z16 = true;
        }
        if (z16) {
            m2.j("MicroMsg.WebViewExtEventHandler", "onImageViewPositionChanged dispatchEvent webViewId: " + i16 + ", pos: " + i17, null);
            HashMap map = new HashMap();
            map.put(oa.b.INDEX, Integer.valueOf(i17));
            ((m) this.f247931b).n("onImagePreviewChanged", map);
        }
    }
}
