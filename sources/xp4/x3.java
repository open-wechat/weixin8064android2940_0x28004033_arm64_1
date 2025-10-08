package xp4;

import android.content.Context;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes13.dex */
public class x3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d4 f426173d;

    public x3(d4 d4Var) {
        this.f426173d = d4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f426173d.f425925g;
        if (context instanceof MMActivity) {
            ((MMActivity) context).showVKB();
        }
    }
}
