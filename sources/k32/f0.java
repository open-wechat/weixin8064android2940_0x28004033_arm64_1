package k32;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes.dex */
public final class f0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.y f286001d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f286002e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f286003f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f286004g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g0 f286005h;

    public f0(androidx.lifecycle.y yVar, int i16, long j16, String str, g0 g0Var) {
        this.f286001d = yVar;
        this.f286002e = i16;
        this.f286003f = j16;
        this.f286004g = str;
        this.f286005h = g0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            h0.f286013e.s(this.f286001d, this.f286002e, this.f286003f, this.f286004g, this.f286005h);
        }
    }
}
