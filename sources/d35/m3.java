package d35;

import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes.dex */
public final class m3 implements com.tencent.mm.ui.contact.l4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s3 f207928a;

    public m3(s3 s3Var) {
        this.f207928a = s3Var;
    }

    @Override // com.tencent.mm.ui.contact.l4
    public void a() {
        s3 s3Var = this.f207928a;
        s3Var.K3().b().clearFocus();
        s3Var.K3().j().requestFocus();
        s3Var.K3().j().setVisibility(8);
        WxRecyclerView wxRecyclerViewK = s3Var.K3().k();
        if (wxRecyclerViewK != null) {
            wxRecyclerViewK.setImportantForAccessibility(0);
        }
        s3Var.E3();
    }

    @Override // com.tencent.mm.ui.contact.l4
    public void b() {
        this.f207928a.E3();
    }
}
