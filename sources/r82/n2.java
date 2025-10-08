package r82;

import com.tencent.mm.sdk.platformtools.a3;
import tw4.u7;

/* loaded from: classes.dex */
public final class n2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f343261d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(boolean z16) {
        super(0);
        this.f343261d = z16;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f343261d) {
            u7.makeText(a3.f181960a, "\u52a0\u5165\u8f85\u5531", 0).show();
        } else {
            u7.makeText(a3.f181960a, "\u9000\u51fa\u8f85\u5531", 0).show();
        }
        return oh5.f0.f319900a;
    }
}
