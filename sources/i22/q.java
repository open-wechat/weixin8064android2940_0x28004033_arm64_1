package i22;

import android.view.View;
import com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC;
import org.json.JSONException;
import s65.n0;

/* loaded from: classes2.dex */
public final class q extends n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderMusicTopicHeaderUIC f266335a;

    public q(FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC) {
        this.f266335a = finderMusicTopicHeaderUIC;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            FinderMusicTopicHeaderUIC.c4(this.f266335a, 107, null, null, 0, 14, null);
        }
    }
}
