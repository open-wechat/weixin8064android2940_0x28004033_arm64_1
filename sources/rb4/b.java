package rb4;

import ah0.v;
import com.tencent.mm.plugin.vlog.model.z;
import com.tencent.mm.plugin.vlog.ui.fake.VLogFakePlayActivity;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class b extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ VLogFakePlayActivity f344084d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(VLogFakePlayActivity vLogFakePlayActivity) {
        super(1);
        this.f344084d = vLogFakePlayActivity;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        z it = (z) obj;
        o.g(it, "it");
        v.V(new a(this.f344084d, it));
        return f0.f319900a;
    }
}
