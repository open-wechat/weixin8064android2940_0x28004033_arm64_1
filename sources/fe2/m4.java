package fe2;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import java.util.List;

/* loaded from: classes3.dex */
public final class m4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228232d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4(l5 l5Var) {
        super(0);
        this.f228232d = l5Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        l5 l5Var = this.f228232d;
        vf vfVar = l5Var.f228196r;
        if (vfVar != null) {
            List list = ((zd2.t4) l5Var.c(zd2.t4.class)).f444085f;
            kotlin.jvm.internal.o.f(list, "<get-msgList>(...)");
            vf.P1(vfVar, list, false, true, null, 10, null);
        }
        return oh5.f0.f319900a;
    }
}
