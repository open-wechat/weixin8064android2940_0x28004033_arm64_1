package dh3;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.radar.ui.RadarViewController;
import com.tencent.mm.plugin.radar.ui.RadarWaveView;

/* loaded from: classes13.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RadarViewController f211519d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(RadarViewController radarViewController) {
        super(0);
        this.f211519d = radarViewController;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f211519d.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        return (RadarWaveView) ((Activity) context).findViewById(R.id.lhr);
    }
}
