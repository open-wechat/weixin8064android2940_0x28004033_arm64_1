package ev1;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emojicapture.ui.capture.CaptureContainer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.dw3;
import wq4.zv4;

/* loaded from: classes10.dex */
public final class l extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CaptureContainer f224179d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f224180e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(CaptureContainer captureContainer, Context context) {
        super(2);
        this.f224179d = captureContainer;
        this.f224180e = context;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        zv4 zv4Var;
        ou4.j jVar = (ou4.j) obj;
        dw3 dw3Var = (dw3) obj2;
        CaptureContainer captureContainer = this.f224179d;
        vu1.a presenter = captureContainer.getPresenter();
        if (presenter != null) {
            av1.g gVar = (av1.g) presenter;
            m2.j("MicroMsg.CapturePresenter", "changeSticker:" + jVar, null);
            gVar.f9550j.f439724e = jVar;
            CaptureContainer captureContainer2 = (CaptureContainer) gVar.f9542b;
            captureContainer2.f93108p.setStickerInfo(jVar);
            captureContainer2.f93101f.t(new n(captureContainer2, jVar));
        }
        String str = (dw3Var == null || (zv4Var = dw3Var.f397707g) == null) ? null : zv4Var.f416410e;
        TextView textView = captureContainer.f93111s;
        if (str == null || x8.K0(str)) {
            textView.setText((CharSequence) null);
        } else {
            String string = this.f224180e.getString(R.string.bv5);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            SpannableString spannableString = new SpannableString(string.concat(str));
            spannableString.setSpan(new ForegroundColorSpan(captureContainer.getResources().getColor(R.color.f36137vo)), string.length(), spannableString.length(), 33);
            textView.setText(spannableString);
        }
        captureContainer.f93114v = dw3Var;
        return oh5.f0.f319900a;
    }
}
