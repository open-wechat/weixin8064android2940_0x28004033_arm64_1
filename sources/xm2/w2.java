package xm2;

import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderLiveCardMediaLayout;

/* loaded from: classes2.dex */
public final class w2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveCardMediaLayout f425250d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(FinderLiveCardMediaLayout finderLiveCardMediaLayout) {
        super(0);
        this.f425250d = finderLiveCardMediaLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (RelativeLayout) this.f425250d.findViewById(R.id.i96);
    }
}
