package l84;

import com.tencent.unit_rc.WeakPtr;

/* loaded from: classes9.dex */
public final class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t f296725d;

    public s(t tVar) {
        this.f296725d = tVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        do5.g gVar;
        do5.m mVarG0;
        t tVar = this.f296725d;
        WeakPtr weakPtr = tVar.f296728c;
        if (((weakPtr == null || (gVar = (do5.g) weakPtr.lock()) == null || (mVarG0 = ((do5.i) gVar).g0()) == null) ? 0 : mVarG0.c()) == 3) {
            tVar.f296726a.stopForeground(false);
        }
    }
}
