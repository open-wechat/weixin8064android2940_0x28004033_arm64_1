package qt2;

import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;

/* loaded from: classes10.dex */
public class z3 implements y45.l3 {

    /* renamed from: a */
    public final /* synthetic */ a4 f340113a;

    public z3(a4 a4Var) {
        this.f340113a = a4Var;
    }

    @Override // y45.l3
    public void a() {
        a4 a4Var = this.f340113a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewUI", "onLongPress down %d", a4Var.f339726d.f130184p);
        ImagePreviewUI imagePreviewUI = a4Var.f339726d;
        s2 s2Var = imagePreviewUI.f130176f;
        zy0.c cVarJ = s2Var.j(imagePreviewUI.f130184p.intValue());
        if (cVarJ != null) {
            zy0.b bVar = (zy0.b) cVarJ;
            if (!((az0.p) bVar.a(az0.p.class)).k()) {
                bVar.c();
                s2Var.f340023v = true;
                return;
            }
        }
        s2Var.f340023v = false;
    }

    @Override // y45.l3
    public void b() {
        a4 a4Var = this.f340113a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewUI", "onLongPress up %d", a4Var.f339726d.f130184p);
        ImagePreviewUI imagePreviewUI = a4Var.f339726d;
        s2 s2Var = imagePreviewUI.f130176f;
        zy0.c cVarJ = s2Var.j(imagePreviewUI.f130184p.intValue());
        if (cVarJ == null || !s2Var.f340023v) {
            return;
        }
        ((zy0.b) cVarJ).b();
        s2Var.f340023v = false;
    }
}
