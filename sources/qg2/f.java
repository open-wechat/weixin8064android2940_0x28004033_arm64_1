package qg2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.assist.w1;
import com.tencent.mm.plugin.finder.nearby.live.view.NearbyLivePreviewView;
import kotlin.jvm.internal.q;
import oh5.f0;
import org.json.JSONException;
import wq4.y6;
import xh0.t;
import xh0.w;

/* loaded from: classes13.dex */
public final class f extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbyLivePreviewView f336904d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(NearbyLivePreviewView nearbyLivePreviewView) {
        super(1);
        this.f336904d = nearbyLivePreviewView;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        y6 it = (y6) obj;
        kotlin.jvm.internal.o.g(it, "it");
        NearbyLivePreviewView nearbyLivePreviewView = this.f336904d;
        w player = nearbyLivePreviewView.getPlayer();
        if (player != null) {
            Context context = nearbyLivePreviewView.getContext();
            if (!Boolean.valueOf(context instanceof AppCompatActivity).booleanValue()) {
                context = null;
            }
            if (context == null) {
                context = w1.f97146a.b();
            }
            ((t) player).p(nearbyLivePreviewView.h(context), nearbyLivePreviewView.K, it.getInteger(0), it.getInteger(1));
        }
        return f0.f319900a;
    }
}
