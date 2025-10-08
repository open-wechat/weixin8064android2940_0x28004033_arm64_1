package rs1;

import android.content.Context;
import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes9.dex */
public class f implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f348935d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ os1.a f348936e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f348937f;

    public f(Context context, os1.a aVar, k kVar) {
        this.f348935d = context;
        this.f348936e = aVar;
        this.f348937f = kVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        k kVar = this.f348937f;
        os1.a aVar = this.f348936e;
        Context context = this.f348935d;
        if (itemId == 1) {
            l.e(context, 5, aVar);
            s.b(context, aVar.field_appId, 0);
            if (kVar != null) {
                kVar.d();
                return;
            }
            return;
        }
        l.e(context, 4, aVar);
        s.b(context, aVar.field_appId, 1);
        if (kVar != null) {
            kVar.c();
        }
    }
}
