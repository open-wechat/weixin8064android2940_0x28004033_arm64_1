package uf5;

import android.os.Handler;
import android.view.SurfaceHolder;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.ui.WxaLiteAppUI;
import com.tencent.liteapp.ui.WxaLiteAppUI$$b;
import com.tencent.liteapp.ui.b1;

/* loaded from: classes12.dex */
public class h implements SurfaceHolder.Callback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f372738d;

    public h(a aVar) {
        this.f372738d = aVar;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i16, int i17, int i18) {
        k kVar = this.f372738d.f372724i;
        if (kVar != null) {
            LiteAppReporter liteAppReporter = WxaLiteAppUI.f27619y1;
            WxaLiteAppUI wxaLiteAppUI = ((b1) kVar).f27653a;
            wxaLiteAppUI.getClass();
            new Handler().postDelayed(new WxaLiteAppUI$$b(wxaLiteAppUI), 60);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        k kVar = this.f372738d.f372724i;
        if (kVar != null) {
            ((b1) kVar).f27653a.f27629s1.setVisibility(0);
        }
    }
}
