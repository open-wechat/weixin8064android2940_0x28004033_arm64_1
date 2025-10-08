package xa2;

import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.q;
import xd2.p;

/* loaded from: classes3.dex */
public final class d extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f421839d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(p pVar) {
        super(1);
        this.f421839d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        p pVar = (p) obj;
        p pVar2 = this.f421839d;
        return Boolean.valueOf(x8.D0(pVar2 != null ? pVar2.f422719a : null, pVar.f422719a));
    }
}
