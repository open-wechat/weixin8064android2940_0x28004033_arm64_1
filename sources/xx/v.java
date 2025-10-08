package xx;

import com.tencent.mm.ui.widget.dialog.r3;
import oh5.f0;

/* loaded from: classes.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f428169d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar) {
        super(0);
        this.f428169d = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        r3 r3Var;
        t tVar = this.f428169d.f428171b;
        if (tVar != null && (r3Var = ((s) tVar).f428165b) != null) {
            r3Var.dismiss();
        }
        return f0.f319900a;
    }
}
