package t42;

import android.os.Looper;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import wq4.w26;

/* loaded from: classes2.dex */
public class t3 extends b52.h {

    /* renamed from: y, reason: collision with root package name */
    public static final HashMap f361248y = new HashMap();

    /* renamed from: v, reason: collision with root package name */
    public final String f361249v = "Finder.FeedJumperCombinationLayoutObserver";

    /* renamed from: w, reason: collision with root package name */
    public final Map f361250w = new LinkedHashMap();

    /* renamed from: x, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f361251x = new com.tencent.mm.sdk.platformtools.q3(Looper.myLooper());

    public final void F(long j16, int i16) {
        f361248y.put(Long.valueOf(j16), Integer.valueOf(i16));
    }

    @Override // b52.h
    public String j() {
        return this.f361249v;
    }

    @Override // b52.h
    public boolean l(y42.l0 infoEx) {
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01dd  */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1, types: [int] */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    @Override // b52.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void p(com.tencent.mm.plugin.finder.model.BaseFinderFeed r28, c75.s0 r29, android.view.View r30, y42.l0 r31, java.lang.String r32) {
        /*
            Method dump skipped, instructions count: 573
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t42.t3.p(com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.s0, android.view.View, y42.l0, java.lang.String):void");
    }

    @Override // b52.h
    public void u(c75.s0 holder, View jumpView, y42.l0 infoEx) throws JSONException {
        y42.l0 l0Var;
        BaseFinderFeed baseFinderFeed;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.u(holder, jumpView, infoEx);
        BaseFinderFeed baseFinderFeed2 = infoEx.f429616f;
        long itemId = -1;
        Object obj = f361248y.get(Long.valueOf(baseFinderFeed2 != null ? baseFinderFeed2.getItemId() : -1L));
        if (obj == null) {
            obj = -1;
        }
        b52.h hVar = (b52.h) ((LinkedHashMap) this.f361250w).get(Integer.valueOf(((Number) obj).intValue()));
        b52.h hVar2 = hVar != null ? hVar.f12664p : null;
        if (hVar != null && (l0Var = hVar.f12658g) != null && (baseFinderFeed = l0Var.f429616f) != null) {
            itemId = baseFinderFeed.getItemId();
        }
        long j16 = itemId;
        if (hVar2 != null) {
            w26 w26Var = hVar2.f12660i;
            int integer = w26Var != null ? w26Var.getInteger(11) : 0;
            com.tencent.mm.sdk.platformtools.q3 q3Var = this.f361251x;
            q3Var.removeCallbacksAndMessages(null);
            q3Var.postDelayed(new s3(hVar, hVar2, this, j16), integer * 1000);
        }
    }

    @Override // b52.h
    public void v(c75.s0 holder, View jumpView, y42.l0 infoEx) throws JSONException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.v(holder, jumpView, infoEx);
        this.f361251x.removeCallbacksAndMessages(null);
    }
}
