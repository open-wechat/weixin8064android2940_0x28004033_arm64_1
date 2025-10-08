package ct3;

import android.app.Activity;
import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import pr3.m0;
import tw4.t4;
import vi4.v0;
import vj.l9;
import xb0.r3;
import yb0.b3;

/* loaded from: classes4.dex */
public final class o implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdHalfScreenPageUI f205922d;

    public o(AdHalfScreenPageUI adHalfScreenPageUI) {
        this.f205922d = adHalfScreenPageUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        SnsMethodCalculate.markStartTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$showMoreOptionMenu$2");
        if (menuItem != null && menuItem.getItemId() == 1) {
            m0 m0VarM6 = AdHalfScreenPageUI.M6(this.f205922d);
            m0VarM6.getClass();
            SnsMethodCalculate.markStartTimeMs("showAndOpenInBrowser", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
            pr3.i iVarE = m0VarM6.e();
            if (iVarE != null) {
                SnsMethodCalculate.markStartTimeMs("showAndOpenInBrowser", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenH5Helper");
                b3 b3Var = (b3) n0.c(b3.class);
                View viewH = iVarE.h();
                Context context = viewH != null ? viewH.getContext() : null;
                Activity activity = context instanceof Activity ? (Activity) context : null;
                mt3.y yVarG = iVarE.g();
                String strC = yVarG != null ? yVarG.c() : null;
                ((r3) b3Var).getClass();
                ((v0) ((l9) n0.c(l9.class))).getClass();
                new com.tencent.mm.plugin.webview.modeltools.h().c(activity, strC);
                SnsMethodCalculate.markEndTimeMs("showAndOpenInBrowser", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenH5Helper");
            }
            SnsMethodCalculate.markEndTimeMs("showAndOpenInBrowser", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        }
        SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$showMoreOptionMenu$2");
    }
}
