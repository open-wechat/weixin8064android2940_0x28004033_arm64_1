package a93;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import java.util.Comparator;

/* loaded from: classes2.dex */
public final class i implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Long.valueOf(((MultiTaskInfo) obj2).field_createTime), Long.valueOf(((MultiTaskInfo) obj).field_createTime));
    }
}
