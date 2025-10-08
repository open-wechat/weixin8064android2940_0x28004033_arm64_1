package es0;

import com.tencent.maas.model.MJMusicInfo;

/* loaded from: classes6.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ MJMusicInfo f223583d;

    /* renamed from: e */
    public final /* synthetic */ a1 f223584e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f223585f;

    /* renamed from: g */
    public final /* synthetic */ int f223586g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(MJMusicInfo mJMusicInfo, a1 a1Var, di5.a aVar, int i16) {
        super(2);
        this.f223583d = mJMusicInfo;
        this.f223584e = a1Var;
        this.f223585f = aVar;
        this.f223586g = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f223586g | 1;
        a1 a1Var = this.f223584e;
        di5.a aVar = this.f223585f;
        z0.f(this.f223583d, a1Var, aVar, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
