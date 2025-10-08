package ic2;

import com.tencent.mm.plugin.finder.live.multistream.adapter.MultiStreamItemConvertFactory;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class f extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f269256d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar) {
        super(0);
        this.f269256d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new MultiStreamItemConvertFactory(this.f269256d.f269258h);
    }
}
