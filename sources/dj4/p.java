package dj4;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.fts.ui.FtsWebVideoView;

/* loaded from: classes13.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f212010d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FtsWebVideoView f212011e;

    public p(FtsWebVideoView ftsWebVideoView, Context context) {
        this.f212011e = ftsWebVideoView;
        this.f212010d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = FtsWebVideoView.V;
        v vVar = v.NO_NET;
        FtsWebVideoView ftsWebVideoView = this.f212011e;
        ftsWebVideoView.T = vVar;
        ftsWebVideoView.i();
        Context context = this.f212010d;
        ftsWebVideoView.o(context.getString(R.string.k7r), context.getString(R.string.f49184k80), null);
    }
}
