package g94;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.e1;

/* loaded from: classes9.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f236868d;

    public c(e eVar) {
        this.f236868d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.CheckFinderManagerSwithFun", "startShowLoading", null);
        e eVar = this.f236868d;
        Context context = eVar.f236870e;
        eVar.f236871f = e1.P(context, context.getString(R.string.f46545yv), eVar.f236870e.getString(R.string.ggd), true, true, new b(this));
    }
}
