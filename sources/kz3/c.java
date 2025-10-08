package kz3;

import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import tw4.t4;

/* loaded from: classes4.dex */
public final class c implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f294687d;

    public c(g gVar) {
        this.f294687d = gVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws NoSuchAlgorithmException, NumberFormatException, UnsupportedEncodingException {
        SnsMethodCalculate.markStartTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick$register$2");
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        g gVar = this.f294687d;
        if (!gVar.i(menuItem, i16)) {
            gVar.e().onMMMenuItemSelected(menuItem, i16);
        }
        SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick$register$2");
    }
}
