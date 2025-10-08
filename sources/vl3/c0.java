package vl3;

import android.view.View;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f0 f384308d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(f0 f0Var) {
        super(0);
        this.f384308d = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var = this.f384308d;
        for (View view : f0Var.f384322m) {
            ((nk2.b) f0Var.f384323n).getClass();
            kotlin.jvm.internal.o.g(view, "view");
            FinderThumbPlayerProxy finderThumbPlayerProxy = view instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) view : null;
            if (finderThumbPlayerProxy != null) {
                m2.j("MicroMsg.FinderVideoPlayHelper", "release " + view, null);
                finderThumbPlayerProxy.c();
                finderThumbPlayerProxy.b();
            }
        }
        f0Var.f384322m.clear();
        return oh5.f0.f319900a;
    }
}
