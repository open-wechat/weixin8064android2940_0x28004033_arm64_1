package sp;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f357783d;

    public g(m mVar) {
        this.f357783d = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = this.f357783d;
        if (mVar.f357805l) {
            return;
        }
        m2.j("MicroMsg.EmojiAnimViewHolder", "delay: recycle", null);
        mVar.b();
        f fVar = mVar.f357811r;
        if (fVar != null) {
            n nVar = ((o) fVar).f357813a.f357816c;
            nVar.getClass();
            nVar.f357812a.remove(mVar);
        }
    }
}
