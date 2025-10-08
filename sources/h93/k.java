package h93;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;

/* loaded from: classes9.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l f260175d;

    /* renamed from: e */
    public final /* synthetic */ MultiTaskInfo f260176e;

    /* renamed from: f */
    public final /* synthetic */ k75.a f260177f;

    public k(l lVar, MultiTaskInfo multiTaskInfo, k75.a aVar) {
        this.f260175d = lVar;
        this.f260176e = multiTaskInfo;
        this.f260177f = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f260175d.l(this.f260176e, this.f260177f);
    }
}
