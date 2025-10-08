package dw0;

import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f216685d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f216686e;

    public n(l lVar, k kVar, i8 i8Var) {
        this.f216685d = kVar;
        this.f216686e = i8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((com.tencent.mm.ui.chatting.w0) this.f216685d).p(this.f216686e);
    }
}
