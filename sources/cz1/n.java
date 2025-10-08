package cz1;

import com.tencent.mm.sdk.platformtools.f8;
import rg0.j1;

/* loaded from: classes8.dex */
public class n extends f8 {

    /* renamed from: h */
    public final /* synthetic */ String f207015h;

    /* renamed from: i */
    public final /* synthetic */ int f207016i;

    /* renamed from: j */
    public final /* synthetic */ int f207017j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar, long j16, Boolean bool, boolean z16, String str, int i16, int i17) {
        super(j16, bool, z16);
        this.f207015h = str;
        this.f207016i = i16;
        this.f207017j = i17;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        j1.n().f345592b.a(782, new m(this));
        j1.n().f345592b.g(new dz1.a(this.f207015h, this.f207016i, this.f207017j));
        return Boolean.TRUE;
    }
}
