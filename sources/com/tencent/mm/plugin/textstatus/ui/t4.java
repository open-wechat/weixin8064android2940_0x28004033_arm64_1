package com.tencent.mm.plugin.textstatus.ui;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class t4 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusDetailActivity f164346d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f164347e;

    public t4(TextStatusDetailActivity textStatusDetailActivity, String str) {
        this.f164346d = textStatusDetailActivity;
        this.f164347e = str;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        if (menuItem.getItemId() == R.id.jgi) {
            TextStatusDetailActivity textStatusDetailActivity = this.f164346d;
            textStatusDetailActivity.f163573q = tw4.e1.P(textStatusDetailActivity.getContext(), textStatusDetailActivity.getResources().getString(R.string.jv5), textStatusDetailActivity.getResources().getString(R.string.jv5), false, false, null);
            String statusId = this.f164347e;
            kotlin.jvm.internal.o.f(statusId, "$statusId");
            t54.a aVar = new t54.a(statusId, 2);
            rg0.j1.d().a(5967, textStatusDetailActivity);
            rg0.j1.d().g(aVar);
            f64.o oVar = f64.o.f226133a;
            AppCompatActivity context = textStatusDetailActivity.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            f64.o.g(oVar, context, 43L, null, null, 0L, 0L, 0L, 0L, null, null, 0L, 2044, null);
        }
    }
}
