package l52;

import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import xm2.o9;

/* loaded from: classes2.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderThumbPlayerProxy f295927d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(FinderThumbPlayerProxy finderThumbPlayerProxy) {
        super(1);
        this.f295927d = finderThumbPlayerProxy;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o9 view = (o9) obj;
        kotlin.jvm.internal.o.g(view, "view");
        return Boolean.valueOf(kotlin.jvm.internal.o.b(view, this.f295927d));
    }
}
