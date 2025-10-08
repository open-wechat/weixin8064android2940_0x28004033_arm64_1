package gc;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import com.tencent.liteapp.WxaLiteAppWidgetAdapter;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import oh5.f0;

/* loaded from: classes12.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppWidgetAdapter f237224d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter) {
        super(1);
        this.f237224d = wxaLiteAppWidgetAdapter;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws IllegalAccessException, Resources.NotFoundException, InstantiationException, ClassNotFoundException {
        Window window;
        View decorView;
        Window window2;
        View decorView2;
        Window window3;
        View decorView3;
        Window window4;
        View decorView4;
        Configuration it = (Configuration) obj;
        kotlin.jvm.internal.o.g(it, "it");
        WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter = this.f237224d;
        wxaLiteAppWidgetAdapter.getClass();
        boolean zIsCurrentDarkMode = LiteAppCenter.isCurrentDarkMode();
        if (zIsCurrentDarkMode != wxaLiteAppWidgetAdapter.f27512z) {
            rc.c.c("LiteApp.WxaLiteAppWidgetAdapter", "DarkMode change %b", Boolean.valueOf(zIsCurrentDarkMode));
            wxaLiteAppWidgetAdapter.f27512z = zIsCurrentDarkMode;
            LiteAppCenter.updateDarkMode(zIsCurrentDarkMode);
        }
        int i16 = it.orientation;
        Activity activity = wxaLiteAppWidgetAdapter.f27503q;
        int systemUiVisibility = 0;
        if (i16 == 2 && !wxaLiteAppWidgetAdapter.f27511y) {
            wxaLiteAppWidgetAdapter.f27511y = true;
            wxaLiteAppWidgetAdapter.e();
            int i17 = wxaLiteAppWidgetAdapter.E;
            if (i17 != 2 && i17 != 4) {
                if (activity != null && (window4 = activity.getWindow()) != null && (decorView4 = window4.getDecorView()) != null) {
                    systemUiVisibility = decorView4.getSystemUiVisibility();
                }
                int i18 = systemUiVisibility | 4100;
                if (activity != null && (window3 = activity.getWindow()) != null && (decorView3 = window3.getDecorView()) != null) {
                    decorView3.setSystemUiVisibility(i18);
                }
            }
        } else if (i16 == 1 && wxaLiteAppWidgetAdapter.f27511y) {
            wxaLiteAppWidgetAdapter.f27511y = false;
            wxaLiteAppWidgetAdapter.e();
            int i19 = wxaLiteAppWidgetAdapter.E;
            if (i19 != 2 && i19 != 4) {
                if (activity != null && (window2 = activity.getWindow()) != null && (decorView2 = window2.getDecorView()) != null) {
                    systemUiVisibility = decorView2.getSystemUiVisibility();
                }
                int i26 = systemUiVisibility & (-4101);
                if (activity != null && (window = activity.getWindow()) != null && (decorView = window.getDecorView()) != null) {
                    decorView.setSystemUiVisibility(i26);
                }
            }
        } else {
            float f16 = it.fontScale;
            if (!(f16 == wxaLiteAppWidgetAdapter.A) && LiteAppCenter.fontScaleFollowSystem) {
                rc.c.c("LiteApp.WxaLiteAppWidgetAdapter", "fontScale change %b", Float.valueOf(f16));
                float f17 = it.fontScale;
                wxaLiteAppWidgetAdapter.A = f17;
                LiteAppCenter.updateFontScale(f17);
            }
        }
        return f0.f319900a;
    }
}
