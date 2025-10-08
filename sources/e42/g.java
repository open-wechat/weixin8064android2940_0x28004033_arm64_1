package e42;

import c75.s;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.ListIterator;
import sf2.j5;

/* loaded from: classes2.dex */
public final class g extends WxRecyclerAdapter {
    public final /* synthetic */ ArrayList H;
    public final /* synthetic */ i I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(s sVar, ArrayList arrayList, boolean z16, i iVar) {
        super(sVar, arrayList, z16);
        this.H = arrayList;
        this.I = iVar;
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0
    public int v() {
        int iNextIndex;
        i iVar = this.I;
        if (iVar.f218471t == -1) {
            iNextIndex = -1;
        } else {
            ArrayList arrayList = this.H;
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            while (listIterator.hasPrevious()) {
                if (((j5) listIterator.previous()).getItemId() == iVar.f218471t) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            iNextIndex = -1;
        }
        return iNextIndex == -1 ? super.v() : iNextIndex + 1;
    }
}
