package iv2;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f272647d;

    public b(f fVar, Context context) {
        this.f272647d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f272647d;
        co.a.makeText(context, context.getString(R.string.fm3), 0).show();
    }
}
