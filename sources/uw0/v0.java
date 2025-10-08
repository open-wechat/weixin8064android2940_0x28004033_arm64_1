package uw0;

import android.content.res.Resources;
import androidx.recyclerview.widget.h3;

/* loaded from: classes13.dex */
public final class v0 implements y45.u1 {

    /* renamed from: a */
    public final /* synthetic */ y0 f376392a;

    /* renamed from: b */
    public final /* synthetic */ h3 f376393b;

    /* renamed from: c */
    public final /* synthetic */ int f376394c;

    public v0(y0 y0Var, h3 h3Var, int i16) {
        this.f376392a = y0Var;
        this.f376393b = h3Var;
        this.f376394c = i16;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) throws Resources.NotFoundException {
        this.f376392a.w(z16, this.f376393b, this.f376394c);
    }
}
