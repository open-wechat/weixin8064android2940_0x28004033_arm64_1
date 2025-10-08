package pk0;

import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import com.tencent.mm.sdk.platformtools.a3;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f327963d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qk0.d f327964e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f327965f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ double f327966g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(c0 c0Var, qk0.d dVar, double d16, double d17) {
        super(0);
        this.f327963d = c0Var;
        this.f327964e = dVar;
        this.f327965f = d16;
        this.f327966g = d17;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        for (MagicSclViewContainer magicSclViewContainer : c0.i0(this.f327963d, this.f327964e, cl0.b.f24607d)) {
            magicSclViewContainer.getLocationInWindow(new int[2]);
            double dC = is4.a.c(a3.f181960a, (int) (r2[1] - this.f327965f));
            nk0.x frameSet = magicSclViewContainer.getFrameSet();
            if (frameSet != null) {
                frameSet.g(this.f327966g, dC);
            }
        }
        return oh5.f0.f319900a;
    }
}
