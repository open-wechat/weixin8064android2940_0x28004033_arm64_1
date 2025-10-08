package gt4;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.Serializable;

/* loaded from: classes13.dex */
public abstract class b extends c implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public final String f255824d = getClass().getSimpleName();

    @Override // gt4.c
    public void a() {
        m2.j("LogStateTransitionState", "entering " + this.f255824d, null);
    }

    @Override // gt4.c
    public void b() {
        m2.j("LogStateTransitionState", "exiting " + this.f255824d, null);
    }
}
