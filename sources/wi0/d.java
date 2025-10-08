package wi0;

import com.tencent.mm.live.core.view.LivePreviewView;
import di5.p;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class d implements b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LivePreviewView f392185a;

    public d(LivePreviewView livePreviewView) {
        this.f392185a = livePreviewView;
    }

    @Override // wi0.b
    public void a() {
        LivePreviewView livePreviewView = this.f392185a;
        Iterator it = livePreviewView.getTouchCallbackWeakList().iterator();
        while (it.hasNext()) {
            b bVar = (b) ((WeakReference) it.next()).get();
            if (bVar != null) {
                bVar.a();
            }
        }
        p pVar = livePreviewView.f64614n;
        if (pVar != null) {
        }
    }

    @Override // wi0.b
    public void b() {
        LivePreviewView livePreviewView = this.f392185a;
        Iterator it = livePreviewView.getTouchCallbackWeakList().iterator();
        while (it.hasNext()) {
            b bVar = (b) ((WeakReference) it.next()).get();
            if (bVar != null) {
                bVar.b();
            }
        }
        p pVar = livePreviewView.f64614n;
        if (pVar != null) {
            Boolean bool = Boolean.FALSE;
        }
    }

    @Override // wi0.b
    public boolean c(float f16, float f17, int i16, int i17, long j16) {
        b bVar;
        LivePreviewView livePreviewView = this.f392185a;
        Iterator it = livePreviewView.getTouchCallbackWeakList().iterator();
        while (it.hasNext() && ((bVar = (b) ((WeakReference) it.next()).get()) == null || !bVar.c(f16, f17, i16, i17, j16))) {
        }
        p pVar = livePreviewView.f64614n;
        if (pVar == null) {
            return false;
        }
        return false;
    }

    @Override // wi0.b
    public void d() {
        di5.a aVar = this.f392185a.f64616p;
        if (aVar != null) {
        }
    }

    @Override // wi0.b
    public boolean e(float f16, float f17) {
        b bVar;
        LivePreviewView livePreviewView = this.f392185a;
        Iterator it = livePreviewView.getTouchCallbackWeakList().iterator();
        while (it.hasNext() && ((bVar = (b) ((WeakReference) it.next()).get()) == null || !bVar.e(f16, f17))) {
        }
        p pVar = livePreviewView.f64614n;
        if (pVar == null) {
            return false;
        }
        return false;
    }
}
