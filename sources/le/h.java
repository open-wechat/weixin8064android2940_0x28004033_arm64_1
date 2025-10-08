package le;

import android.widget.EditText;
import com.tencent.mm.plugin.appbrand.widget.input.o3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class h implements o3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f297896a;

    public h(m mVar) {
        this.f297896a = mVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o3
    public void a(int i16) {
        m mVar = this.f297896a;
        e eVar = mVar.f297904c;
        if (eVar == null) {
            return;
        }
        int iE = eVar.e();
        m2.j("WebViewExtendInputClient", "OnHeightChangedListener, totalHeight: %d, lateSavedKeyboardPanelHeight: %d, currentKeyboardPanelHeight: %d", Integer.valueOf(i16), Integer.valueOf(mVar.f297906e), Integer.valueOf(iE));
        if (mVar.f297906e != iE) {
            mVar.f297906e = iE;
            mVar.e(null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o3
    public EditText b() {
        EditText editText = this.f297896a.f297905d;
        kotlin.jvm.internal.o.d(editText);
        return editText;
    }
}
