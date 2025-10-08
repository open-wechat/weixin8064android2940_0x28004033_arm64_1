package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class bf extends p04.o {

    /* renamed from: b, reason: collision with root package name */
    public final int f163812b;

    /* renamed from: c, reason: collision with root package name */
    public final CharSequence f163813c;

    public bf(int i16, CharSequence lastRangeDesc) {
        kotlin.jvm.internal.o.g(lastRangeDesc, "lastRangeDesc");
        this.f163812b = i16;
        this.f163813c = lastRangeDesc;
    }

    @Override // p04.o
    public List c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p04.q(2, 0, R.string.jbz, R.string.f48985jc1));
        arrayList.add(new p04.q(2, 1, R.string.jbt, R.string.jbk));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new p04.q(3, 0, R.string.jbz, R.string.f48984jc0));
        arrayList2.add(new p04.q(3, 1, R.string.jbt, R.string.jbb));
        ArrayList arrayList3 = new ArrayList();
        ph5.p0 p0Var = ph5.p0.f327427d;
        arrayList3.add(new p04.r(0, R.string.jbq, R.string.jbr, p0Var, null, null, 48, null));
        arrayList3.add(new p04.r(1, R.string.jbo, R.string.jbp, p0Var, null, null, 48, null));
        arrayList3.add(new p04.r(2, R.string.jbj, R.string.jbk, arrayList, null, null, 48, null));
        CharSequence charSequence = this.f163813c;
        int i16 = this.f163812b;
        if (i16 == 2 && !kotlin.jvm.internal.o.b(charSequence, "")) {
            arrayList3.add(new p04.r(5, 0, 0, p0Var, charSequence, null, 32, null));
        }
        arrayList3.add(new p04.r(3, R.string.jba, R.string.jbb, arrayList2, null, null, 48, null));
        if (i16 == 3 && !kotlin.jvm.internal.o.b(charSequence, "")) {
            arrayList3.add(new p04.r(5, 0, 0, p0Var, charSequence, null, 32, null));
        }
        return arrayList3;
    }

    @Override // p04.o
    public int f(int i16) {
        return i16 == 5 ? is4.a.d(com.tencent.mm.sdk.platformtools.a3.f181960a, R.color.f35572fp) : super.f(i16);
    }

    @Override // p04.o
    public int j(int i16) {
        if (i16 == 5) {
            return 8;
        }
        super.j(i16);
        return 0;
    }

    @Override // p04.o
    public int k(int i16) {
        return i16 == 5 ? is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36539dj) : super.k(i16);
    }

    @Override // p04.o
    public int m(int i16) {
        if (i16 == 0 || i16 == 1) {
            return 0;
        }
        return i16 != 2 ? 8 : 8;
    }
}
