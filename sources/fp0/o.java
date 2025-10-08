package fp0;

import android.view.View;
import com.tencent.mm.R;
import rq0.pb;

/* loaded from: classes6.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ u f232544d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(u uVar) {
        super(1);
        this.f232544d = uVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        u uVar = this.f232544d;
        i iVar = uVar.U;
        boolean z16 = false;
        if (iVar != null) {
            h hVar = (h) iVar;
            if (uVar.getUserActed$plugin_mj_template_release()) {
                pb pbVarL3 = hVar.f232536b.L3();
                kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
                String string = uVar.getContext().getString(R.string.lm6);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                pbVarL3.l4(string, null);
            }
            uVar.D = false;
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
