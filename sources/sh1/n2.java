package sh1;

import android.widget.TextView;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.PackageManagerUI;

/* loaded from: classes7.dex */
public final class n2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f356316d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f356317e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ PackageManagerUI f356318f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f356319g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.g f356320h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ph1.h1 f356321i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(com.tencent.mm.ui.widget.dialog.r3 r3Var, int i16, PackageManagerUI packageManagerUI, String str, com.tencent.wechat.aff.affroam.g gVar, ph1.h1 h1Var) {
        super(0);
        this.f356316d = r3Var;
        this.f356317e = i16;
        this.f356318f = packageManagerUI;
        this.f356319g = str;
        this.f356320h = gVar;
        this.f356321i = h1Var;
    }

    @Override // di5.a
    public Object invoke() {
        this.f356316d.hide();
        ((com.tencent.mm.plugin.backup.roambackup.o1) ((tt.x) bv4.n0.c(tt.x.class))).ga("packagesUpdated", "");
        if (this.f356317e == 0) {
            PackageManagerUI packageManagerUI = this.f356318f;
            TextView textView = packageManagerUI.f87422g;
            if (textView == null) {
                kotlin.jvm.internal.o.o("nameTv");
                throw null;
            }
            textView.setText(this.f356319g);
            com.tencent.wechat.aff.affroam.g gVar = this.f356320h;
            if (gVar == null && (gVar = packageManagerUI.f87421f) == null) {
                kotlin.jvm.internal.o.o("pkgInfo");
                throw null;
            }
            packageManagerUI.f87421f = gVar;
            this.f356321i.hide();
        }
        return oh5.f0.f319900a;
    }
}
