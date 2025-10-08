package wh1;

import com.tencent.mm.accessibility.core.area.ExpandTouchDelegate;

/* loaded from: classes13.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k f392030d;

    public h(b bVar, k kVar) {
        this.f392030d = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExpandTouchDelegate.expand(this.f392030d.f392043p, 50, 50, 50, 50);
    }
}
