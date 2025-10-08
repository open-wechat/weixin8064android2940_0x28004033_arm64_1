package i22;

import android.view.View;
import com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC;
import org.json.JSONException;
import s65.n0;

/* loaded from: classes2.dex */
public final class v extends n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderMusicTopicHeaderUIC f266342a;

    public v(FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC) {
        this.f266342a = finderMusicTopicHeaderUIC;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            this.f266342a.b4(0);
        }
    }
}
