package ci3;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes3.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f23906d;

    public e(f fVar) {
        this.f23906d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        co.a.makeText(a3.f181960a, this.f23906d.f23907d.getResources().getString(R.string.i87), 1).show();
    }
}
