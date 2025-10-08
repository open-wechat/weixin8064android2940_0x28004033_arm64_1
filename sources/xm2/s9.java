package xm2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.video.LiveFeedPlayerView;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class s9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveFeedPlayerView f425177d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s9(LiveFeedPlayerView liveFeedPlayerView) {
        super(1);
        this.f425177d = liveFeedPlayerView;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        wq4.y6 it = (wq4.y6) obj;
        kotlin.jvm.internal.o.g(it, "it");
        LiveFeedPlayerView liveFeedPlayerView = this.f425177d;
        xh0.w player = liveFeedPlayerView.getPlayer();
        if (player != null) {
            Context context = liveFeedPlayerView.getContext();
            if (!Boolean.valueOf(context instanceof AppCompatActivity).booleanValue()) {
                context = null;
            }
            if (context == null) {
                context = com.tencent.mm.plugin.finder.assist.w1.f97146a.b();
            }
            ((xh0.t) player).p(liveFeedPlayerView.S(context), liveFeedPlayerView.G, it.getInteger(0), it.getInteger(1));
        }
        return oh5.f0.f319900a;
    }
}
