package mk;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import java.util.ArrayList;
import java.util.Iterator;
import lk.j;

/* loaded from: classes13.dex */
public class b implements e {

    /* renamed from: a, reason: collision with root package name */
    public final String f305670a;

    public b(String str) {
        this.f305670a = str;
    }

    @Override // mk.e
    public void a() {
        ArrayList arrayList;
        Object[] objArr = {this.f305670a};
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioPcmDataTrackRecycleCacheTask", "runTask, appId:%s", objArr);
        j jVarA = j.a();
        synchronized (jVarA.f298526c) {
            Iterator it = jVarA.f298524a.iterator();
            while (it.hasNext()) {
                kk.d dVar = (kk.d) jVarA.f298525b.get((String) it.next());
                if (dVar != null) {
                    dVar.g();
                }
            }
            jVarA.f298524a.clear();
            jVarA.f298525b.clear();
        }
        m2.j("MicroMsg.Mix.AudioPcmDataTrackRecycleCacheTask", "delete all pcm cache File", null);
        j jVarA2 = j.a();
        synchronized (jVarA2.f298526c) {
            arrayList = new ArrayList();
            arrayList.addAll(jVarA2.f298524a);
        }
        if (arrayList.size() > 0) {
            String str = this.f305670a;
            if (arrayList.size() > 0) {
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    String strF = uk.a.f(str, (String) it5.next());
                    r6 r6Var = new r6(strF);
                    if (r6Var.m()) {
                        r6Var.l();
                        int i17 = uk.b.f373543a;
                        m2.j("MicroMsg.Mix.FileUtil", "delete pcm cache file, file:%s", strF);
                    }
                }
            }
        }
    }

    @Override // mk.e
    public void end() {
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioPcmDataTrackRecycleCacheTask", "end task", null);
    }
}
