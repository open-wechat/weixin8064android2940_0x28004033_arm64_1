package dx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import wq4.r50;

/* loaded from: classes4.dex */
public abstract class f {
    public static final List a(TimeLineObject timeLineObject) {
        SnsMethodCalculate.markStartTimeMs("getMediaList", "com.tencent.mm.plugin.sns.model.withta.UtilsKt");
        o.g(timeLineObject, "<this>");
        r50 r50Var = timeLineObject.ContentObj;
        LinkedList linkedList = r50Var != null ? r50Var.f408750h : null;
        o.d(linkedList);
        SnsMethodCalculate.markEndTimeMs("getMediaList", "com.tencent.mm.plugin.sns.model.withta.UtilsKt");
        return linkedList;
    }
}
