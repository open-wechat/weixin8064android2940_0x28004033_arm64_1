package u15;

import android.content.Intent;
import oh5.f0;

/* loaded from: classes11.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l f368978d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar) {
        super(0);
        this.f368978d = lVar;
    }

    @Override // di5.a
    public Object invoke() throws ClassNotFoundException {
        Intent intent = new Intent();
        l lVar = this.f368978d;
        int i16 = l.f368979f;
        int i17 = l.f368979f;
        l.f368979f = i17 + 1;
        intent.putExtra("KEY_COUNTER", i17);
        lVar.b(intent);
        return f0.f319900a;
    }
}
