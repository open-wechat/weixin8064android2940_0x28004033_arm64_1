package iv2;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f272649d;

    public c(f fVar, Context context) {
        this.f272649d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f272649d;
        co.a.makeText(context, context.getString(R.string.fm2), 0).show();
    }
}
