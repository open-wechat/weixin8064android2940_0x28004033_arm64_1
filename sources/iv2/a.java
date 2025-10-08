package iv2;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f272644d;

    public a(f fVar, Context context) {
        this.f272644d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f272644d;
        co.a.makeText(context, context.getString(R.string.fm1), 0).show();
    }
}
