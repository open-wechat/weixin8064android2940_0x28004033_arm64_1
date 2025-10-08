package x02;

import com.tencent.mm.plugin.fav.ui.b3;
import com.tencent.mm.plugin.fav.ui.nb;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oh5.f0;

/* loaded from: classes3.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f419152d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nb f419153e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d dVar, nb nbVar) {
        super(0);
        this.f419152d = dVar;
        this.f419153e = nbVar;
    }

    @Override // di5.a
    public Object invoke() {
        b3 b3VarA = b3.f94946c.a();
        List listE3 = this.f419152d.E3();
        b3VarA.getClass();
        ArrayList arrayList = (ArrayList) listE3;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                int iIntValue = ((Number) it.next()).intValue();
                if (!b3VarA.a(iIntValue)) {
                    m2.e("MicroMsg.FavFinderStorage", "[batchRemove] position invalid return", null);
                    break;
                }
                m2.j("MicroMsg.FavFinderStorage", "[batchRemove] use pos remove item in favIdList & favItemList, currentThread = " + Thread.currentThread().getName(), null);
                b3VarA.f94949b.remove(iIntValue);
                b3VarA.f94948a.remove(iIntValue);
                m2.j("MicroMsg.FavFinderStorage", "[batchRemove] remove success, position = " + iIntValue, null);
            }
        } else {
            m2.e("MicroMsg.FavFinderStorage", "[batchRemove] positionList empty return", null);
        }
        this.f419153e.a();
        return f0.f319900a;
    }
}
