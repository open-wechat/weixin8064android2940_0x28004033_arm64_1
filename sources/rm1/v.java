package rm1;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.v2.CardHomePageNewUI;
import tw4.t4;
import wq4.er;

/* loaded from: classes4.dex */
public final class v implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardHomePageNewUI f347090d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f347091e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f347092f;

    public v(CardHomePageNewUI cardHomePageNewUI, a aVar, int i16) {
        this.f347090d = cardHomePageNewUI;
        this.f347091e = aVar;
        this.f347092f = i16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            CardHomePageNewUI cardHomePageNewUI = this.f347090d;
            AppCompatActivity context = cardHomePageNewUI.getContext();
            String string = cardHomePageNewUI.getString(R.string.atb);
            a aVar = this.f347091e;
            int i17 = this.f347092f;
            tw4.e1.F(context, string, "", false, new u(cardHomePageNewUI, aVar, i17));
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            er erVar = aVar.f346961a;
            kotlin.jvm.internal.o.d(erVar);
            g0Var.c(16324, 2, erVar.f398414d, 0, 0, 8, Integer.valueOf(i17), Integer.valueOf(cardHomePageNewUI.F));
        }
    }
}
