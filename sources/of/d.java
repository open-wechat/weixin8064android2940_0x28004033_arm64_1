package of;

import com.tencent.mm.plugin.appbrand.widget.input.n3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public class d implements n3 {

    /* renamed from: a */
    public final /* synthetic */ h f319235a;

    public d(h hVar) {
        this.f319235a = hVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.n3
    public void a(boolean z16) {
        Boolean boolValueOf = Boolean.valueOf(z16);
        h hVar = this.f319235a;
        m2.j("WebViewExtendTextAreaClient", "onInputDone#onShowKeyboard, fromDoneButton: %b, confirmHold: %b", boolValueOf, Boolean.valueOf(hVar.f319256k));
        hVar.a(false);
    }
}
