package kn0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class d implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f291626d;

    public d(f fVar) {
        this.f291626d = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        f fVar = this.f291626d;
        if (fVar.f291629d.f291698i != null) {
            m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] final frame draw", null);
            s sVar = fVar.f291629d;
            sVar.f291698i.b();
            a aVar = sVar.f291697h;
            if (aVar != null) {
                aVar.f(new c(this));
            }
            sVar.I.e();
        }
        return null;
    }
}
