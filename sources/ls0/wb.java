package ls0;

import com.tencent.maas.model.MJTemplateBuildResult;

/* loaded from: classes6.dex */
public final class wb {

    /* renamed from: a, reason: collision with root package name */
    public boolean f300142a;

    /* renamed from: b, reason: collision with root package name */
    public MJTemplateBuildResult f300143b;

    public wb(boolean z16, MJTemplateBuildResult mJTemplateBuildResult, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 1) != 0 ? false : z16;
        mJTemplateBuildResult = (i16 & 2) != 0 ? null : mJTemplateBuildResult;
        this.f300142a = z16;
        this.f300143b = mJTemplateBuildResult;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wb)) {
            return false;
        }
        wb wbVar = (wb) obj;
        return this.f300142a == wbVar.f300142a && kotlin.jvm.internal.o.b(this.f300143b, wbVar.f300143b);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.f300142a) * 31;
        MJTemplateBuildResult mJTemplateBuildResult = this.f300143b;
        return iHashCode + (mJTemplateBuildResult == null ? 0 : mJTemplateBuildResult.hashCode());
    }

    public String toString() {
        return "TemplateBuildResultWrapper(isCompleteSuccess=" + this.f300142a + ", mjBuildResult=" + this.f300143b + ')';
    }
}
