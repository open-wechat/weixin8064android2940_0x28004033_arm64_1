package h52;

import b45.u5;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import p53.s1;
import p53.z0;

/* loaded from: classes3.dex */
public final class f implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a */
    public final /* synthetic */ String f259121a;

    /* renamed from: b */
    public final /* synthetic */ i f259122b;

    public f(String str, i iVar) {
        this.f259121a = str;
        this.f259122b = iVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        if (z16) {
            lq4.b.f299301a.a(this.f259121a, str, 0);
            z0 z0VarA = s1.a();
            i iVar = this.f259122b;
            ((u5) z0VarA).ya(iVar.f259125a, this.f259121a, iVar.f259126b, 0, "", "", null);
            MMActivity mMActivity = iVar.f259125a;
            com.tencent.mm.ui.widget.snackbar.j.b(mMActivity.getString(R.string.fw6), null, mMActivity, null, null);
        }
    }
}
