package xm2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.video.FinderLivePlayView;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class r3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLivePlayView f425146d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(FinderLivePlayView finderLivePlayView) {
        super(1);
        this.f425146d = finderLivePlayView;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        String str;
        wq4.y6 it = (wq4.y6) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderLivePlayView finderLivePlayView = this.f425146d;
        xh0.w txLivePlayer = finderLivePlayView.getTxLivePlayer();
        if (txLivePlayer != null) {
            Context context = finderLivePlayView.getContext();
            if (!Boolean.valueOf(context instanceof AppCompatActivity).booleanValue()) {
                context = null;
            }
            if (context == null) {
                context = com.tencent.mm.plugin.finder.assist.w1.f97146a.b();
            }
            String strValueOf = String.valueOf(finderLivePlayView.M(context));
            if (finderLivePlayView.f122844x0) {
                str = finderLivePlayView.U + "_isPrepare";
            } else {
                str = finderLivePlayView.U;
            }
            ((xh0.t) txLivePlayer).p(strValueOf, str, it.getInteger(0), it.getInteger(1));
        }
        return oh5.f0.f319900a;
    }
}
