package wo;

import java.util.ArrayList;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f394058d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f394059e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f394060f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(int i16, h0 h0Var, boolean z16) {
        super(0);
        this.f394058d = i16;
        this.f394059e = h0Var;
        this.f394060f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        return "itemType=" + this.f394058d + ", cacheListSize=" + ((ArrayList) this.f394059e.f292782d).size() + ", isCacheEmpty=" + this.f394060f;
    }
}
