package xm2;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;

/* loaded from: classes2.dex */
public final class p8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f425119d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p8(FinderVideoLayout finderVideoLayout) {
        super(0);
        this.f425119d = finderVideoLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f425119d.findViewById(R.id.o77);
    }
}
