package cc2;

import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;
import pp2.za;
import wq4.nv1;
import wq4.sv1;

/* loaded from: classes.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f22125d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sv1 f22126e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nv1 f22127f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f22128g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ za f22129h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(MMActivity mMActivity, sv1 sv1Var, nv1 nv1Var, boolean z16, za zaVar) {
        super(0);
        this.f22125d = mMActivity;
        this.f22126e = sv1Var;
        this.f22127f = nv1Var;
        this.f22128g = z16;
        this.f22129h = zaVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        g2.f22260l.a(this.f22125d, this.f22126e, "showNoticeListWidget", this.f22127f, this.f22128g);
        com.tencent.mm.ui.widget.dialog.o3 o3Var = ((com.tencent.mm.plugin.finder.profile.widget.b4) this.f22129h).f117638k;
        if (o3Var != null) {
            o3Var.z();
        }
        return oh5.f0.f319900a;
    }
}
