package b93;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;

/* loaded from: classes9.dex */
public final class k implements d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f13411a;

    public k(v vVar) {
        this.f13411a = vVar;
    }

    @Override // b93.d
    public void a(int i16, MultiTaskInfo multiTaskInfo) {
        String str;
        v vVar = this.f13411a;
        MultiTaskInfo multiTaskInfo2 = vVar.f13397a;
        if (multiTaskInfo2 != null && multiTaskInfo != null) {
            if ((multiTaskInfo2 != null ? multiTaskInfo2.field_id : null) != null && (str = multiTaskInfo.field_id) != null) {
                kotlin.jvm.internal.o.d(multiTaskInfo2);
                if (kotlin.jvm.internal.o.b(str, multiTaskInfo2.field_id)) {
                    vVar.Y(i16, multiTaskInfo);
                    return;
                }
                return;
            }
        }
        vVar.Y(i16, multiTaskInfo);
    }
}
