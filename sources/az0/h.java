package az0;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class h extends x {

    /* renamed from: f, reason: collision with root package name */
    public boolean f10401f;

    /* renamed from: g, reason: collision with root package name */
    public String f10402g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(zy0.a pcContext) {
        super(pcContext);
        kotlin.jvm.internal.o.g(pcContext, "pcContext");
        this.f10401f = true;
        this.f10402g = "";
    }

    @Override // az0.x
    public String c() {
        return "MicroMsg.LivePhotoPlayErrorViewPc";
    }

    @Override // az0.x
    public void d(bz0.a config) {
        kotlin.jvm.internal.o.g(config, "config");
        super.d(config);
        bz0.d dVar = config.f18679a;
        this.f10401f = dVar.f18690e;
        String strR = dVar.f18691f;
        if (strR.length() == 0) {
            strR = is4.a.r(b(), R.string.nyb);
            kotlin.jvm.internal.o.f(strR, "getString(...)");
        }
        this.f10402g = strR;
    }
}
