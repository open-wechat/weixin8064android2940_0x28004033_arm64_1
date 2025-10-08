package lp3;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.e1;

/* loaded from: classes14.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f299110d;

    public j(k kVar) {
        this.f299110d = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.CheckFinderManagerSwithFun", "startShowLoading", null);
        k kVar = this.f299110d;
        Context context = kVar.f299112e;
        kVar.f299113f = e1.P(context, context.getString(R.string.f46545yv), kVar.f299112e.getString(R.string.ggd), true, true, new i(this));
    }
}
