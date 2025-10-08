package a02;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import kotlin.jvm.internal.q;
import ug0.o;

/* loaded from: classes3.dex */
public final class k extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f94d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(o oVar) {
        super(0);
        this.f94d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new LifecycleScope("FavTagsService", this.f94d, 0, 4, null);
    }
}
