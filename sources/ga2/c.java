package ga2;

import com.tencent.tinker.loader.shareutil.ShareConstants;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class c implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final qa2.k f236962d;

    public c(qa2.k teamType) {
        o.g(teamType, "teamType");
        this.f236962d = teamType;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return ShareConstants.ERROR_LOAD_GET_INTENT_FAIL;
    }
}
