package xm2;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;

/* loaded from: classes2.dex */
public final class c8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f424854d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c8(FinderVideoLayout finderVideoLayout) {
        super(0);
        this.f424854d = finderVideoLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f424854d.findViewById(R.id.ozj);
    }
}
