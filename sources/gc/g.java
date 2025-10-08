package gc;

import android.content.Intent;
import com.tencent.liteapp.WxaLiteAppWidgetAdapter;
import com.tencent.pigeon.liteapp.WxaLiteAppWidgetCloseWindowMessage;

/* loaded from: classes12.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Intent f237197d;

    /* renamed from: e */
    public final /* synthetic */ WxaLiteAppWidgetAdapter f237198e;

    public g(Intent intent, WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter) {
        this.f237197d = intent;
        this.f237198e = wxaLiteAppWidgetAdapter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Intent intent = this.f237197d;
        boolean booleanExtra = intent != null ? intent.getBooleanExtra("animated", true) : true;
        WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter = this.f237198e;
        wxaLiteAppWidgetAdapter.f27501o.closeWindow(new WxaLiteAppWidgetCloseWindowMessage(wxaLiteAppWidgetAdapter.f27493d, booleanExtra), new f(wxaLiteAppWidgetAdapter, intent));
    }
}
