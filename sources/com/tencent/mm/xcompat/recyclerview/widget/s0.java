package com.tencent.mm.xcompat.recyclerview.widget;

import android.view.View;
import com.tencent.mm.xcompat.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class s0 implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f201253a;

    public s0(RecyclerView recyclerView) {
        this.f201253a = recyclerView;
    }

    public void a(b bVar) {
        int i16 = bVar.f201075a;
        RecyclerView recyclerView = this.f201253a;
        if (i16 == 1) {
            recyclerView.f201031t.getClass();
            return;
        }
        if (i16 == 2) {
            recyclerView.f201031t.getClass();
        } else if (i16 == 4) {
            recyclerView.f201031t.getClass();
        } else {
            if (i16 != 8) {
                return;
            }
            recyclerView.f201031t.getClass();
        }
    }

    public y1 b(int i16) {
        RecyclerView recyclerView = this.f201253a;
        int iH = recyclerView.f201017i.h();
        int i17 = 0;
        y1 y1Var = null;
        while (true) {
            if (i17 >= iH) {
                break;
            }
            y1 y1VarK = RecyclerView.K(recyclerView.f201017i.g(i17));
            if (y1VarK != null && !y1VarK.r() && y1VarK.f201327f == i16) {
                if (!recyclerView.f201017i.j(y1VarK.f201325d)) {
                    y1Var = y1VarK;
                    break;
                }
                y1Var = y1VarK;
            }
            i17++;
        }
        if (y1Var == null) {
            return null;
        }
        if (!recyclerView.f201017i.j(y1Var.f201325d)) {
            return y1Var;
        }
        boolean z16 = RecyclerView.R1;
        return null;
    }

    public void c(int i16, int i17, Object obj) {
        int i18;
        int i19;
        RecyclerView recyclerView = this.f201253a;
        int iH = recyclerView.f201017i.h();
        int i26 = i17 + i16;
        for (int i27 = 0; i27 < iH; i27++) {
            View viewG = recyclerView.f201017i.g(i27);
            y1 y1VarK = RecyclerView.K(viewG);
            if (y1VarK != null && !y1VarK.y() && (i19 = y1VarK.f201327f) >= i16 && i19 < i26) {
                y1VarK.d(2);
                y1VarK.c(obj);
                ((RecyclerView.LayoutParams) viewG.getLayoutParams()).f201049c = true;
            }
        }
        n1 n1Var = recyclerView.f201014f;
        ArrayList arrayList = n1Var.f201212c;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                recyclerView.C1 = true;
                return;
            }
            y1 y1Var = (y1) arrayList.get(size);
            if (y1Var != null && (i18 = y1Var.f201327f) >= i16 && i18 < i26) {
                y1Var.d(2);
                n1Var.f(size);
            }
        }
    }

    public void d(int i16, int i17) {
        RecyclerView recyclerView = this.f201253a;
        int iH = recyclerView.f201017i.h();
        for (int i18 = 0; i18 < iH; i18++) {
            y1 y1VarK = RecyclerView.K(recyclerView.f201017i.g(i18));
            if (y1VarK != null && !y1VarK.y() && y1VarK.f201327f >= i16) {
                if (RecyclerView.S1) {
                    y1VarK.toString();
                }
                y1VarK.v(i17, false);
                recyclerView.f201044y1.f201273f = true;
            }
        }
        ArrayList arrayList = recyclerView.f201014f.f201212c;
        int size = arrayList.size();
        for (int i19 = 0; i19 < size; i19++) {
            y1 y1Var = (y1) arrayList.get(i19);
            if (y1Var != null && y1Var.f201327f >= i16) {
                if (RecyclerView.S1) {
                    y1Var.toString();
                }
                y1Var.v(i17, false);
            }
        }
        recyclerView.requestLayout();
        recyclerView.B1 = true;
    }

    public void e(int i16, int i17) {
        int i18;
        int i19;
        int i26;
        int i27;
        int i28;
        int i29;
        int i36;
        RecyclerView recyclerView = this.f201253a;
        int iH = recyclerView.f201017i.h();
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
            y1 y1VarK = RecyclerView.K(recyclerView.f201017i.g(i38));
            if (y1VarK != null && (i36 = y1VarK.f201327f) >= i19 && i36 <= i18) {
                if (RecyclerView.S1) {
                    y1VarK.toString();
                }
                if (y1VarK.f201327f == i16) {
                    y1VarK.v(i17 - i16, false);
                } else {
                    y1VarK.v(i26, false);
                }
                recyclerView.f201044y1.f201273f = true;
            }
        }
        n1 n1Var = recyclerView.f201014f;
        n1Var.getClass();
        if (i16 < i17) {
            i28 = i16;
            i27 = i17;
        } else {
            i27 = i16;
            i28 = i17;
            i37 = 1;
        }
        ArrayList arrayList = n1Var.f201212c;
        int size = arrayList.size();
        for (int i39 = 0; i39 < size; i39++) {
            y1 y1Var = (y1) arrayList.get(i39);
            if (y1Var != null && (i29 = y1Var.f201327f) >= i28 && i29 <= i27) {
                if (i29 == i16) {
                    y1Var.v(i17 - i16, false);
                } else {
                    y1Var.v(i37, false);
                }
                if (RecyclerView.S1) {
                    y1Var.toString();
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.B1 = true;
    }
}
