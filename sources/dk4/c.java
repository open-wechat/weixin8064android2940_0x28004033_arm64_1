package dk4;

import android.graphics.drawable.Drawable;
import zj4.v;
import zj4.x;

/* loaded from: classes6.dex */
public final class c implements v {

    /* renamed from: a */
    public final /* synthetic */ x f212168a;

    /* renamed from: b */
    public final /* synthetic */ e f212169b;

    /* renamed from: c */
    public final /* synthetic */ int f212170c;

    public c(x xVar, e eVar, int i16) {
        this.f212168a = xVar;
        this.f212169b = eVar;
        this.f212170c = i16;
    }

    @Override // zj4.v
    public void a(Drawable drawable) {
        this.f212168a.f445356c = drawable;
        this.f212169b.notifyItemChanged(this.f212170c);
    }
}
