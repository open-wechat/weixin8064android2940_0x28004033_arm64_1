package ap2;

import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public final class f implements com.tencent.mm.ui.widget.picker.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.picker.b0 f8511a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextView f8512b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w f8513c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f8514d;

    public f(com.tencent.mm.ui.widget.picker.b0 b0Var, TextView textView, w wVar, int i16) {
        this.f8511a = b0Var;
        this.f8512b = textView;
        this.f8513c = wVar;
        this.f8514d = i16;
    }

    @Override // com.tencent.mm.ui.widget.picker.z
    public void onResult(boolean z16, Object obj, Object obj2) {
        com.tencent.mm.ui.widget.picker.b0 b0Var = this.f8511a;
        b0Var.d();
        w wVar = this.f8513c;
        if (z16) {
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.CharSequence");
            CharSequence charSequence = (CharSequence) obj;
            this.f8512b.setText(charSequence);
            ((r) wVar.f8566e.get(this.f8514d)).f8557b.f8560b = x8.O(charSequence.subSequence(0, charSequence.length() - 2).toString(), 0);
        }
        wVar.f8573o = b0Var.b();
    }
}
