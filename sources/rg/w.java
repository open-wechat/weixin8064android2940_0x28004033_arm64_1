package rg;

import android.media.AudioManager;
import android.os.Handler;
import java.util.List;

/* loaded from: classes6.dex */
public final class w extends AudioManager.AudioPlaybackCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Handler f345418a;

    public w(Handler handler) {
        this.f345418a = handler;
    }

    @Override // android.media.AudioManager.AudioPlaybackCallback
    public void onPlaybackConfigChanged(List configs) {
        kotlin.jvm.internal.o.g(configs, "configs");
        super.onPlaybackConfigChanged(configs);
        Handler handler = this.f345418a;
        y yVar = y.f345428d;
        handler.removeCallbacks(yVar);
        List list = (List) y.f345430f.getValue();
        list.clear();
        list.addAll(configs);
        this.f345418a.postDelayed(yVar, 10000L);
    }
}
