package xh3;

import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes4.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f423813d;

    /* renamed from: e */
    public final /* synthetic */ String f423814e;

    /* renamed from: f */
    public final /* synthetic */ boolean f423815f;

    /* renamed from: g */
    public final /* synthetic */ CaptureDataManager$CaptureVideoNormalModel f423816g;

    public a(int i16, String str, boolean z16, CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel) {
        this.f423813d = i16;
        this.f423814e = str;
        this.f423815f = z16;
        this.f423816g = captureDataManager$CaptureVideoNormalModel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = e.f423829a;
        Set set = (Set) e.f423830b.get(this.f423813d);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((f) it.next()).a(this.f423814e, this.f423815f, this.f423816g);
            }
        }
    }
}
