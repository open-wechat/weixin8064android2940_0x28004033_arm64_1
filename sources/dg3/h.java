package dg3;

import android.widget.TextView;
import com.tencent.mm.plugin.messenger.foundation.u1;
import nt0.y7;
import r53.i3;
import rg0.j1;

/* loaded from: classes3.dex */
public final class h implements y7 {

    /* renamed from: a */
    public final /* synthetic */ k f211171a;

    /* renamed from: b */
    public final /* synthetic */ String f211172b;

    public h(k kVar, String str) {
        this.f211171a = kVar;
        this.f211172b = str;
    }

    @Override // nt0.y7
    public final void a(String str, boolean z16) {
        k kVar = this.f211171a;
        if (!z16) {
            ((TextView) ((oh5.n) kVar.f211176e).getValue()).setText(this.f211172b);
        } else {
            ((TextView) ((oh5.n) kVar.f211176e).getValue()).setText(((u1) ((i3) j1.s(i3.class))).fa().n(str, true).S0());
        }
    }
}
