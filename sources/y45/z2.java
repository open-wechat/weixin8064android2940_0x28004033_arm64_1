package y45;

/* loaded from: classes12.dex */
public class z2 implements com.tencent.mm.ui.tools.e4 {

    /* renamed from: a */
    public final /* synthetic */ a3 f429974a;

    public z2(a3 a3Var) {
        this.f429974a = a3Var;
    }

    @Override // com.tencent.mm.ui.tools.e4
    public void a() {
        onAnimationEnd();
    }

    @Override // com.tencent.mm.ui.tools.e4
    public void b() {
    }

    @Override // com.tencent.mm.ui.tools.e4
    public void onAnimationEnd() {
        this.f429974a.f429771e.f429779d.f198043u = true;
        com.tencent.mm.sdk.platformtools.x3.h(new y2(this));
    }

    @Override // com.tencent.mm.ui.tools.e4
    public void onAnimationStart() {
    }
}
