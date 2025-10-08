package lm2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import nt0.kc;
import pm2.u;

/* loaded from: classes2.dex */
public abstract class h implements j {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f298762a = new HashMap();

    @Override // lm2.j
    public void a(String taskId, g from, g to5) {
        FinderFeedReportObject finderFeedReportObject;
        o.g(taskId, "taskId");
        o.g(from, "from");
        o.g(to5, "to");
        long jC = kc.c();
        HashMap map = this.f298762a;
        Object map2 = map.get(taskId);
        if (map2 == null) {
            map2 = new HashMap();
            map.put(taskId, map2);
        }
        Map map3 = (Map) map2;
        Object kVar = map3.get(from);
        if (kVar == null) {
            kVar = new k();
            map3.put(from, kVar);
        }
        k kVar2 = (k) kVar;
        kVar2.f298764b = jC;
        if (!(to5 instanceof m)) {
            boolean z16 = to5 instanceof l;
        }
        long j16 = jC - kVar2.f298763a;
        FinderItem finderItem = null;
        m2.j(((rm2.a) this).f347113b, "stageFinish, stage:" + i.a(from) + ", enterTime:" + kVar2.f298763a + ", exitTime:" + kVar2.f298764b, null);
        if (from instanceof pm2.n) {
            finderItem = ((pm2.n) from).f328859h;
        } else if (from instanceof pm2.f) {
            finderItem = ((pm2.f) from).f328838h;
        } else if (from instanceof u) {
            finderItem = ((u) from).f328866h;
        }
        if (finderItem != null && (finderFeedReportObject = finderItem.field_reportObject) != null) {
            int i16 = (int) j16;
            finderFeedReportObject.setPostTaskCost(finderFeedReportObject.getPostTaskCost() + i16);
            if (from instanceof pm2.f) {
                finderFeedReportObject.setMediaProcessCost(finderFeedReportObject.getMediaProcessCost() + i16);
            }
            if (from instanceof u) {
                finderFeedReportObject.setUploadCost(finderFeedReportObject.getUploadCost() + i16);
            }
        }
        Object map4 = map.get(taskId);
        if (map4 == null) {
            map4 = new HashMap();
            map.put(taskId, map4);
        }
        Map map5 = (Map) map4;
        Object kVar3 = map5.get(to5);
        if (kVar3 == null) {
            kVar3 = new k();
            map5.put(to5, kVar3);
        }
        ((k) kVar3).f298763a = jC;
    }

    @Override // lm2.j
    public void b(String taskId, g beginStage) {
        o.g(taskId, "taskId");
        o.g(beginStage, "beginStage");
        HashMap map = this.f298762a;
        map.remove(taskId);
        Object map2 = map.get(taskId);
        if (map2 == null) {
            map2 = new HashMap();
            map.put(taskId, map2);
        }
        Map map3 = (Map) map2;
        Object kVar = map3.get(beginStage);
        if (kVar == null) {
            kVar = new k();
            map3.put(beginStage, kVar);
        }
        ((k) kVar).f298763a = kc.c();
    }

    @Override // lm2.j
    public void c(String taskId, g endStage) {
        o.g(taskId, "taskId");
        o.g(endStage, "endStage");
        HashMap map = this.f298762a;
        Object map2 = map.get(taskId);
        if (map2 == null) {
            map2 = new HashMap();
            map.put(taskId, map2);
        }
        Map map3 = (Map) map2;
        Object kVar = map3.get(endStage);
        if (kVar == null) {
            kVar = new k();
            map3.put(endStage, kVar);
        }
        ((k) kVar).f298764b = kc.c();
    }
}
