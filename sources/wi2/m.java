package wi2;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import d05.z;
import java.util.ArrayList;
import java.util.List;
import ph5.p0;

/* loaded from: classes2.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final FinderHomeUIC f392213a;

    public m(FinderHomeUIC finderHomeUIC) {
        kotlin.jvm.internal.o.g(finderHomeUIC, "finderHomeUIC");
        this.f392213a = finderHomeUIC;
    }

    public final int a() {
        jz jzVar;
        Activity context = this.f392213a.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        if (context instanceof MMFragmentActivity) {
            jzVar = (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class);
        } else {
            jzVar = null;
        }
        if (jzVar != null) {
            return jzVar.f126830m;
        }
        return 20;
    }

    public final List b(int i16) {
        FinderHomeUIC finderHomeUIC = this.f392213a;
        boolean z16 = false;
        if (i16 == 17) {
            ArrayList arrayList = new ArrayList();
            FinderHomeTabFragment finderHomeTabFragmentE3 = finderHomeUIC.E3(1);
            if (finderHomeTabFragmentE3 != null) {
                dj2.h hVar = (dj2.h) z.f207384a.b(finderHomeTabFragmentE3).a(dj2.h.class);
                dj2.g gVar = hVar.f211922d;
                fj2.f fVar = gVar instanceof fj2.f ? (fj2.f) gVar : null;
                if (fVar != null && fVar.f229729v) {
                    z16 = true;
                }
                if ((z16 ? gVar : null) != null) {
                    arrayList.add(hVar);
                }
            }
            return arrayList;
        }
        if (i16 != 18) {
            if (i16 != 20) {
                return p0.f327427d;
            }
            ArrayList arrayList2 = new ArrayList();
            FinderHomeTabFragment finderHomeTabFragmentE32 = finderHomeUIC.E3(1);
            if (finderHomeTabFragmentE32 != null) {
                dj2.h hVar2 = (dj2.h) z.f207384a.b(finderHomeTabFragmentE32).a(dj2.h.class);
                dj2.g gVar2 = hVar2.f211922d;
                fj2.f fVar2 = gVar2 instanceof fj2.f ? (fj2.f) gVar2 : null;
                if (fVar2 != null && fVar2.f229729v) {
                    z16 = true;
                }
                if ((z16 ? gVar2 : null) != null) {
                    arrayList2.add(hVar2);
                }
            }
            return arrayList2;
        }
        ArrayList arrayList3 = new ArrayList();
        FinderHomeTabFragment finderHomeTabFragmentE33 = finderHomeUIC.E3(4);
        if (finderHomeTabFragmentE33 != null) {
            dj2.h hVar3 = (dj2.h) z.f207384a.b(finderHomeTabFragmentE33).a(dj2.h.class);
            dj2.g gVar3 = hVar3.f211922d;
            fj2.f fVar3 = gVar3 instanceof fj2.f ? (fj2.f) gVar3 : null;
            if (!(fVar3 != null && fVar3.f229729v)) {
                gVar3 = null;
            }
            if (gVar3 != null) {
                arrayList3.add(hVar3);
            }
        }
        FinderHomeTabFragment finderHomeTabFragmentE34 = finderHomeUIC.E3(3);
        if (finderHomeTabFragmentE34 != null) {
            dj2.h hVar4 = (dj2.h) z.f207384a.b(finderHomeTabFragmentE34).a(dj2.h.class);
            dj2.g gVar4 = hVar4.f211922d;
            fj2.f fVar4 = gVar4 instanceof fj2.f ? (fj2.f) gVar4 : null;
            if (fVar4 != null && fVar4.f229729v) {
                z16 = true;
            }
            if ((z16 ? gVar4 : null) != null) {
                arrayList3.add(hVar4);
            }
        }
        return arrayList3;
    }
}
