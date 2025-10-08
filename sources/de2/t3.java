package de2;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import java.util.List;
import zd2.t4;

/* loaded from: classes3.dex */
public final class t3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f210527d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(k4 k4Var) {
        super(0);
        this.f210527d = k4Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        k4 k4Var = this.f210527d;
        vf vfVar = k4Var.f210446n;
        if (vfVar != null) {
            List list = ((t4) k4Var.c(t4.class)).f444085f;
            kotlin.jvm.internal.o.f(list, "<get-msgList>(...)");
            vf.P1(vfVar, list, false, true, null, 10, null);
        }
        return oh5.f0.f319900a;
    }
}
