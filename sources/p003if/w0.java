package p003if;

import android.util.Size;
import bf1.t;
import com.tencent.mm.sdk.platformtools.m2;
import m71.e;
import org.json.JSONException;
import t81.b0;

/* loaded from: classes8.dex */
public class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f269732d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f269733e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f269734f;

    public w0(f fVar, int i16, int i17) {
        this.f269734f = fVar;
        this.f269732d = i16;
        this.f269733e = i17;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        f fVar = this.f269734f;
        int i16 = this.f269732d;
        int i17 = this.f269733e;
        if (!fVar.B) {
            m2.j(fVar.B(), "onMediaPlayerVideoSizeChanged, mp released", null);
            return;
        }
        m2.j(fVar.B(), "onVideoSizeChanged, width:%d, height:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        fVar.r(false);
        e eVar = fVar.f269646h;
        int duration = eVar != null ? eVar.getDuration() : 0;
        if (fVar.f269675z && fVar.f269646h != null && (i16 != fVar.I || i17 != fVar.f269644J || duration != fVar.K)) {
            if (fVar.U()) {
                ((b0) fVar.f269647i).e(i16, i17, duration);
            }
            a aVar = fVar.f269668w1;
            if (aVar != null) {
                Size size = new Size(i16, i17);
                t tVar = (t) aVar;
                size.toString();
                tVar.f15042e = size;
                tVar.a();
            }
        }
        fVar.I = i16;
        fVar.f269644J = i17;
        fVar.K = duration;
    }
}
