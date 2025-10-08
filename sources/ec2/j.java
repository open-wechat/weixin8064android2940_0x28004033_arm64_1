package ec2;

import android.view.SurfaceView;
import com.tencent.mm.plugin.finder.live.multistream.FinderLiveMultiStreamViewLayout;
import oh5.f0;

/* loaded from: classes3.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveMultiStreamViewLayout f220418d;

    /* renamed from: e */
    public final /* synthetic */ SurfaceView f220419e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(FinderLiveMultiStreamViewLayout finderLiveMultiStreamViewLayout, SurfaceView surfaceView) {
        super(0);
        this.f220418d = finderLiveMultiStreamViewLayout;
        this.f220419e = surfaceView;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = FinderLiveMultiStreamViewLayout.f105862m;
        this.f220418d.d(false);
        this.f220419e.setAlpha(1.0f);
        return f0.f319900a;
    }
}
