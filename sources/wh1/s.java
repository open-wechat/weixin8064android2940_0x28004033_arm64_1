package wh1;

import com.tencent.mm.plugin.ball.ui.z;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes6.dex */
public class s implements tw4.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f392054a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f392055b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f392056c;

    public s(t tVar, AtomicInteger atomicInteger, v vVar) {
        this.f392056c = tVar;
        this.f392054a = atomicInteger;
        this.f392055b = vVar;
    }

    @Override // tw4.d
    public void onComplete(boolean z16) {
        if (!z16 && this.f392054a.getAndIncrement() < 1) {
            tw4.f.c(this.f392056c.getActivity(), new r(this));
            return;
        }
        v vVar = this.f392055b;
        if (vVar != null) {
            ((z) vVar).a(z16);
        }
    }
}
