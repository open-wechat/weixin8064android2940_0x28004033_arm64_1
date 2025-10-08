package r54;

import android.content.Context;
import android.content.res.Resources;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r3;
import org.json.JSONException;
import tw4.t4;

/* loaded from: classes7.dex */
public final class r0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f342584d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f342585e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f342586f;

    public r0(e1 e1Var, Context context, String str) {
        this.f342584d = e1Var;
        this.f342585e = context;
        this.f342586f = str;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        Resources resources;
        Resources resources2;
        if (menuItem.getItemId() == R.id.jgi) {
            Context context = this.f342585e;
            String string = (context == null || (resources2 = context.getResources()) == null) ? null : resources2.getString(R.string.jv5);
            Context context2 = this.f342585e;
            r3 r3VarP = tw4.e1.P(context, string, (context2 == null || (resources = context2.getResources()) == null) ? null : resources.getString(R.string.jv5), false, false, null);
            e1 e1Var = this.f342584d;
            e1Var.R = r3VarP;
            e1.b(e1Var, 5967);
            rg0.j1.d().g(new t54.a(this.f342586f, 2));
            f64.o.g(f64.o.f226133a, this.f342585e, 43L, null, null, 0L, 0L, 0L, 0L, null, null, 0L, 2044, null);
        }
    }
}
