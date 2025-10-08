package x02;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.fav.ui.b3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.List;
import vz1.d2;

/* loaded from: classes3.dex */
public final class d extends UIComponent {

    /* renamed from: d */
    public final ArrayList f419158d;

    /* renamed from: e */
    public final ArrayList f419159e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f419158d = new ArrayList();
        this.f419159e = new ArrayList();
    }

    public final void B3() {
        m2.j("MicroMsg.FavFinderFilterUI", "[clearAllSelectFavItemInfo] clear all select favItemInfos", null);
        this.f419158d.clear();
        this.f419159e.clear();
    }

    public final d2 C3(int i16) {
        return b3.f94946c.a().b(i16);
    }

    public final int D3() {
        b3 b3VarA = b3.f94946c.a();
        StringBuilder sb6 = new StringBuilder("[getTotalSize] favIdList size = ");
        ArrayList arrayList = b3VarA.f94949b;
        sb6.append(arrayList.size());
        m2.j("MicroMsg.FavFinderStorage", sb6.toString(), null);
        return arrayList.size();
    }

    public final List E3() {
        ArrayList arrayList = this.f419159e;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        arrayList2.addAll(arrayList);
        return arrayList2;
    }

    public final List F3() {
        ArrayList arrayList = this.f419158d;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        arrayList2.addAll(arrayList);
        return arrayList2;
    }

    public final void G3(int i16) {
        d2 d2VarB = b3.f94946c.a().b(i16);
        m2.j("MicroMsg.FavFinderFilterUI", "[selectFavItemInfo] position = " + i16, null);
        if (d2VarB == null) {
            m2.j("MicroMsg.FavFinderFilterUI", "[selectFavItemInfo] favItemInfo = null", null);
            return;
        }
        ArrayList arrayList = this.f419158d;
        if (!arrayList.contains(d2VarB)) {
            arrayList.add(d2VarB);
            this.f419159e.add(Integer.valueOf(i16));
        } else {
            m2.j("MicroMsg.FavFinderFilterUI", "[selectFavItemInfo] error, select second time of same favItemInfo = " + d2VarB.field_localId, null);
        }
    }

    public final void I3(int i16) {
        d2 d2VarB = b3.f94946c.a().b(i16);
        m2.j("MicroMsg.FavFinderFilterUI", "[unSelectFavItemInfo] position = " + i16, null);
        if (d2VarB == null) {
            m2.j("MicroMsg.FavFinderFilterUI", "[unSelectFavItemInfo] favItemInfo = null", null);
            return;
        }
        ArrayList arrayList = this.f419158d;
        if (arrayList.contains(d2VarB)) {
            arrayList.remove(d2VarB);
            this.f419159e.remove(Integer.valueOf(i16));
        } else {
            m2.j("MicroMsg.FavFinderFilterUI", "[unSelectFavItemInfo] error, select second time of same favItemInfo = " + d2VarB.field_localId, null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        b3 b3VarA = b3.f94946c.a();
        b3VarA.f94948a.clear();
        b3VarA.f94949b.clear();
    }
}
