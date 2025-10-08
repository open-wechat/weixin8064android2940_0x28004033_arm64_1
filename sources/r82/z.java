package r82;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;

/* loaded from: classes3.dex */
public final class z extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f343345d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(o2 o2Var) {
        super(1);
        this.f343345d = o2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            o2 o2Var = this.f343345d;
            Context contextB3 = o2Var.B3();
            int i16 = c4.f198366n;
            b4 b4Var = new b4(contextB3);
            b4Var.f198353c = o2Var.B3().getString(R.string.mnc);
            b4Var.c();
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveKTVSingController", "stop play song failed", null);
        }
        return oh5.f0.f319900a;
    }
}
