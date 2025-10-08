package ax4;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.jvm.internal.o;
import oh5.n;
import q25.v;

/* loaded from: classes.dex */
public final class k extends rb3.a {

    /* renamed from: d */
    public final oh5.g f10287d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f10287d = oh5.h.a(new g(this, activity));
    }

    @Override // rb3.a
    public qb3.f I3() {
        return (v) ((n) this.f10287d).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        String stringExtra = getIntent().getStringExtra("chatroomName");
        if (stringExtra == null) {
            stringExtra = "";
        }
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.l3(getActivity(), new i(stringExtra, this));
        }
        ft4.f fVarD32 = D3();
        if (fVarD32 != null) {
            fVarD32.r(getActivity(), new j(this));
        }
    }
}
