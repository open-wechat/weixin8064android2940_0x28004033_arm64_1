package xm2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;

/* loaded from: classes2.dex */
public final class b8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f424840d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b8(FinderVideoLayout finderVideoLayout) {
        super(0);
        this.f424840d = finderVideoLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f424840d.findViewById(R.id.imm);
    }
}
