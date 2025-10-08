package qe1;

import android.animation.ObjectAnimator;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ObjectAnimator f336042d;

    /* renamed from: e */
    public final /* synthetic */ t f336043e;

    public p(t tVar, ObjectAnimator objectAnimator) {
        this.f336043e = tVar;
        this.f336042d = objectAnimator;
    }

    @Override // java.lang.Runnable
    public void run() {
        t tVar = this.f336043e;
        tVar.setVisibility(0);
        o oVar = new o(this);
        int i16 = t.f336053q;
        tVar.a();
        LinkedList linkedList = tVar.f336063p;
        ObjectAnimator objectAnimator = this.f336042d;
        linkedList.add(objectAnimator);
        objectAnimator.addListener(new a(tVar, oVar, objectAnimator));
        objectAnimator.start();
    }
}
