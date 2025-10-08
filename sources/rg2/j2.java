package rg2;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import sf2.j5;

/* loaded from: classes2.dex */
public final class j2 {

    /* renamed from: a */
    public static final j2 f345725a = new j2();

    public final ArrayList a(int i16, int i17, RecyclerView recyclerView, WxRecyclerAdapter wxRecyclerAdapter, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        if (i16 <= i17) {
            while (true) {
                j5 j5Var = (j5) ph5.n0.Y(wxRecyclerAdapter.getData(), i16);
                if (j5Var != null) {
                    j2 j2Var = f345725a;
                    boolean z16 = true;
                    if (j5Var instanceof vg2.b) {
                        ah2.b bVarB = j2Var.b(arrayList, j5Var, i16, recyclerView, wxRecyclerAdapter);
                        if (bVarB != null) {
                            arrayList2.add(bVarB);
                        }
                    } else if (j5Var instanceof sf2.f1) {
                        ah2.b bVarB2 = j2Var.b(arrayList, j5Var, i16, recyclerView, wxRecyclerAdapter);
                        if (bVarB2 != null) {
                            arrayList2.add(bVarB2);
                        }
                    } else if (j5Var instanceof ug2.c) {
                        ah2.b bVarB3 = j2Var.b(arrayList, j5Var, i16, recyclerView, wxRecyclerAdapter);
                        if (bVarB3 != null) {
                            arrayList2.add(bVarB3);
                        }
                    } else if (j5Var instanceof ug2.g0) {
                        ah2.b bVarB4 = j2Var.b(arrayList, j5Var, i16, recyclerView, wxRecyclerAdapter);
                        if (bVarB4 != null) {
                            arrayList2.add(bVarB4);
                        }
                    } else {
                        z16 = false;
                    }
                    if (!z16) {
                        Object objS0 = wxRecyclerAdapter.s0(j5Var.h());
                        ah2.a aVar = objS0 instanceof ah2.a ? (ah2.a) objS0 : null;
                        if (aVar != null) {
                            ArrayList arrayListA = aVar.a(arrayList);
                            if (arrayListA.size() > 0) {
                                arrayList2.addAll(arrayListA);
                            }
                        }
                    }
                }
                if (i16 == i17) {
                    break;
                }
                i16++;
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:196:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ah2.b b(java.util.ArrayList r16, sf2.j5 r17, int r18, androidx.recyclerview.widget.RecyclerView r19, com.tencent.mm.view.recyclerview.WxRecyclerAdapter r20) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rg2.j2.b(java.util.ArrayList, sf2.j5, int, androidx.recyclerview.widget.RecyclerView, com.tencent.mm.view.recyclerview.WxRecyclerAdapter):ah2.b");
    }

    public final ArrayList c(RecyclerView recyclerView, WxRecyclerAdapter adapter, ArrayList collectScene) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(collectScene, "collectScene");
        ArrayList arrayList = new ArrayList();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            arrayList.addAll(a(linearLayoutManager.w(), linearLayoutManager.y(), recyclerView, adapter, collectScene));
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            arrayList.addAll(a(staggeredGridLayoutManager.u(new int[staggeredGridLayoutManager.f7602d])[0], staggeredGridLayoutManager.v(new int[staggeredGridLayoutManager.f7602d])[staggeredGridLayoutManager.f7602d - 1], recyclerView, adapter, collectScene));
        }
        return arrayList;
    }
}
