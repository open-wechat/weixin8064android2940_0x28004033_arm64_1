package cb5;

/* loaded from: classes14.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f21929d;

    public i(j jVar) {
        this.f21929d = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float interpolation;
        j jVar = this.f21929d;
        if (jVar.f21943j) {
            int i16 = jVar.f21937d;
            if (i16 <= 0) {
                interpolation = 1.0f;
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis() - jVar.f21942i;
                if (jCurrentTimeMillis < 0) {
                    jCurrentTimeMillis = 0;
                }
                interpolation = jVar.f21938e.getInterpolation(ji5.p.e(jCurrentTimeMillis / i16, 0.0f, 1.0f));
            }
            float f16 = jVar.f21936c;
            float f17 = jVar.f21935b;
            jVar.f21939f.invoke(Float.valueOf(f17 + ((f16 - f17) * interpolation)));
            if (interpolation < 1.0f) {
                jVar.f21934a.postOnAnimation(jVar.f21941h);
            } else {
                jVar.f21943j = false;
                jVar.f21940g.invoke();
            }
        }
    }
}
