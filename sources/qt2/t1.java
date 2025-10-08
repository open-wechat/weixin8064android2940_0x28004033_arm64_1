package qt2;

import android.app.ProgressDialog;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.vfs.w6;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public class t1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final String f340035d;

    /* renamed from: e, reason: collision with root package name */
    public final WeakReference f340036e;

    /* renamed from: f, reason: collision with root package name */
    public final WeakReference f340037f;

    /* renamed from: g, reason: collision with root package name */
    public final WeakReference f340038g;

    /* renamed from: h, reason: collision with root package name */
    public final r1 f340039h;

    public t1(String str, a aVar, ProgressDialog progressDialog, RecyclerView recyclerView, r1 r1Var) {
        this.f340035d = str;
        this.f340036e = new WeakReference(aVar);
        this.f340037f = new WeakReference(progressDialog);
        this.f340038g = new WeakReference(recyclerView);
        this.f340039h = r1Var;
    }

    public static void a(t1 t1Var, List list) {
        t1Var.getClass();
        System.currentTimeMillis();
        list.size();
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ft2.k2 k2Var = (ft2.k2) it.next();
            if (!w6.k(k2Var.f233449b)) {
                com.tencent.mm.sdk.platformtools.m2.s("QuerySmartGalleryAlbumMediaTask", "filter non exist media: %s.", k2Var.f233449b);
                linkedList.add(k2Var);
            }
        }
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            list.remove((ft2.k2) it5.next());
        }
        System.currentTimeMillis();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011b  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws android.os.RemoteException {
        /*
            Method dump skipped, instructions count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qt2.t1.run():void");
    }
}
