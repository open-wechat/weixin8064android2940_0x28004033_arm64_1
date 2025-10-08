package xm2;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderLiveCardMediaLayout;

/* loaded from: classes2.dex */
public final class t2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveCardMediaLayout f425194d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(FinderLiveCardMediaLayout finderLiveCardMediaLayout) {
        super(0);
        this.f425194d = finderLiveCardMediaLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f425194d.findViewById(R.id.e_l);
    }
}
