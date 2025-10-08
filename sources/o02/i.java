package o02;

import android.app.Dialog;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.offline.ui.FavOfflineWebViewUI;
import com.tencent.mm.ui.widget.snackbar.j;

/* loaded from: classes6.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f315863d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FavOfflineWebViewUI f315864e;

    public i(FavOfflineWebViewUI favOfflineWebViewUI, Dialog dialog) {
        this.f315864e = favOfflineWebViewUI;
        this.f315863d = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f315863d.dismiss();
        FavOfflineWebViewUI favOfflineWebViewUI = this.f315864e;
        j.b(favOfflineWebViewUI.getString(R.string.c9u), null, favOfflineWebViewUI, null, null);
    }
}
