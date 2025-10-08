package x94;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.tav.coremedia.TimeUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import qp4.m1;
import wq4.ma6;

/* loaded from: classes13.dex */
public class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final String f421729d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f421730e;

    public n0(r0 r0Var, String str) {
        this.f421730e = r0Var;
        this.f421729d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        ma6 ma6Var;
        String str = this.f421729d;
        r6 r6Var = new r6(str);
        if (!r6Var.m()) {
            m2.j("MicroMsg.TopStory.TopStoryPreloadMgr", "DeleteVideoCacheTask folder %s not exist", str);
            return;
        }
        r6[] r6VarArrE = r6Var.E();
        Object[] objArr = new Object[4];
        r0 r0Var = this.f421730e;
        objArr[0] = Integer.valueOf(r0Var.f421742d.size());
        objArr[1] = Integer.valueOf(r0Var.f421741c.size());
        objArr[2] = Integer.valueOf(r6VarArrE != null ? r6VarArrE.length : 0);
        objArr[3] = str;
        m2.j("MicroMsg.TopStory.TopStoryPreloadMgr", "DeleteVideoCacheTask preloadSize: %d cacheSize: %d folderSize: %d folderPath: %s", objArr);
        if (r6VarArrE == null || r6VarArrE.length <= 10) {
            return;
        }
        ArrayList arrayList = new ArrayList(r6VarArrE.length);
        for (r6 r6Var2 : r6VarArrE) {
            arrayList.add(r6Var2);
        }
        Collections.sort(arrayList, new m0(this));
        m2.j("MicroMsg.TopStory.TopStoryPreloadMgr", "First: %s Last: %s", m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, ((r6) arrayList.get(0)).y() / 1000), m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, ((r6) arrayList.get(arrayList.size() - 1)).y() / 1000));
        List<r6> listSubList = arrayList.subList(10, arrayList.size());
        b bVar = r0Var.f421739a;
        String strC = (bVar == null || (ma6Var = bVar.B2().f421714d) == null) ? "" : o94.u.c(ma6Var.f404806h, ma6Var.f404818v);
        for (r6 r6Var3 : listSubList) {
            String str2 = r6Var3.getName().split("\\.")[0];
            if (!str2.equals(strC) && !r0Var.f421742d.contains(str2)) {
                m2.j("MicroMsg.TopStory.TopStoryPreloadMgr", "Delete cache video %s %s", r6Var3.getName(), m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, r6Var3.y() / 1000));
                r0Var.f421741c.remove(str2);
                r6Var3.l();
            }
        }
    }
}
