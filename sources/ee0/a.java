package ee0;

import android.view.View;
import ce0.e;
import ce0.g;
import com.tencent.mm.graphics.ui.WxBaseImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class a implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxBaseImageView f220582d;

    public a(WxBaseImageView wxBaseImageView) {
        this.f220582d = wxBaseImageView;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        g.INSTANCE.h();
        int i16 = WxBaseImageView.f64216z;
        WxBaseImageView wxBaseImageView = this.f220582d;
        wxBaseImageView.getClass();
        e eVar = e.INSTANCE;
        if (eVar.f23160g) {
            eVar.i();
        }
        if (!wxBaseImageView.f64224n) {
            m2.j("MicroMsg.WxBaseImageView", "hasReportPerformance can't report", null);
        } else {
            if (wxBaseImageView.f64233w) {
                m2.j("MicroMsg.WxBaseImageView", "hasReportPerformance and return", null);
                return;
            }
            if (wxBaseImageView.f64235y == null) {
                wxBaseImageView.f64235y = new q3("WxBaseImageViewReport");
            }
            wxBaseImageView.f64235y.postToWorker(new b(wxBaseImageView));
        }
    }
}
