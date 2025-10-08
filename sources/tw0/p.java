package tw0;

import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public final class p extends b {

    /* renamed from: e */
    public final sw0.a f367442e;

    /* renamed from: f */
    public final List f367443f;

    /* renamed from: g */
    public final boolean f367444g;

    /* renamed from: h */
    public final boolean f367445h;

    /* renamed from: i */
    public final boolean f367446i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(String username, List toSaveList, boolean z16, boolean z17, boolean z18, sw0.a aVar, mw0.j jVar, int i16, kotlin.jvm.internal.i iVar) {
        super(username);
        aVar = (i16 & 32) != 0 ? null : aVar;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(toSaveList, "toSaveList");
        ArrayList arrayList = new ArrayList();
        this.f367443f = arrayList;
        this.f367442e = aVar;
        arrayList.addAll(toSaveList);
        this.f367444g = z16;
        this.f367445h = z17;
        this.f367446i = z18;
    }

    @Override // tw0.m
    public void run() {
        o oVar = new o(this);
        if (x3.e()) {
            oVar.invoke();
        } else {
            x3.h(new n(oVar));
        }
    }
}
