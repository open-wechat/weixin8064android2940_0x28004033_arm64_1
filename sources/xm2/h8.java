package xm2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;

/* loaded from: classes2.dex */
public final class h8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f424934d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h8(FinderVideoLayout finderVideoLayout) {
        super(0);
        this.f424934d = finderVideoLayout;
    }

    @Override // di5.a
    public Object invoke() {
        FinderVideoLayout finderVideoLayout = this.f424934d;
        View viewFindViewById = finderVideoLayout.findViewById(R.id.m2_);
        viewFindViewById.setOnClickListener(new g8(finderVideoLayout));
        return viewFindViewById;
    }
}
