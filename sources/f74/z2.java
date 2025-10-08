package f74;

import com.tencent.pigeon.ting.TingTextureInfo;

/* loaded from: classes9.dex */
public final class z2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ a3 f227130d;

    /* renamed from: e */
    public final /* synthetic */ String f227131e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(a3 a3Var, String str) {
        super(1);
        this.f227130d = a3Var;
        this.f227131e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        TingTextureInfo newTextureInfo = (TingTextureInfo) obj;
        kotlin.jvm.internal.o.g(newTextureInfo, "newTextureInfo");
        this.f227130d.f226592e.put(this.f227131e, newTextureInfo);
        return oh5.f0.f319900a;
    }
}
