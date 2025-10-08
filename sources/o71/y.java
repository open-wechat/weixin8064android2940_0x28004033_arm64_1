package o71;

import java.io.IOException;

/* loaded from: classes8.dex */
public class y implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0.a f317058d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f317059e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f317060f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f317061g;

    public y(o0.a aVar, int i16, String str, int i17) {
        this.f317058d = aVar;
        this.f317059e = i16;
        this.f317060f = str;
        this.f317061g = i17;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "MicroMsg.SameLayer.ExoMediaPlayerUtils";
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        this.f317058d.apply(z.b(this.f317059e, this.f317060f, this.f317061g));
    }
}
