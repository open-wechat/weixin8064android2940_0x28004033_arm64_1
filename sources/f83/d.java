package f83;

import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class d {

    /* renamed from: a */
    public final lm0.c f227335a;

    /* renamed from: b */
    public volatile boolean f227336b;

    /* renamed from: c */
    public final /* synthetic */ j f227337c;

    public d(j jVar, lm0.c textureObj) {
        o.g(textureObj, "textureObj");
        this.f227337c = jVar;
        this.f227335a = textureObj;
        this.f227336b = true;
    }

    public final void a() {
        this.f227336b = false;
        j jVar = this.f227337c;
        jVar.f227366e.add(this.f227335a);
    }
}
