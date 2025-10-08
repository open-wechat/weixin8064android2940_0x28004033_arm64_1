package pk0;

import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f327960d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qk0.d f327961e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f327962f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(c0 c0Var, qk0.d dVar, String str) {
        super(0);
        this.f327960d = c0Var;
        this.f327961e = dVar;
        this.f327962f = str;
    }

    @Override // di5.a
    public Object invoke() {
        c0 c0Var = this.f327960d;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) c0Var.C.get(this.f327961e.a());
        if (copyOnWriteArrayList != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                HashMap map = (HashMap) it.next();
                String str = this.f327962f;
                MagicSclViewContainer magicSclViewContainer = (MagicSclViewContainer) map.get(str);
                if (magicSclViewContainer != null) {
                    zs4.b.g(new a0(magicSclViewContainer, c0Var));
                    magicSclViewContainer.e();
                    m2.j(c0Var.f327863y, "innerRemoveViewInViewCacheByFrameSetId with frameSetId = " + str, null);
                    arrayList.add(map);
                }
            }
            copyOnWriteArrayList.removeAll(ph5.n0.V0(arrayList));
        }
        return oh5.f0.f319900a;
    }
}
