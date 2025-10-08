package w63;

import com.tencent.mm.plugin.mmsight.model.CaptureMMProxy;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class d {

    /* renamed from: i, reason: collision with root package name */
    public static int f389223i = 4;

    /* renamed from: a, reason: collision with root package name */
    public final q3[] f389224a;

    /* renamed from: e, reason: collision with root package name */
    public q3 f389228e;

    /* renamed from: f, reason: collision with root package name */
    public final c f389229f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f389230g;

    /* renamed from: b, reason: collision with root package name */
    public int f389225b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f389226c = 0;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f389227d = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final f f389231h = new b(this);

    public d(c cVar) {
        this.f389230g = false;
        this.f389229f = cVar;
        f389223i = -1;
        if (CaptureMMProxy.getInstance() != null) {
            f389223i = CaptureMMProxy.getInstance().getInt(y2.USERINFO_LOCAL_SIGHT_THREADCOUNT_INT_SYNC, -1);
        }
        int i16 = f389223i;
        if (i16 == -1) {
            int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
            f389223i = iAvailableProcessors;
            int iMin = Math.min(4, iAvailableProcessors);
            f389223i = iMin;
            m2.j("MicroMsg.ForwardMgr", "ForwardMgr THREAD_COUNT from runtime %d, availableProcessors: %s", Integer.valueOf(iMin), Integer.valueOf(Runtime.getRuntime().availableProcessors()));
        } else {
            m2.j("MicroMsg.ForwardMgr", "ForwardMgr THREAD_COUNT from config %d", Integer.valueOf(i16));
        }
        int i17 = f389223i;
        this.f389224a = new q3[i17];
        SightVideoJNI.initScaleAndRoateBuffer(i17);
        int i18 = 0;
        while (true) {
            q3[] q3VarArr = this.f389224a;
            if (i18 >= q3VarArr.length) {
                this.f389230g = false;
                return;
            }
            q3VarArr[i18] = new q3("BigSightMediaCodecMP4MuxRecorder_FrameBufProcessMgr_" + i18);
            i18++;
        }
    }

    public final void a() {
        boolean z16;
        LinkedList linkedList = this.f389227d;
        m2.j("MicroMsg.ForwardMgr", "processBufList %d %d", Integer.valueOf(linkedList.size()), Integer.valueOf(this.f389226c));
        while (linkedList.size() != 0) {
            m2.j("MicroMsg.ForwardMgr", "loop processBufList %d %d", Integer.valueOf(linkedList.size()), Integer.valueOf(this.f389226c));
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z16 = false;
                    break;
                }
                g gVar = (g) it.next();
                int i16 = this.f389226c;
                if (i16 == gVar.f389244c) {
                    this.f389226c = i16 + 1;
                    ((a1) this.f389229f).a(gVar.f389243b);
                    linkedList.remove(gVar);
                    z16 = true;
                    break;
                }
            }
            if (!z16) {
                return;
            }
        }
    }

    public void b() {
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.ForwardMgr", "stop FrameBufProcessMgr %s", c4.b(true));
        int i16 = 0;
        while (true) {
            q3[] q3VarArr = this.f389224a;
            if (i16 >= q3VarArr.length) {
                SightVideoJNI.releaseScaleAndRoateBuffer(f389223i);
                this.f389230g = true;
                return;
            } else {
                q3 q3Var = q3VarArr[i16];
                if (q3Var != null) {
                    q3Var.getSerial().f220771b.g();
                    q3VarArr[i16] = null;
                }
                i16++;
            }
        }
    }

    public void finalize() throws Throwable {
        try {
            b();
        } catch (Throwable unused) {
        }
        super.finalize();
    }
}
