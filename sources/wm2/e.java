package wm2;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes2.dex */
public final class e extends kotlin.jvm.internal.q implements di5.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f393593d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(n nVar) {
        super(7);
        this.f393593d = nVar;
    }

    @Override // di5.u
    public Object K(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        String rLink = (String) obj3;
        String title = (String) obj4;
        kotlin.jvm.internal.o.g(rLink, "rLink");
        kotlin.jvm.internal.o.g(title, "title");
        n nVar = this.f393593d;
        ah0.v.V(new d(nVar, ((Number) obj).intValue(), rLink, title, ((Number) obj5).intValue(), ((Number) obj6).intValue(), (FinderJumpInfo) obj7, (String) obj2));
        return oh5.f0.f319900a;
    }
}
