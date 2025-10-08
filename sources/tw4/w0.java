package tw4;

import android.content.Context;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes7.dex */
public class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f367855d;

    public w0(Context context) {
        this.f367855d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((MMActivity) this.f367855d).showVKB();
    }
}
