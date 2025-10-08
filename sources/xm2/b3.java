package xm2;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderLiveCardMediaLayout;

/* loaded from: classes2.dex */
public final class b3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveCardMediaLayout f424827d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(FinderLiveCardMediaLayout finderLiveCardMediaLayout) {
        super(0);
        this.f424827d = finderLiveCardMediaLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f424827d.findViewById(R.id.f43475o70);
    }
}
