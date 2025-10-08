package ct0;

import com.tencent.mm.mm_compose.MMComposeView;
import di5.p;
import j1.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes12.dex */
public final class b extends q implements p {

    /* renamed from: d */
    public final /* synthetic */ MMComposeView f205872d;

    /* renamed from: e */
    public final /* synthetic */ int f205873e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(MMComposeView mMComposeView, int i16) {
        super(2);
        this.f205872d = mMComposeView;
        this.f205873e = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f205873e | 1;
        this.f205872d.a((o) obj, i16);
        return f0.f319900a;
    }
}
