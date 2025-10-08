package of;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.plugin.appbrand.page.ha;
import com.tencent.mm.plugin.appbrand.widget.input.t5;

/* loaded from: classes12.dex */
public class a implements t5 {

    /* renamed from: a */
    public final /* synthetic */ h f319224a;

    public a(h hVar) {
        this.f319224a = hVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t5
    public void a(boolean z16) {
        ((c) this.f319224a.f319259n).a(z16);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t5
    public int b() {
        return this.f319224a.f319251f;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t5
    public void d(int i16) {
        ((c) this.f319224a.f319259n).d(i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t5
    public Activity getActivity() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t5
    public View getContentView() {
        h hVar = this.f319224a;
        ha haVar = hVar.f319246a;
        if (haVar == null || haVar.a() == null || hVar.f319246a.a().getContentView() == null) {
            return null;
        }
        return hVar.f319246a.a().getContentView();
    }
}
