package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class b2 implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f7648a;

    public b2(RecyclerView recyclerView) {
        this.f7648a = recyclerView;
    }

    public void a(b bVar) {
        int i16 = bVar.f7643a;
        RecyclerView recyclerView = this.f7648a;
        if (i16 == 1) {
            recyclerView.f7579s.onItemsAdded(recyclerView, bVar.f7644b, bVar.f7646d);
            return;
        }
        if (i16 == 2) {
            recyclerView.f7579s.onItemsRemoved(recyclerView, bVar.f7644b, bVar.f7646d);
        } else if (i16 == 4) {
            recyclerView.f7579s.onItemsUpdated(recyclerView, bVar.f7644b, bVar.f7646d, bVar.f7645c);
        } else {
            if (i16 != 8) {
                return;
            }
            recyclerView.f7579s.onItemsMoved(recyclerView, bVar.f7644b, bVar.f7646d, 1);
        }
    }

    public void b(int i16, int i17, Object obj) {
        int i18;
        int i19;
        RecyclerView recyclerView = this.f7648a;
        int iH = recyclerView.f7566h.h();
        int i26 = i17 + i16;
        for (int i27 = 0; i27 < iH; i27++) {
            View viewG = recyclerView.f7566h.g(i27);
            h3 h3VarW0 = RecyclerView.w0(viewG);
            if (h3VarW0 != null && !h3VarW0.shouldIgnore() && (i19 = h3VarW0.mPosition) >= i16 && i19 < i26) {
                h3VarW0.addFlags(2);
                h3VarW0.addChangePayload(obj);
                ((RecyclerView.LayoutParams) viewG.getLayoutParams()).f7599f = true;
            }
        }
        w2 w2Var = recyclerView.f7563e;
        ArrayList arrayList = w2Var.f7956c;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                recyclerView.C1 = true;
                return;
            }
            h3 h3Var = (h3) arrayList.get(size);
            if (h3Var != null && (i18 = h3Var.mPosition) >= i16 && i18 < i26) {
                h3Var.addFlags(2);
                w2Var.h(size);
            }
        }
    }

    public void c(int i16, int i17) {
        RecyclerView recyclerView = this.f7648a;
        int iH = recyclerView.f7566h.h();
        for (int i18 = 0; i18 < iH; i18++) {
            h3 h3VarW0 = RecyclerView.w0(recyclerView.f7566h.g(i18));
            if (h3VarW0 != null && !h3VarW0.shouldIgnore() && h3VarW0.mPosition >= i16) {
                h3VarW0.offsetPosition(i17, false);
                recyclerView.f7594y1.f7702f = true;
            }
        }
        ArrayList arrayList = recyclerView.f7563e.f7956c;
        int size = arrayList.size();
        for (int i19 = 0; i19 < size; i19++) {
            h3 h3Var = (h3) arrayList.get(i19);
            if (h3Var != null && h3Var.mPosition >= i16) {
                h3Var.offsetPosition(i17, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.B1 = true;
    }

    public void d(int i16, int i17) {
        int i18;
        int i19;
        int i26;
        int i27;
        int i28;
        int i29;
        int i36;
        RecyclerView recyclerView = this.f7648a;
        int iH = recyclerView.f7566h.h();
        int i37 = -1;
        if (i16 < i17) {
            i19 = i16;
            i18 = i17;
            i26 = -1;
        } else {
            i18 = i16;
            i19 = i17;
            i26 = 1;
        }
        for (int i38 = 0; i38 < iH; i38++) {
            h3 h3VarW0 = RecyclerView.w0(recyclerView.f7566h.g(i38));
            if (h3VarW0 != null && (i36 = h3VarW0.mPosition) >= i19 && i36 <= i18) {
                if (i36 == i16) {
                    h3VarW0.offsetPosition(i17 - i16, false);
                } else {
                    h3VarW0.offsetPosition(i26, false);
                }
                recyclerView.f7594y1.f7702f = true;
            }
        }
        w2 w2Var = recyclerView.f7563e;
        w2Var.getClass();
        if (i16 < i17) {
            i28 = i16;
            i27 = i17;
        } else {
            i27 = i16;
            i28 = i17;
            i37 = 1;
        }
        ArrayList arrayList = w2Var.f7956c;
        int size = arrayList.size();
        for (int i39 = 0; i39 < size; i39++) {
            h3 h3Var = (h3) arrayList.get(i39);
            if (h3Var != null && (i29 = h3Var.mPosition) >= i28 && i29 <= i27) {
                if (i29 == i16) {
                    h3Var.offsetPosition(i17 - i16, false);
                } else {
                    h3Var.offsetPosition(i37, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.B1 = true;
    }
}
