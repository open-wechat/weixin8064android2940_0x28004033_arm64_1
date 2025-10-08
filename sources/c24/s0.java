package c24;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes4.dex */
public final class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f19234d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z14.f f19235e;

    public s0(j1 j1Var, z14.f fVar) {
        this.f19234d = j1Var;
        this.f19235e = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String str = this.f19234d.f19174h;
        StringBuilder sb6 = new StringBuilder("LogStory: deleteItem fake ");
        z14.f fVar = this.f19235e;
        sb6.append(fVar);
        m2.j(str, sb6.toString(), null);
        v14.e0.f377849a.a(fVar.f441069e.f441075a);
        a24.a aVar = a24.a.f807a;
        aVar.a(fVar.f441069e.f441081g);
        aVar.b(fVar.f441069e.f441081g);
    }
}
