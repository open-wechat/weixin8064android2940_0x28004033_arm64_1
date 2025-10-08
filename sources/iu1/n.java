package iu1;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes12.dex */
public final class n extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1.t f272500d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderObject f272501e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f272502f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f272503g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(v1.t tVar, FinderObject finderObject, int i16, int i17) {
        super(2);
        this.f272500d = tVar;
        this.f272501e = finderObject;
        this.f272502f = i16;
        this.f272503g = i17;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f272502f | 1;
        i0.f(this.f272500d, this.f272501e, (j1.o) obj, i16, this.f272503g);
        return oh5.f0.f319900a;
    }
}
