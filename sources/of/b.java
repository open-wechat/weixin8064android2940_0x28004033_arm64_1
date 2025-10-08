package of;

import android.widget.EditText;
import com.tencent.mm.plugin.appbrand.widget.input.o3;
import com.tencent.mm.plugin.appbrand.widget.input.t3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public class b implements o3 {

    /* renamed from: a */
    public final /* synthetic */ h f319225a;

    public b(h hVar) {
        this.f319225a = hVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o3
    public void a(int i16) {
        h hVar = this.f319225a;
        t3 t3Var = hVar.f319248c;
        if (t3Var == null) {
            return;
        }
        int minimumHeight = t3Var.getMinimumHeight();
        final int i17 = i16 - minimumHeight;
        m2.j("WebViewExtendTextAreaClient", "OnHeightChangedListener, totalHeight: %d, lateSavedKeyboardPanelHeight: %d, currentKeyboardPanelHeight: %d", Integer.valueOf(i16), Integer.valueOf(hVar.f319250e), Integer.valueOf(minimumHeight));
        if (minimumHeight == 0 || hVar.f319250e == minimumHeight) {
            return;
        }
        hVar.f319250e = minimumHeight;
        hVar.f319251f = i16;
        ze.c.f444400a.a(hVar.f319246a.a(), hVar.f319246a.b(), new ze.b(i16, hVar.c(i16), Integer.valueOf(hVar.f319253h), new di5.a() { // from class: of.b$$a
            @Override // di5.a
            public final Object invoke() {
                b bVar = this.f319226d;
                bVar.getClass();
                int i18 = i17;
                bVar.f319225a.onKeyboardHeightChanged(i18 > 0, i18, false);
                return null;
            }
        }));
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o3
    public EditText b() {
        return this.f319225a.f319249d;
    }
}
