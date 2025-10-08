package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectPackageUI;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class f5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f356223d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f356224e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.g f356225f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SelectPackageUI f356226g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f356227h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f356228i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(com.tencent.mm.ui.widget.dialog.r3 r3Var, int i16, com.tencent.wechat.aff.affroam.g gVar, SelectPackageUI selectPackageUI, int i17, long j16) {
        super(0);
        this.f356223d = r3Var;
        this.f356224e = i16;
        this.f356225f = gVar;
        this.f356226g = selectPackageUI;
        this.f356227h = i17;
        this.f356228i = j16;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.wechat.aff.affroam.g gVar;
        this.f356223d.hide();
        if (this.f356224e == 0 && (gVar = this.f356225f) != null) {
            k4 k4Var = this.f356226g.f87451i;
            k4Var.getClass();
            Iterator it = k4Var.f356291e.iterator();
            int i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    break;
                }
                if (((com.tencent.wechat.aff.affroam.g) it.next()).f202440d == gVar.f202440d) {
                    break;
                }
                i16++;
            }
            if (i16 >= 0) {
                k4Var.f356291e.set(i16, gVar);
                k4Var.notifyItemChanged(i16);
            }
            if ((this.f356227h & 1) == 0) {
                ((rd5.t0) rd5.t0.f344539d).p(new d5(this.f356228i));
            } else {
                rd5.u0 u0Var = rd5.t0.f344539d;
                e5 e5Var = new e5(this.f356228i, this.f356227h, this.f356225f);
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.t(e5Var, 3000L, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
