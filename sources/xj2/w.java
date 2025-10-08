package xj2;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import java.util.List;
import zd2.t4;

/* loaded from: classes3.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f424244d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(y yVar) {
        super(0);
        this.f424244d = yVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        y yVar = this.f424244d;
        vf vfVar = yVar.f424256k;
        if (vfVar != null) {
            List list = ((t4) yVar.c(t4.class)).f444085f;
            kotlin.jvm.internal.o.f(list, "<get-msgList>(...)");
            vf.P1(vfVar, list, false, false, null, 14, null);
        }
        return oh5.f0.f319900a;
    }
}
