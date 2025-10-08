package com.tencent.mm.ui.contact;

import java.util.List;

/* loaded from: classes7.dex */
public abstract class z4 extends o4 {

    /* renamed from: i, reason: collision with root package name */
    public final boolean f194327i;

    /* renamed from: m, reason: collision with root package name */
    public final List f194328m;

    public z4(k4 k4Var, List list, boolean z16, boolean z17, boolean z18) {
        this(k4Var, list, z16, z17, 0, z18);
    }

    public int r(String str) {
        return -1;
    }

    public void s() {
    }

    public z4(k4 k4Var, List list, boolean z16, boolean z17) {
        this(k4Var, list, z16, z17, 0);
    }

    public z4(k4 k4Var, List list, boolean z16, boolean z17, int i16) {
        this(k4Var, list, z16, z17, i16, false);
    }

    public z4(k4 k4Var, List list, boolean z16, boolean z17, int i16, boolean z18) {
        super(k4Var, z17, i16, z18);
        this.f194328m = list;
        this.f194327i = z16;
    }
}
