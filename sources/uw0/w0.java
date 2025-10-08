package uw0;

import android.content.res.Resources;
import androidx.recyclerview.widget.h3;

/* loaded from: classes13.dex */
public final class w0 implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y0 f376397a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h3 f376398b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f376399c;

    public w0(y0 y0Var, h3 h3Var, int i16) {
        this.f376397a = y0Var;
        this.f376398b = h3Var;
        this.f376399c = i16;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) throws Resources.NotFoundException {
        this.f376397a.w(z16, this.f376398b, this.f376399c);
    }
}
