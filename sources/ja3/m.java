package ja3;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes9.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f278955d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f278956e;

    public m(o oVar, int i16) {
        this.f278956e = oVar;
        this.f278955d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = a3.f181960a;
        co.a.makeText(context, context.getString(R.string.f48423h53), 0).show();
        p pVar = this.f278956e.f278957a;
        p.w(pVar, pVar.f278958k, this.f278955d);
    }
}
