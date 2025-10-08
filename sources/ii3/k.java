package ii3;

import com.tencent.maas.model.MJModelInfo;
import com.tencent.maas.utils.MJVideoClassifierResult;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wm4.a3;
import wq4.bm6;
import wq4.ye0;

/* loaded from: classes6.dex */
public final class k {
    public k(kotlin.jvm.internal.i iVar) {
    }

    public final bm6 a(MJVideoClassifierResult mjVideoClassifierResult, String modelKey) {
        kotlin.jvm.internal.o.g(mjVideoClassifierResult, "mjVideoClassifierResult");
        kotlin.jvm.internal.o.g(modelKey, "modelKey");
        bm6 bm6Var = new bm6();
        int[] iArr = mjVideoClassifierResult.f30011d;
        kotlin.jvm.internal.o.f(iArr, "getAudioTaskOutLabels(...)");
        bm6Var.f395738g = new LinkedList(ph5.v.e(iArr));
        float[] fArr = mjVideoClassifierResult.f30012e;
        kotlin.jvm.internal.o.f(fArr, "getAudioTaskOutScores(...)");
        bm6Var.f395739h = new LinkedList(ph5.v.d(fArr));
        float[] fArr2 = mjVideoClassifierResult.f30013f;
        kotlin.jvm.internal.o.f(fArr2, "getLastVersionOutScores(...)");
        bm6Var.f395740i = new LinkedList(ph5.v.d(fArr2));
        int[] iArr2 = mjVideoClassifierResult.f30008a;
        kotlin.jvm.internal.o.f(iArr2, "getVisionTaskOutLabels(...)");
        bm6Var.f395735d = new LinkedList(ph5.v.e(iArr2));
        float[] fArr3 = mjVideoClassifierResult.f30010c;
        kotlin.jvm.internal.o.f(fArr3, "getVisionTaskOutScores(...)");
        bm6Var.f395737f = new LinkedList(ph5.v.d(fArr3));
        int[] iArr3 = mjVideoClassifierResult.f30009b;
        kotlin.jvm.internal.o.f(iArr3, "getVisionTaskExceedsThreshold(...)");
        bm6Var.f395736e = new LinkedList(ph5.v.e(iArr3));
        float[] fArr4 = mjVideoClassifierResult.f30015h;
        kotlin.jvm.internal.o.f(fArr4, "getEmbeddingFeature(...)");
        bm6Var.f395742n = new LinkedList(ph5.v.d(fArr4));
        String strF = a3.f393682a.f(modelKey);
        if (strF == null) {
            strF = "";
        }
        bm6Var.f395743o = strF;
        k kVar = q.f270396g;
        Map map = mjVideoClassifierResult.f30014g;
        kotlin.jvm.internal.o.f(map, "getClusters(...)");
        HashMap map2 = (HashMap) map;
        ArrayList arrayList = new ArrayList(map2.size());
        for (Map.Entry entry : map2.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            int iIntValue2 = ((Number) entry.getValue()).intValue();
            ye0 ye0Var = new ye0();
            ye0Var.f415127d = iIntValue;
            ye0Var.f415128e = iIntValue2;
            arrayList.add(ye0Var);
        }
        bm6Var.f395741m = new LinkedList(arrayList);
        bm6Var.f395742n.size();
        bm6Var.f395741m.size();
        return bm6Var;
    }

    public final List b(List businessModelKeyList) {
        kotlin.jvm.internal.o.g(businessModelKeyList, "businessModelKeyList");
        ArrayList<String> arrayList = new ArrayList();
        k kVar = q.f270396g;
        arrayList.addAll(q.f270397h);
        arrayList.addAll(businessModelKeyList);
        LinkedList linkedList = new LinkedList();
        for (String str : arrayList) {
            a3 a3Var = a3.f393682a;
            String strF = a3Var.f(str);
            if (strF != null) {
                linkedList.add(new MJModelInfo(str, strF, a3Var.g(str)));
            }
            m2.j("MicroMsg.AudioMaasClassifier", "[getModelInfos] key:" + str + " path:" + strF, null);
        }
        return linkedList;
    }
}
