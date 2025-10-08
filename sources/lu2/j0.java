package lu2;

import android.view.MenuItem;
import org.json.JSONException;
import rg0.j1;
import tw4.t4;

/* loaded from: classes9.dex */
public class j0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f300661d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f300662e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f300663f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x f300664g;

    public j0(x xVar, long j16, boolean z16, int i16) {
        this.f300664g = xVar;
        this.f300661d = j16;
        this.f300662e = z16;
        this.f300663f = i16;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        if (menuItem.getItemId() == 11) {
            x xVar = this.f300664g;
            j1.d().g(new eu2.u(xVar.S, this.f300661d, this.f300662e));
            xVar.x(this.f300663f, 2);
        }
    }
}
