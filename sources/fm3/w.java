package fm3;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes3.dex */
public final class w extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f231877d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(di5.l lVar) {
        super(3);
        this.f231877d = lVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        m2.e("MicroMsg.RingtonePlayer", "onTPPlayError, errorCode:" + iIntValue + ", errorType:" + iIntValue2, null);
        this.f231877d.invoke(new IllegalStateException("MMCdnTPPlayer play error! code:" + iIntValue + ", type:" + iIntValue2));
        return f0.f319900a;
    }
}
