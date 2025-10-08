package uz1;

import android.content.Context;
import com.tencent.mm.plugin.facedetect.model.s0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f377031d;

    public l(q qVar) {
        this.f377031d = qVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = a3.f181960a;
        q qVar = this.f377031d;
        qVar.getClass();
        qVar.E = s0.m(context, null, qVar.E);
        x3.h(new k(this));
    }
}
