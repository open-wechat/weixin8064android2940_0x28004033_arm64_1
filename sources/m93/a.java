package m93;

import c75.c;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class a implements c {

    /* renamed from: d */
    public final MultiTaskInfo f303648d;

    public a(MultiTaskInfo multiTaskInfoObj) {
        o.g(multiTaskInfoObj, "multiTaskInfoObj");
        this.f303648d = multiTaskInfoObj;
    }

    @Override // c75.c
    public long getItemId() {
        MultiTaskInfo multiTaskInfo = this.f303648d;
        return multiTaskInfo.field_id.hashCode() + Integer.hashCode(multiTaskInfo.field_type);
    }

    @Override // c75.c
    public int h() {
        return this.f303648d.field_type;
    }
}
