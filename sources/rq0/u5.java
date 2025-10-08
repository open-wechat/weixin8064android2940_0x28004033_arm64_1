package rq0;

import android.os.Bundle;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_publisher.finder.movie_composing.uic.MovieComposingConfig;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;

/* loaded from: classes6.dex */
public final class u5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MovieComposingConfig f348378d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5(MovieComposingConfig movieComposingConfig) {
        super(0);
        this.f348378d = movieComposingConfig;
    }

    @Override // di5.a
    public Object invoke() {
        RecordConfigProvider recordConfigProvider = this.f348378d.f65266m;
        Bundle bundle = recordConfigProvider != null ? recordConfigProvider.M : null;
        if (bundle == null) {
            return MJTime.ZeroTime;
        }
        bundle.setClassLoader(MovieComposingConfig.class.getClassLoader());
        return MJTime.fromSeconds(bundle.getDouble("ShootComposingUI.SHOOT_TEMPLATE_COVER_START_TIME", 0.0d));
    }
}
