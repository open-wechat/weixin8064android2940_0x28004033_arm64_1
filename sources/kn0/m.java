package kn0;

import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes13.dex */
public class m implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f291644d;

    public m(s sVar) {
        this.f291644d = sVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.a aVar = this.f291644d.X;
        if (aVar != null) {
            aVar.invoke();
        }
        jm0.b bVar = this.f291644d.f291698i;
        if (bVar != null) {
            bVar.a(0L);
        }
        s sVar = this.f291644d;
        if (sVar.f291698i != null && sVar.f291704o.f389237a == w63.l.WaitStop) {
            m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] final frame draw", null);
            ((t0) t0.f344539d).A("record_stop_timeout");
            this.f291644d.f291698i.b();
            a aVar2 = this.f291644d.f291697h;
            if (aVar2 != null) {
                aVar2.f(new l(this));
            }
            this.f291644d.I.e();
        }
        return null;
    }
}
