package ra1;

import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Objects;
import tw4.h4;
import tw4.t4;

/* loaded from: classes6.dex */
public final class f0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public static final f0 f343736d = new f0();

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Objects.toString(menuItem);
        if (menuItem instanceof h4) {
            ((h4) menuItem).c();
        } else {
            m2.s("MicroMsg.AppBrand.GridBottomSheetEnhanceLogic", "onMMMenuItemSelected, menuItem is not MMMenuItem", null);
        }
    }
}
