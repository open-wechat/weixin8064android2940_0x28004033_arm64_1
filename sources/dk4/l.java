package dk4;

import android.graphics.drawable.Drawable;
import zj4.v;
import zj4.x;

/* loaded from: classes6.dex */
public final class l implements v {

    /* renamed from: a */
    public final /* synthetic */ x f212194a;

    /* renamed from: b */
    public final /* synthetic */ m f212195b;

    /* renamed from: c */
    public final /* synthetic */ int f212196c;

    public l(x xVar, m mVar, int i16) {
        this.f212194a = xVar;
        this.f212195b = mVar;
        this.f212196c = i16;
    }

    @Override // zj4.v
    public void a(Drawable drawable) {
        this.f212194a.f445356c = drawable;
        this.f212195b.notifyItemChanged(this.f212196c);
    }
}
