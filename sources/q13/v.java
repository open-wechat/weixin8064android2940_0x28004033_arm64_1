package q13;

import com.tencent.mm.ui.widget.picker.b0;

/* loaded from: classes10.dex */
public class v implements com.tencent.mm.ui.widget.picker.z {

    /* renamed from: a */
    public final /* synthetic */ b0 f332293a;

    /* renamed from: b */
    public final /* synthetic */ w f332294b;

    public v(w wVar, b0 b0Var) {
        this.f332294b = wVar;
        this.f332293a = b0Var;
    }

    @Override // com.tencent.mm.ui.widget.picker.z
    public void onResult(boolean z16, Object obj, Object obj2) {
        b0 b0Var = this.f332293a;
        b0Var.d();
        w wVar = this.f332294b;
        if (z16) {
            wVar.f332296e.f136374w.setText((CharSequence) obj);
        }
        wVar.f332296e.f136376y = b0Var.b();
    }
}
