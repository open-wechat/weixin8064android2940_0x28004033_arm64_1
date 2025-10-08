package iz3;

import aw0.b3;
import aw0.t2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import kk3.c0;
import kotlin.jvm.internal.o;
import ph5.n0;
import wq4.lw5;
import wq4.q84;
import wq4.r50;

/* loaded from: classes4.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ byte[] f275235d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TimeLineObject f275236e;

    public b(byte[] bArr, TimeLineObject timeLineObject) {
        this.f275235d = bArr;
        this.f275236e = timeLineObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TimeLineObject timeLineObject;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.func.SnsMultiSpecVideoHelper$checkClearOldVideo$1");
        byte[] bArr = this.f275235d;
        if (bArr == null) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.func.SnsMultiSpecVideoHelper$checkClearOldVideo$1");
            return;
        }
        try {
            f from = new TimeLineObject().parseFrom(bArr);
            o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.TimeLineObject");
            timeLineObject = (TimeLineObject) from;
        } catch (Exception unused) {
            m2.e("MicroMsg.SnsMultiSpecVideoHelper", "error get snsinfo timeline!", null);
            timeLineObject = null;
        }
        if (timeLineObject == null) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.func.SnsMultiSpecVideoHelper$checkClearOldVideo$1");
            return;
        }
        r50 r50Var = timeLineObject.ContentObj;
        if (r50Var.f408747e == 15) {
            TimeLineObject timeLineObject2 = this.f275236e;
            if (timeLineObject2.ContentObj.f408747e == 15) {
                LinkedList MediaObjList = r50Var.f408750h;
                o.f(MediaObjList, "MediaObjList");
                q84 q84Var = (q84) n0.X(MediaObjList);
                LinkedList MediaObjList2 = timeLineObject2.ContentObj.f408750h;
                o.f(MediaObjList2, "MediaObjList");
                q84 q84Var2 = (q84) n0.X(MediaObjList2);
                if (q84Var == null || q84Var2 == null) {
                    SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.func.SnsMultiSpecVideoHelper$checkClearOldVideo$1");
                    return;
                }
                lw5 lw5Var = q84Var.A1;
                String str = lw5Var != null ? lw5Var.f404482d : null;
                if (str == null) {
                    str = "";
                }
                lw5 lw5Var2 = q84Var2.A1;
                String str2 = lw5Var2 != null ? lw5Var2.f404482d : null;
                String str3 = str2 != null ? str2 : "";
                m2.j("MicroMsg.SnsMultiSpecVideoHelper", "checkClearOldVideo >> dbOldMediaCtx: " + str + "  newMediaCtx: " + str3, null);
                if (!o.b(str, str3)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    m2.j("MicroMsg.SnsMultiSpecVideoHelper", "go to clear old video start mediaId: " + q84Var.f408099d, null);
                    Iterator it = b3.n(q84Var.f408099d).iterator();
                    while (it.hasNext()) {
                        t2 t2Var = (t2) it.next();
                        String str4 = t2Var.B;
                        boolean z16 = false;
                        if (str4 != null) {
                            if (str4.length() > 0) {
                                z16 = true;
                            }
                        }
                        if (z16 && o.b(t2Var.B, "xV2")) {
                            m2.j("MicroMsg.SnsMultiSpecVideoHelper", "clear old video >> " + t2Var.d(), null);
                            c0.f290904a.j(t2Var.C);
                            b3.d(t2Var.d());
                        }
                    }
                    m2.j("MicroMsg.SnsMultiSpecVideoHelper", "clear finish >> costTime: " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.func.SnsMultiSpecVideoHelper$checkClearOldVideo$1");
    }
}
