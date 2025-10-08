package nu0;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.Serializable;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes14.dex */
public class d implements Serializable {

    /* renamed from: d */
    public final List f314685d = new CopyOnWriteArrayList();

    /* renamed from: e */
    public final List f314686e = new CopyOnWriteArrayList();

    /* renamed from: f */
    public final List f314687f = new CopyOnWriteArrayList();

    /* renamed from: g */
    public final List f314688g = new CopyOnWriteArrayList();

    /* renamed from: h */
    public final List f314689h = new CopyOnWriteArrayList();

    /* renamed from: i */
    public final List f314690i = new CopyOnWriteArrayList();

    /* renamed from: m */
    public final List f314691m = new CopyOnWriteArrayList();

    /* renamed from: n */
    public final List f314692n = new CopyOnWriteArrayList();

    /* renamed from: o */
    public final List f314693o = new CopyOnWriteArrayList();

    /* renamed from: p */
    public final List f314694p = new CopyOnWriteArrayList();

    /* renamed from: q */
    public final List f314695q = new CopyOnWriteArrayList();

    /* renamed from: r */
    public final List f314696r = new CopyOnWriteArrayList();

    /* renamed from: s */
    public final List f314697s = new CopyOnWriteArrayList();

    /* renamed from: t */
    public final List f314698t = new CopyOnWriteArrayList();

    /* renamed from: u */
    public final List f314699u = new CopyOnWriteArrayList();

    /* renamed from: v */
    public final List f314700v = new CopyOnWriteArrayList();

    /* renamed from: w */
    public final List f314701w = new CopyOnWriteArrayList();

    /* renamed from: x */
    public final List f314702x = new CopyOnWriteArrayList();

    /* renamed from: y */
    public final List f314703y = new CopyOnWriteArrayList();

    /* renamed from: z */
    public final List f314704z = new CopyOnWriteArrayList();
    public final List A = new CopyOnWriteArrayList();
    public final List B = new CopyOnWriteArrayList();
    public final List C = new CopyOnWriteArrayList();

    public void a(List list, List list2) {
        if (list.size() > 10000) {
            for (int i16 = 0; i16 < list2.size() + 100; i16++) {
                try {
                    list.remove(0);
                } catch (Exception e16) {
                    m2.e("MicroMsg.ActiveDetector.ProcessDetector", "addDelayedMsgList %s", e16.getMessage());
                }
            }
        }
        list.addAll(list2);
    }

    public void b(f fVar) {
        List list = this.f314685d;
        if (((CopyOnWriteArrayList) list).size() > 30000) {
            for (int i16 = 0; i16 < 100; i16++) {
                try {
                    ((CopyOnWriteArrayList) list).remove(0);
                } catch (Exception e16) {
                    m2.e("MicroMsg.ActiveDetector.ProcessDetector", "addProcessStatusList %s", e16.getMessage());
                }
            }
        }
        ((CopyOnWriteArrayList) list).add(fVar);
    }

    public void c(List list) {
        List list2 = this.f314687f;
        if (((CopyOnWriteArrayList) list2).size() > 30000) {
            for (int i16 = 0; i16 < list.size() + 100; i16++) {
                try {
                    ((CopyOnWriteArrayList) list2).remove(0);
                } catch (Exception e16) {
                    m2.e("MicroMsg.ActiveDetector.ProcessDetector", "addReceiveInterProcessList %s", e16.getMessage());
                }
            }
        }
        ((CopyOnWriteArrayList) list2).addAll(list);
    }

    public void d(List list) {
        List list2 = this.f314686e;
        if (((CopyOnWriteArrayList) list2).size() > 30000) {
            for (int i16 = 0; i16 < list.size() + 100; i16++) {
                try {
                    ((CopyOnWriteArrayList) list2).remove(0);
                } catch (Exception e16) {
                    m2.e("MicroMsg.ActiveDetector.ProcessDetector", "addSendInterProcessList %s", e16.getMessage());
                }
            }
        }
        ((CopyOnWriteArrayList) list2).addAll(list);
    }
}
