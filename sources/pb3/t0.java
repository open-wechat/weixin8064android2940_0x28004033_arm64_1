package pb3;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.textstatus.ui.td;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public class t0 extends WxRecyclerAdapter implements m0 {
    public final MvvmList H;

    public /* synthetic */ t0(MvvmList mvvmList, c75.s sVar, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        this(mvvmList, sVar, (i16 & 4) != 0 ? false : z16);
    }

    public void i(o0 pendingData) {
        boolean z16;
        kotlin.jvm.internal.o.g(pendingData, "pendingData");
        if (this.f20419r) {
            for (b bVar : pendingData.f326468c) {
                int iOrdinal = bVar.f326391a.ordinal();
                if (iOrdinal == 0) {
                    int iX = bVar.f326392b + X();
                    m2.j("MicroMsg.Mvvm.MvvmRecyclerAdapter", "onInserted pos:" + bVar.f326392b + " fixPos:" + iX + " count:" + bVar.f326393c, null);
                    notifyItemRangeInserted(iX, bVar.f326393c);
                } else if (iOrdinal == 1) {
                    int iX2 = bVar.f326392b + X();
                    m2.j("MicroMsg.Mvvm.MvvmRecyclerAdapter", "onRemoved pos:" + bVar.f326392b + " fixPos:" + iX2 + " count:" + bVar.f326393c, null);
                    notifyItemRangeRemoved(iX2, bVar.f326393c);
                } else if (iOrdinal == 2) {
                    int iX3 = bVar.f326394d + X();
                    int iX4 = bVar.f326395e + X();
                    m2.j("MicroMsg.Mvvm.MvvmRecyclerAdapter", "onMoved fromPos:" + bVar.f326394d + " fromFixPos:" + iX3 + " toPos:" + bVar.f326395e + " toFixPos:" + iX4, null);
                    notifyItemMoved(iX3, iX4);
                } else if (iOrdinal == 3) {
                    int iX5 = bVar.f326392b + X();
                    m2.j("MicroMsg.Mvvm.MvvmRecyclerAdapter", "onChanged pos:" + bVar.f326392b + " fixPos:" + iX5 + " count:" + bVar.f326393c + ' ' + bVar.f326396f, null);
                    notifyItemRangeChanged(iX5, bVar.f326393c, bVar.f326396f);
                }
            }
            List<k> list = pendingData.f326469d;
            if ((list instanceof Collection) && list.isEmpty()) {
                z16 = false;
            } else {
                for (k kVar : list) {
                    if (kVar == k.f326436h || kVar == k.f326435g || kVar == k.f326438m) {
                        z16 = true;
                        break;
                    }
                }
                z16 = false;
            }
            if (z16) {
                MvvmList mvvmList = this.H;
                if (mvvmList.f143232e.b() >= 0) {
                    int iB = mvvmList.f143232e.b();
                    m2.j("MicroMsg.Mvvm.MvvmRecyclerAdapter", "scrollToPosition pos:" + iB, null);
                    RecyclerView.LayoutManager layoutManager = Y().getLayoutManager();
                    if (layoutManager instanceof LinearLayoutManager) {
                        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        arrayList.add(Integer.valueOf(iB));
                        Collections.reverse(arrayList);
                        ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/mvvmlist/MvvmRecyclerAdapter", "onUpdateAdapter", "(Lcom/tencent/mm/plugin/mvvmlist/MvvmListPendingData;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                        linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
                        ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/mvvmlist/MvvmRecyclerAdapter", "onUpdateAdapter", "(Lcom/tencent/mm/plugin/mvvmlist/MvvmListPendingData;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                        return;
                    }
                    if (layoutManager != null) {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(Integer.valueOf(iB));
                        Collections.reverse(arrayList2);
                        ie0.a.d(layoutManager, arrayList2.toArray(), "com/tencent/mm/plugin/mvvmlist/MvvmRecyclerAdapter", "onUpdateAdapter", "(Lcom/tencent/mm/plugin/mvvmlist/MvvmListPendingData;)V", "Undefined", "scrollToPosition", "(I)V");
                        layoutManager.scrollToPosition(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(layoutManager, "com/tencent/mm/plugin/mvvmlist/MvvmRecyclerAdapter", "onUpdateAdapter", "(Lcom/tencent/mm/plugin/mvvmlist/MvvmListPendingData;)V", "Undefined", "scrollToPosition", "(I)V");
                    }
                }
            }
        }
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter
    public boolean t0() {
        return !(this instanceof td);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public t0(MvvmList mvvmList, c75.s itemConvertFactory, boolean z16) {
        kotlin.jvm.internal.o.g(mvvmList, "mvvmList");
        kotlin.jvm.internal.o.g(itemConvertFactory, "itemConvertFactory");
        ArrayList arrayList = mvvmList.f143239o;
        kotlin.jvm.internal.o.e(arrayList, "null cannot be cast to non-null type java.util.ArrayList<T of com.tencent.mm.plugin.mvvmlist.MvvmRecyclerAdapter>{ kotlin.collections.TypeAliasesKt.ArrayList<T of com.tencent.mm.plugin.mvvmlist.MvvmRecyclerAdapter> }");
        super(itemConvertFactory, arrayList, z16);
        this.H = mvvmList;
        mvvmList.f143241q = this;
    }

    public /* synthetic */ t0(qb3.f fVar, androidx.lifecycle.y yVar, c75.s sVar, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        this(fVar, yVar, sVar, (i16 & 8) != 0 ? false : z16);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t0(qb3.f dataSource, androidx.lifecycle.y lifecycleOwner, c75.s itemConvertFactory, boolean z16) {
        this(new MvvmList(dataSource, new n0(), lifecycleOwner, null, null, 24, null), itemConvertFactory, z16);
        kotlin.jvm.internal.o.g(dataSource, "dataSource");
        kotlin.jvm.internal.o.g(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.o.g(itemConvertFactory, "itemConvertFactory");
    }
}
