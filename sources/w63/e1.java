package w63;

import android.os.Looper;
import android.util.SparseArray;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class e1 {

    /* renamed from: a, reason: collision with root package name */
    public l f389237a = l.Stop;

    /* renamed from: b, reason: collision with root package name */
    public final SparseArray f389238b = new SparseArray();

    /* renamed from: c, reason: collision with root package name */
    public final q3 f389239c = new d1(this, Looper.getMainLooper());

    public void a(l lVar) {
        m2.j("MicroMsg.SightMediaStatusHandler", "status change to %s", lVar.toString());
        this.f389237a = lVar;
        q3 q3Var = this.f389239c;
        q3Var.sendMessage(q3Var.obtainMessage(CdnLogic.kAppTypeFestivalImage, lVar));
    }
}
