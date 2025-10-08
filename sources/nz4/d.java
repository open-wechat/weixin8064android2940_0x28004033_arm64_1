package nz4;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.handoff.model.AbsHandOffFile;

/* loaded from: classes6.dex */
public final class d extends ob3.a {

    /* renamed from: d */
    public AbsHandOffFile f315647d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new c(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        AbsHandOffFile absHandOffFile = this.f315647d;
        if (absHandOffFile != null) {
            ((mx2.i) bv4.n0.c(mx2.i.class)).j8(absHandOffFile);
        }
    }
}
