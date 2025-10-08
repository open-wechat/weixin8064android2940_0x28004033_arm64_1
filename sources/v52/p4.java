package v52;

import android.view.animation.DecelerateInterpolator;
import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;
import com.tencent.mm.plugin.finder.ui.i6;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class p4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveViewCallback f378612d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f378613e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(FinderLiveViewCallback finderLiveViewCallback, boolean z16) {
        super(0);
        this.f378612d = finderLiveViewCallback;
        this.f378613e = z16;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        FinderLiveViewCallback finderLiveViewCallback = this.f378612d;
        if (!finderLiveViewCallback.f105641J) {
            StringBuilder sb6 = new StringBuilder("#setNewGuide isRealHistory=");
            boolean z16 = this.f378613e;
            sb6.append(z16);
            sb6.append(" scroll, cur data pos:");
            sb6.append(finderLiveViewCallback.f105655t.f378680f);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveViewCallback", sb6.toString(), null);
            FinderLiveViewCallback.N = z16 ? 1 : 2;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveViewCallback", "#detachSnapHelperToRV", null);
            ((i6) ((oh5.n) finderLiveViewCallback.f105651p).getValue()).b(null);
            finderLiveViewCallback.f105652q.a1(0, z16 ? -finderLiveViewCallback.f105661z : finderLiveViewCallback.A, new DecelerateInterpolator());
            ah0.v.T(100L, new o4(z16, finderLiveViewCallback));
            finderLiveViewCallback.s(!z16, true);
        }
        return oh5.f0.f319900a;
    }
}
