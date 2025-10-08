package q23;

import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f332661d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(b1 b1Var) {
        super(1);
        this.f332661d = b1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws SecurityException, IllegalArgumentException {
        List descriptors = (List) obj;
        kotlin.jvm.internal.o.g(descriptors, "descriptors");
        b1 b1Var = this.f332661d;
        String str = b1Var.L;
        StringBuilder sb6 = new StringBuilder("mainScriptProvided with descriptors: ");
        ArrayList arrayList = new ArrayList(ph5.d0.q(descriptors, 10));
        Iterator it = descriptors.iterator();
        while (it.hasNext()) {
            arrayList.add(((l23.g0) it.next()).toString());
        }
        sb6.append(arrayList);
        m2.j(str, sb6.toString(), null);
        if (!b1Var.H()) {
            b1Var.G();
            StringBuilder sb7 = new StringBuilder("not parallel mode. manually trigger load config ");
            MBBuildConfig mBBuildConfig = b1Var.f332561i;
            if (mBBuildConfig == null) {
                kotlin.jvm.internal.o.o("config");
                throw null;
            }
            sb7.append(mBBuildConfig.f139129f);
            m2.j(b1Var.L, sb7.toString(), null);
        }
        b1Var.N();
        ((s23.g) b1Var.F()).post(new y0(b1Var, descriptors));
        return oh5.f0.f319900a;
    }
}
