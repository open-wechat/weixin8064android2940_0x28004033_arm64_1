package bh3;

import android.os.Bundle;
import com.tencent.mm.plugin.qqmail.ui.ReadMailUI;

/* loaded from: classes6.dex */
public class b4 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ReadMailUI f15951d;

    public b4(ReadMailUI readMailUI) {
        this.f15951d = readMailUI;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        if (bundle == null) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new a4(this, bundle));
    }
}
