package ww0;

import android.os.Process;
import com.tencent.mm.msgsubscription.util.CompatProcessTask;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class h extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ CompatProcessTask f417749d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(CompatProcessTask compatProcessTask) {
        super(0);
        this.f417749d = compatProcessTask;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(Process.myPid());
        sb6.append('_');
        sb6.append(this.f417749d.hashCode());
        return sb6.toString();
    }
}
