package m51;

import android.view.View;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.widget.input.t3;
import com.tencent.mm.sdk.platformtools.f8;

/* loaded from: classes8.dex */
public class l extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p5 f302633h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f302634i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ m f302635j;

    public l(m mVar, p5 p5Var, boolean z16) {
        this.f302635j = mVar;
        this.f302633h = p5Var;
        this.f302634i = z16;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        this.f302635j.getClass();
        com.tencent.mm.plugin.appbrand.widget.input.r rVar = com.tencent.mm.plugin.appbrand.widget.input.r.f86375b;
        p5 p5Var = this.f302633h;
        rVar.c(p5Var.L);
        View contentView = p5Var.L.getContentView();
        if (this.f302634i) {
            t3 t3VarG = t3.G(contentView, null, p5Var.d1());
            if (t3VarG != null) {
                t3VarG.setShowDoneButton(false);
            }
            contentView.requestFocus();
        }
        return null;
    }
}
