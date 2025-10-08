package dj4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.webview.fts.ui.FtsWebVideoView;

/* loaded from: classes13.dex */
public class o extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FtsWebVideoView f212009a;

    public o(FtsWebVideoView ftsWebVideoView) {
        this.f212009a = ftsWebVideoView;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        FtsWebVideoView ftsWebVideoView = this.f212009a;
        if (ftsWebVideoView.f172032e.isPlaying()) {
            ftsWebVideoView.b(context);
        }
    }
}
