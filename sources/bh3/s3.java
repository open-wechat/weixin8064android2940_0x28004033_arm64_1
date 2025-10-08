package bh3;

import android.os.Bundle;
import com.tencent.mm.plugin.qqmail.ui.ReadMailUI;

/* loaded from: classes6.dex */
public class s3 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ReadMailUI f16119d;

    public s3(ReadMailUI readMailUI) {
        this.f16119d = readMailUI;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        ((rd5.t0) rd5.t0.f344539d).B(new r3(this, (Bundle) obj));
    }
}
