package xm2;

import android.content.Context;
import com.tencent.mm.mmpostprocessing.MMPostProcessing;

/* loaded from: classes14.dex */
public final class g5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s5 f424920d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f424921e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f424922f;

    public g5(s5 s5Var, Context context, di5.l lVar) {
        this.f424920d = s5Var;
        this.f424921e = context;
        this.f424922f = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zInit = this.f424920d.f425170c.init(MMPostProcessing.INSTANCE.loadShaderDescs(this.f424921e), false);
        di5.l lVar = this.f424922f;
        if (zInit) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderThumbPlayerPostProcessor", "Init post processor. instance=" + s5.f425166h, null);
            lVar.invoke(Boolean.TRUE);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("FinderThumbPlayerPostProcessor", "Init post processor failed. instance=" + s5.f425166h, null);
        lVar.invoke(Boolean.FALSE);
    }
}
