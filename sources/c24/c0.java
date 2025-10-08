package c24;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes4.dex */
public final class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z14.f f19128d;

    public c0(z14.f fVar) {
        this.f19128d = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        StringBuilder sb6 = new StringBuilder("LogStory: deleteItem fake ");
        z14.f fVar = this.f19128d;
        sb6.append(fVar);
        m2.j("MicroMsg.SelfGalleryPresenter", sb6.toString(), null);
        v14.e0.f377849a.a(fVar.f441069e.f441075a);
        a24.a aVar = a24.a.f807a;
        aVar.a(fVar.f441069e.f441081g);
        aVar.b(fVar.f441069e.f441081g);
    }
}
