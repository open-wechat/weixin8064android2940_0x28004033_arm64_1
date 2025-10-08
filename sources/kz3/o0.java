package kz3;

import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import tw4.t4;

/* loaded from: classes4.dex */
public final class o0 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ q0 f294742d;

    public o0(q0 q0Var) {
        this.f294742d = q0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws NoSuchAlgorithmException, NumberFormatException, UnsupportedEncodingException {
        SnsMethodCalculate.markStartTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveMultiPhotoClick$register$1$1$1");
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        this.f294742d.e().onMMMenuItemSelected(menuItem, i16);
        SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveMultiPhotoClick$register$1$1$1");
    }
}
