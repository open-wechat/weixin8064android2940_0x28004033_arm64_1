package h22;

import android.content.Context;
import android.view.MenuItem;
import org.json.JSONException;
import tw4.t4;
import wq4.bb2;

/* loaded from: classes2.dex */
public final class e implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f258433d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bb2 f258434e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f258435f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f258436g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f258437h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f258438i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f258439m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Context f258440n;

    public e(g gVar, bb2 bb2Var, long j16, String str, int i16, long j17, int i17, Context context) {
        this.f258433d = gVar;
        this.f258434e = bb2Var;
        this.f258435f = j16;
        this.f258436g = str;
        this.f258437h = i16;
        this.f258438i = j17;
        this.f258439m = i17;
        this.f258440n = context;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        menuItem.getItemId();
        if (menuItem.getItemId() == 1001 && g.m(this.f258433d, this.f258434e, this.f258435f, this.f258436g, this.f258437h, this.f258438i, this.f258439m, false, null, 128, null)) {
            return;
        }
        this.f258433d.j(menuItem.getItemId(), this.f258440n, this.f258438i);
    }
}
