package lp3;

import com.tencent.mm.plugin.setting.ui.setting.gp;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes7.dex */
public class x0 {

    /* renamed from: a */
    public final boolean f299174a;

    /* renamed from: b */
    public final boolean f299175b;

    /* renamed from: c */
    public final boolean f299176c;

    /* renamed from: d */
    public final CountDownLatch f299177d;

    /* renamed from: e */
    public final q3 f299178e;

    /* renamed from: f */
    public final Object f299179f = new Object();

    /* renamed from: g */
    public final HashSet f299180g = new HashSet();

    /* renamed from: h */
    public final HashSet f299181h = new HashSet();

    /* renamed from: i */
    public final HashSet f299182i = new HashSet();

    /* renamed from: j */
    public final HashSet f299183j = new HashSet();

    /* renamed from: k */
    public w0 f299184k;

    /* renamed from: l */
    public final gp f299185l;

    /* renamed from: m */
    public long f299186m;

    /* renamed from: n */
    public de5.b f299187n;

    public x0(boolean z16, boolean z17, boolean z18, gp gpVar) {
        this.f299174a = z16;
        this.f299175b = z17;
        this.f299176c = z18;
        int i16 = (z17 ? 1 : 0) + (z16 ? 1 : 0) + (z18 ? 1 : 0);
        m2.j("MicroMsg.UnfamiliarContactEngine", "[UnfamiliarContactEngine] count:%s [%s:%s:%s]", Integer.valueOf(i16), Boolean.valueOf(z17), Boolean.valueOf(z16), Boolean.valueOf(z18));
        this.f299177d = new CountDownLatch(i16);
        this.f299178e = new q3("UnfamiliarContactEngine");
        this.f299185l = gpVar;
    }

    public final void a(LinkedList linkedList, int i16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int size = i16 + 10;
        if (size >= linkedList.size()) {
            size = linkedList.size();
        }
        int i17 = size;
        List listSubList = linkedList.subList(i16, i17);
        fs2.t tVar = new fs2.t();
        tVar.f233110b = 8;
        tVar.f233111c = x8.c1(listSubList, ",");
        tVar.f233121m = new t0(this, i17, listSubList, linkedList, jCurrentTimeMillis);
        tVar.f233122n = this.f299178e;
        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(2, tVar);
    }
}
