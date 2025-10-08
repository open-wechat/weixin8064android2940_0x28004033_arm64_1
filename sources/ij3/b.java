package ij3;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes9.dex */
public final class b implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final FinderObject f270502d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f270503e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f270504f;

    public b(FinderObject finderObject, boolean z16, boolean z17, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 2) != 0 ? false : z16;
        z17 = (i16 & 4) != 0 ? false : z17;
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        this.f270502d = finderObject;
        this.f270503e = z16;
        this.f270504f = z17;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f270502d.getId();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
