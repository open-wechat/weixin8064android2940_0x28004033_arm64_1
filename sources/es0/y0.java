package es0;

import com.tencent.maas.model.MJMusicInfo;

/* loaded from: classes12.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ MJMusicInfo f223593d;

    /* renamed from: e */
    public final /* synthetic */ di5.a f223594e;

    /* renamed from: f */
    public final /* synthetic */ int f223595f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(MJMusicInfo mJMusicInfo, di5.a aVar, int i16) {
        super(2);
        this.f223593d = mJMusicInfo;
        this.f223594e = aVar;
        this.f223595f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f223595f | 1;
        z0.j(this.f223593d, this.f223594e, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
