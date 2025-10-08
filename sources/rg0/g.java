package rg0;

import java.util.LinkedList;
import nt0.i8;
import nt0.j8;

/* loaded from: classes10.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f345492d;

    public g(m mVar) {
        this.f345492d = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f345492d;
        int size = ((LinkedList) mVar.f345554l).size();
        i8[] i8VarArr = new i8[size];
        ((LinkedList) mVar.f345554l).toArray(i8VarArr);
        for (int i16 = 0; i16 < size; i16++) {
            i8VarArr[i16].Q();
        }
        zq.g.b(j8.class, new g$$a());
    }
}
