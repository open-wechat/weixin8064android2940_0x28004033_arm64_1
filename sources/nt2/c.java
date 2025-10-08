package nt2;

import android.widget.FrameLayout;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f f314615d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar) {
        super(0);
        this.f314615d = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        FrameLayout frameLayout = (FrameLayout) this.f314615d.findViewById(R.id.n65);
        frameLayout.setOnClickListener(b.f314614d);
        return frameLayout;
    }
}
