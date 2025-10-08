package vl3;

import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class k extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final int f384337e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.p f384338f;

    /* renamed from: g, reason: collision with root package name */
    public final di5.p f384339g;

    public k(int i16, di5.p onClickAvatar, di5.p onClickAuthor) {
        kotlin.jvm.internal.o.g(onClickAvatar, "onClickAvatar");
        kotlin.jvm.internal.o.g(onClickAuthor, "onClickAuthor");
        this.f384337e = i16;
        this.f384338f = onClickAvatar;
        this.f384339g = onClickAuthor;
    }

    @Override // c75.r
    public int e() {
        int i16 = this.f384337e;
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? R.layout.f45427ch1 : R.layout.cgz : R.layout.f45430ch4 : R.layout.f45427ch1;
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01b9  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r10, c75.c r11, int r12, int r13, boolean r14, java.util.List r15) {
        /*
            Method dump skipped, instructions count: 599
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vl3.k.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
