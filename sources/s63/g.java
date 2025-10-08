package s63;

import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes4.dex */
public final class g extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f352264d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f352265e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(c0 c0Var, Object obj) {
        super(1);
        this.f352264d = c0Var;
        this.f352265e = obj;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f352264d.f292771d = ((Boolean) obj).booleanValue();
        Object obj2 = this.f352265e;
        synchronized (obj2) {
            try {
                obj2.notifyAll();
            } catch (Exception e16) {
                m2.n("MicroMsg.VideoTransCodeHelper", e16, "", new Object[0]);
            }
        }
        return f0.f319900a;
    }
}
