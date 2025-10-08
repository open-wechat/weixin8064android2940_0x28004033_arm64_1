package da1;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.Executor;

/* loaded from: classes8.dex */
public final class d0 {

    /* renamed from: a */
    public boolean f209371a = false;

    /* renamed from: b */
    public boolean f209372b = true;

    /* renamed from: c */
    public Executor f209373c = n.f209400c;

    public d0(u uVar) {
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("LoadModuleOptions{showPrompt=");
        sb6.append(this.f209371a);
        sb6.append(", injectModuleJS=");
        sb6.append(this.f209372b);
        sb6.append(", executor=");
        sb6.append(this.f209373c);
        sb6.append(", transactionKey=");
        boolean z16 = x8.f182599a;
        sb6.append("");
        sb6.append('}');
        return sb6.toString();
    }
}
