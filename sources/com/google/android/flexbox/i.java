package com.google.android.flexbox;

/* loaded from: classes14.dex */
public class i {

    /* renamed from: a */
    public int f25886a;

    /* renamed from: b */
    public int f25887b;

    /* renamed from: c */
    public int f25888c;

    /* renamed from: d */
    public int f25889d = 0;

    /* renamed from: e */
    public boolean f25890e;

    /* renamed from: f */
    public boolean f25891f;

    /* renamed from: g */
    public boolean f25892g;

    /* renamed from: h */
    public final /* synthetic */ FlexboxLayoutManager f25893h;

    public i(FlexboxLayoutManager flexboxLayoutManager, h hVar) {
        this.f25893h = flexboxLayoutManager;
    }

    public static void a(i iVar) {
        FlexboxLayoutManager flexboxLayoutManager = iVar.f25893h;
        if (flexboxLayoutManager.l() || !flexboxLayoutManager.f25833i) {
            iVar.f25888c = iVar.f25890e ? flexboxLayoutManager.f25841t.g() : flexboxLayoutManager.f25841t.k();
        } else {
            iVar.f25888c = iVar.f25890e ? flexboxLayoutManager.f25841t.g() : flexboxLayoutManager.getWidth() - flexboxLayoutManager.f25841t.k();
        }
    }

    public static void b(i iVar) {
        iVar.f25886a = -1;
        iVar.f25887b = -1;
        iVar.f25888c = Integer.MIN_VALUE;
        iVar.f25891f = false;
        iVar.f25892g = false;
        FlexboxLayoutManager flexboxLayoutManager = iVar.f25893h;
        if (flexboxLayoutManager.l()) {
            int i16 = flexboxLayoutManager.f25829e;
            if (i16 == 0) {
                iVar.f25890e = flexboxLayoutManager.f25828d == 1;
                return;
            } else {
                iVar.f25890e = i16 == 2;
                return;
            }
        }
        int i17 = flexboxLayoutManager.f25829e;
        if (i17 == 0) {
            iVar.f25890e = flexboxLayoutManager.f25828d == 3;
        } else {
            iVar.f25890e = i17 == 2;
        }
    }

    public String toString() {
        return "AnchorInfo{mPosition=" + this.f25886a + ", mFlexLinePosition=" + this.f25887b + ", mCoordinate=" + this.f25888c + ", mPerpendicularCoordinate=" + this.f25889d + ", mLayoutFromEnd=" + this.f25890e + ", mValid=" + this.f25891f + ", mAssignedFromSavedState=" + this.f25892g + '}';
    }
}
