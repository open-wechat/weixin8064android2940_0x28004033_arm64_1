package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectContactUI;
import com.tencent.mm.ui.tools.j7;

/* loaded from: classes7.dex */
public final class c3 implements j7 {

    /* renamed from: d, reason: collision with root package name */
    public volatile String f356187d = "";

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f356188e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f356189f;

    public c3(SelectContactUI selectContactUI) {
        this.f356189f = selectContactUI;
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void I0() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void J1() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void O5() {
        this.f356188e = false;
        this.f356187d = "";
        d3 d3Var = this.f356189f.f87442u;
        if (d3Var != null) {
            d3Var.r();
        }
        d3 d3Var2 = this.f356189f.f87442u;
        if (d3Var2 != null) {
            d3Var2.notifyDataSetChanged();
        }
        ((rd5.t0) rd5.t0.f344539d).p(new b3(this, this.f356189f));
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void P4(String searchText) {
        kotlin.jvm.internal.o.g(searchText, "searchText");
        this.f356187d = searchText;
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void T2() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "onQuitSearch", null);
        SelectContactUI.K6(this.f356189f);
        this.f356188e = true;
    }

    @Override // com.tencent.mm.ui.tools.j7
    public boolean h5(String str) {
        return false;
    }
}
