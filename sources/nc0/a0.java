package nc0;

import android.content.Context;
import android.os.Looper;
import com.tencent.mm.xwebutil.s0;
import com.tencent.mm.xwebutil.x0;
import java.lang.ref.WeakReference;

@cv4.b
/* loaded from: classes6.dex */
public class a0 extends bv4.w implements mc0.e {
    public void aa(Context context) {
        Looper.myQueue().addIdleHandler(new s0(new WeakReference(context)));
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        x0.c();
    }
}
