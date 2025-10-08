package ft2;

import android.net.Uri;
import android.os.RemoteException;
import java.util.HashSet;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class t1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f233524d;

    public t1(w1 w1Var) {
        this.f233524d = w1Var;
    }

    @Override // java.lang.Runnable
    public void run() throws RemoteException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaQueryService", "real run, %s.", this);
        w1 w1Var = this.f233524d;
        LinkedList linkedListB = w1Var.f233542e.b();
        HashSet hashSet = w1Var.f233538a;
        int size = hashSet.size();
        j1[] j1VarArr = new j1[size];
        hashSet.toArray(j1VarArr);
        for (int i16 = 0; i16 < size; i16++) {
            j1VarArr[i16].v6(linkedListB);
        }
        Uri uri = n2.f233458e;
        LinkedList linkedListF = m2.f233455a.f();
        HashSet hashSet2 = w1Var.f233539b;
        int size2 = hashSet2.size();
        j1[] j1VarArr2 = new j1[size2];
        hashSet2.toArray(j1VarArr2);
        for (int i17 = 0; i17 < size2; i17++) {
            j1VarArr2[i17].v6(linkedListF);
        }
    }

    public String toString() {
        return super.toString() + "|queryAlbums";
    }
}
