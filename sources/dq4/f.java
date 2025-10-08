package dq4;

import android.content.Context;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes7.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g f215576d;

    public f(g gVar) {
        this.f215576d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f215576d.f215578d.f215563d;
        if (context instanceof MMActivity) {
            ((MMActivity) context).showVKB();
        }
    }
}
