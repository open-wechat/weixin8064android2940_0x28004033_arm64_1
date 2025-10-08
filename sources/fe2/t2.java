package fe2;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.plugin.v9;

/* loaded from: classes.dex */
public final class t2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f228328d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.c f228329e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(ViewGroup viewGroup, td2.c cVar) {
        super(0);
        this.f228328d = viewGroup;
        this.f228329e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new v9(this.f228328d, this.f228329e);
    }
}
