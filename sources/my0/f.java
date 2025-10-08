package my0;

import com.tencent.mm.mm7zip.IOutCreateArchive;
import com.tencent.stubs.logger.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
public class f implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final File f307708d;

    /* renamed from: e, reason: collision with root package name */
    public final List f307709e;

    /* renamed from: f, reason: collision with root package name */
    public final int f307710f;

    /* renamed from: g, reason: collision with root package name */
    public final IOutCreateArchive f307711g;

    /* renamed from: h, reason: collision with root package name */
    public final String f307712h;

    public f(String str, File file, List list, int i16, IOutCreateArchive iOutCreateArchive, String str2) {
        this.f307710f = -1;
        this.f307709e = list;
        this.f307708d = file;
        this.f307710f = i16;
        this.f307711g = iOutCreateArchive;
        this.f307712h = str2;
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean call() throws Throwable {
        List list = this.f307709e;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        try {
            g gVar = new g();
            d[] dVarArr = new d[list.size()];
            list.toArray(dVarArr);
            gVar.a(dVarArr, this.f307708d.getAbsolutePath(), this.f307711g, this.f307712h);
            Log.i("HdiffApk-SZServer", "multi thread\uff0cpid = " + this.f307710f + "\n,entry count: " + arrayList.size() + "\n\uff0ccost time  = " + (System.currentTimeMillis() - jCurrentTimeMillis));
            return Boolean.TRUE;
        } catch (Exception unused) {
            return Boolean.FALSE;
        }
    }
}
