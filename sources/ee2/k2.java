package ee2;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import java.util.List;
import zd2.t4;

/* loaded from: classes3.dex */
public final class k2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r2 f220646d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(r2 r2Var) {
        super(0);
        this.f220646d = r2Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        r2 r2Var = this.f220646d;
        vf vfVar = r2Var.f220706o;
        if (vfVar != null) {
            List list = ((t4) r2Var.c(t4.class)).f444085f;
            kotlin.jvm.internal.o.f(list, "<get-msgList>(...)");
            vf.P1(vfVar, list, false, true, null, 10, null);
        }
        return oh5.f0.f319900a;
    }
}
