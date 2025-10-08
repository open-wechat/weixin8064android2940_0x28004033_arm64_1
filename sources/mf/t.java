package mf;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.plugin.appbrand.page.ha;
import com.tencent.mm.plugin.appbrand.widget.input.t5;

/* loaded from: classes12.dex */
public final class t implements t5 {

    /* renamed from: a */
    public final /* synthetic */ b0 f304708a;

    public t(b0 b0Var) {
        this.f304708a = b0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t5
    public void a(boolean z16) {
        ((s) this.f304708a.f304642t).a(z16);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t5
    public int b() {
        return this.f304708a.f304631i;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t5
    public void d(int i16) {
        ((s) this.f304708a.f304642t).d(i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t5
    public Activity getActivity() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t5
    public View getContentView() {
        com.tencent.mm.plugin.appbrand.jsapi.t tVarA;
        ha haVar = this.f304708a.f304626d;
        if (haVar == null || (tVarA = haVar.a()) == null) {
            return null;
        }
        return tVarA.getContentView();
    }
}
