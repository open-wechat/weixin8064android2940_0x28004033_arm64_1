package u04;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishBaseMultiPicItem;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;

/* loaded from: classes4.dex */
public final class r0 extends t {

    /* renamed from: n */
    public w04.e f368853n;

    /* renamed from: o */
    public q2 f368854o;

    /* renamed from: p */
    public Continuation f368855p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(s04.b pcContext) {
        super(pcContext);
        kotlin.jvm.internal.o.g(pcContext, "pcContext");
    }

    public static final void p(r0 r0Var, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("access$resumeWaitWorkFinishContinuation", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
        r0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("resumeWaitWorkFinishContinuation", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
        kotlinx.coroutines.l.d(r0Var.o().q(), null, null, new q0(r0Var, z16, null), 3, null);
        SnsMethodCalculate.markEndTimeMs("resumeWaitWorkFinishContinuation", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
        SnsMethodCalculate.markEndTimeMs("access$resumeWaitWorkFinishContinuation", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
    }

    @Override // s04.a
    public String d() {
        SnsMethodCalculate.markStartTimeMs("getTag", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
        SnsMethodCalculate.markEndTimeMs("getTag", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
        return "SnsPublish.MultiPicLivePhotoWorkPc";
    }

    @Override // s04.a
    public boolean h(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
        if (!super.h(bundle)) {
            SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
            return false;
        }
        w04.e eVar = new w04.e();
        this.f368853n = eVar;
        p0 p0Var = new p0(this);
        SnsMethodCalculate.markStartTimeMs("setDeleteItemFileFun", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
        eVar.f388276j = p0Var;
        SnsMethodCalculate.markEndTimeMs("setDeleteItemFileFun", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
        SnsMethodCalculate.markStartTimeMs("initCollectEventJob", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
        this.f368854o = kotlinx.coroutines.l.d(o().p(), null, null, new o0(this, null), 3, null);
        SnsMethodCalculate.markEndTimeMs("initCollectEventJob", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
        return true;
    }

    @Override // s04.a
    public void i() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
        super.i();
        w04.e eVar = this.f368853n;
        if (eVar != null) {
            SnsMethodCalculate.markStartTimeMs("release", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
            LinkedList<w04.a> linkedList = eVar.f388268b;
            int size = linkedList.size();
            LinkedList linkedList2 = eVar.f388267a;
            m2.j("SnsPublish.SnsPublishLivePhotoWorkMgr", eVar.hashCode() + " release >> runningSize: " + size + " waitSize: " + linkedList2.size(), null);
            eVar.f388275i = true;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(eVar.hashCode());
            sb6.append(" release ");
            sb6.append(eVar.f388275i);
            m2.j("SnsPublish.SnsPublishLivePhotoWorkMgr", sb6.toString(), null);
            linkedList2.clear();
            for (w04.a aVar : linkedList) {
                m2.j("SnsPublish.SnsPublishLivePhotoWorkMgr", "cancel job mediaId: " + aVar.b().f(), null);
                aVar.a();
            }
            SnsMethodCalculate.markEndTimeMs("release", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
        }
        this.f368853n = null;
        q2 q2Var = this.f368854o;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f368854o = null;
        this.f368855p = null;
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
    }

    public final void q(SnsPublishBaseMultiPicItem item) {
        SnsMethodCalculate.markStartTimeMs("addPublishItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
        kotlin.jvm.internal.o.g(item, "item");
        if (item.d() == 6) {
            StringBuilder sb6 = new StringBuilder("addPublishItem is LivePhoto to add Job >> ");
            SnsPublishLivePhotoItem snsPublishLivePhotoItem = (SnsPublishLivePhotoItem) item;
            sb6.append(snsPublishLivePhotoItem.f());
            f(sb6.toString());
            w04.e eVar = this.f368853n;
            if (eVar != null) {
                SnsMethodCalculate.markStartTimeMs("addJob", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
                String strG = snsPublishLivePhotoItem.g();
                HashMap map = eVar.f388273g;
                if (map.containsKey(strG)) {
                    m2.e("SnsPublish.SnsPublishLivePhotoWorkMgr", "addJob >> is in map return", null);
                    SnsMethodCalculate.markEndTimeMs("addJob", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
                } else {
                    LinkedList linkedList = eVar.f388268b;
                    int size = linkedList.size();
                    m2.j("SnsPublish.SnsPublishLivePhotoWorkMgr", "addJob >> mediaId: " + snsPublishLivePhotoItem.f() + " runningJobSize: " + size + ' ', null);
                    x04.e eVar2 = new x04.e();
                    eVar2.f(new x04.f());
                    eVar2.f(new x04.h());
                    w04.a aVar = new w04.a(eVar2, snsPublishLivePhotoItem);
                    String strG2 = snsPublishLivePhotoItem.g();
                    kotlin.jvm.internal.o.d(strG2);
                    map.put(strG2, aVar);
                    if (size >= 1) {
                        m2.s("SnsPublish.SnsPublishLivePhotoWorkMgr", "the running job size is matching max", null);
                        eVar.f388267a.addLast(aVar);
                    } else {
                        linkedList.addLast(aVar);
                        SnsMethodCalculate.markStartTimeMs("launchJob", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
                        kotlinx.coroutines.l.d(eVar.f388274h, null, null, new w04.d(aVar, eVar, null), 3, null);
                        SnsMethodCalculate.markEndTimeMs("launchJob", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
                    }
                    SnsMethodCalculate.markEndTimeMs("addJob", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("addPublishItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
    }

    public final void r(SnsPublishBaseMultiPicItem item) {
        SnsMethodCalculate.markStartTimeMs("removePublishItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
        kotlin.jvm.internal.o.g(item, "item");
        if (item.d() == 6) {
            StringBuilder sb6 = new StringBuilder("addPublishItem is LivePhoto to add Job >> ");
            SnsPublishLivePhotoItem snsPublishLivePhotoItem = (SnsPublishLivePhotoItem) item;
            sb6.append(snsPublishLivePhotoItem.f());
            f(sb6.toString());
            w04.e eVar = this.f368853n;
            if (eVar != null) {
                SnsMethodCalculate.markStartTimeMs("removeJob", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
                m2.j("SnsPublish.SnsPublishLivePhotoWorkMgr", "removeJob >> " + snsPublishLivePhotoItem.f() + " mediaKey: " + snsPublishLivePhotoItem.g(), null);
                HashMap map = eVar.f388273g;
                String strG = snsPublishLivePhotoItem.g();
                kotlin.jvm.internal.o.d(strG);
                w04.a aVar = (w04.a) map.get(strG);
                if (aVar == null) {
                    m2.e("SnsPublish.SnsPublishLivePhotoWorkMgr", "job no find in map", null);
                    SnsMethodCalculate.markEndTimeMs("removeJob", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
                } else {
                    m2.j("SnsPublish.SnsPublishLivePhotoWorkMgr", "removeJob >> job " + aVar.b().g() + " go to cancel", null);
                    LinkedList linkedList = eVar.f388267a;
                    boolean zContains = linkedList.contains(aVar);
                    LinkedList linkedList2 = eVar.f388270d;
                    if (zContains) {
                        m2.j("SnsPublish.SnsPublishLivePhotoWorkMgr", "job is in wait go to remove", null);
                        linkedList.remove(aVar);
                        linkedList2.addLast(aVar);
                    } else if (eVar.f388268b.contains(aVar)) {
                        m2.j("SnsPublish.SnsPublishLivePhotoWorkMgr", "job is in running go to remove", null);
                        aVar.a();
                    } else {
                        LinkedList linkedList3 = eVar.f388271e;
                        if (linkedList3.contains(aVar)) {
                            m2.j("SnsPublish.SnsPublishLivePhotoWorkMgr", "error queue is contain job: " + aVar.b().g(), null);
                            linkedList3.remove(aVar);
                            linkedList2.addLast(aVar);
                            di5.l lVar = eVar.f388276j;
                            if (lVar != null) {
                                lVar.invoke(snsPublishLivePhotoItem);
                            }
                        } else {
                            LinkedList linkedList4 = eVar.f388272f;
                            if (linkedList4.contains(aVar)) {
                                m2.j("SnsPublish.SnsPublishLivePhotoWorkMgr", "originErr queue is contain job: " + aVar.b().g(), null);
                                linkedList4.remove(aVar);
                                linkedList2.addLast(aVar);
                                di5.l lVar2 = eVar.f388276j;
                                if (lVar2 != null) {
                                    lVar2.invoke(snsPublishLivePhotoItem);
                                }
                            } else if (eVar.f388269c.contains(aVar)) {
                                m2.j("SnsPublish.SnsPublishLivePhotoWorkMgr", "finish queue is contain job: " + aVar.b().g(), null);
                                linkedList2.addLast(aVar);
                                di5.l lVar3 = eVar.f388276j;
                                if (lVar3 != null) {
                                    lVar3.invoke(snsPublishLivePhotoItem);
                                }
                            }
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("removeJob", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("removePublishItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
    }
}
