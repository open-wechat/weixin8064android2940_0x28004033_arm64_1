package w04;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import di5.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.e3;
import kotlinx.coroutines.flow.h3;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f388267a = new LinkedList();

    /* renamed from: b, reason: collision with root package name */
    public final LinkedList f388268b = new LinkedList();

    /* renamed from: c, reason: collision with root package name */
    public final LinkedList f388269c = new LinkedList();

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f388270d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f388271e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f388272f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f388273g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public final x0 f388274h = y0.a(p1.f293216c.plus(r3.a(null, 1, null)));

    /* renamed from: i, reason: collision with root package name */
    public boolean f388275i;

    /* renamed from: j, reason: collision with root package name */
    public l f388276j;

    /* renamed from: k, reason: collision with root package name */
    public final i2 f388277k;

    /* renamed from: l, reason: collision with root package name */
    public final e3 f388278l;

    public e() {
        i2 i2VarA = h3.a(new oh5.l(-1, new Bundle()));
        this.f388277k = i2VarA;
        this.f388278l = kotlinx.coroutines.flow.l.b(i2VarA);
    }

    public final void a(oh5.l lVar) {
        SnsMethodCalculate.markStartTimeMs("emitEvent", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
        kotlinx.coroutines.l.d(this.f388274h, null, null, new b(this, lVar, null), 3, null);
        SnsMethodCalculate.markEndTimeMs("emitEvent", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
    }

    public final ArrayList b() {
        SnsMethodCalculate.markStartTimeMs("getErrorMediaIds", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f388272f.iterator();
        while (it.hasNext()) {
            String strG = ((a) it.next()).b().g();
            o.d(strG);
            arrayList.add(strG);
        }
        Iterator it5 = this.f388271e.iterator();
        while (it5.hasNext()) {
            String strG2 = ((a) it5.next()).b().g();
            o.d(strG2);
            arrayList.add(strG2);
        }
        SnsMethodCalculate.markEndTimeMs("getErrorMediaIds", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
        return arrayList;
    }
}
