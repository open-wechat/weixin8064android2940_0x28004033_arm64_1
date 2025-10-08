package b45;

import android.content.Intent;
import com.tencent.mm.ui.rc;
import java.util.Objects;

/* loaded from: classes.dex */
public final class f0 implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rc f12071a;

    public f0(rc rcVar) {
        this.f12071a = rcVar;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        Objects.toString(intent);
        rc rcVar = this.f12071a;
        if (rcVar != null) {
            rcVar.a(i16, intent);
        }
    }
}
