package g42;

import java.util.LinkedList;
import kotlin.jvm.internal.o;
import oe2.s4;
import wq4.q04;

/* loaded from: classes2.dex */
public final class h implements g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f236039a;

    public h(i iVar) {
        this.f236039a = iVar;
    }

    public void a(long j16, q04 q04Var, LinkedList linkedList, s4 video, b74.a aVar) {
        o.g(video, "video");
        f fVar = new f(11);
        fVar.f236018f = q04Var;
        fVar.f236022j = j16;
        fVar.f236024l = linkedList;
        fVar.f236019g = video;
        fVar.f236034v = aVar;
        this.f236039a.a(fVar);
    }

    public void b(long j16, q04 q04Var, int i16, int i17, s4 video) {
        o.g(video, "video");
        f fVar = new f(10);
        fVar.f236022j = j16;
        fVar.f236018f = q04Var;
        fVar.f236026n = i16;
        fVar.f236027o = i17;
        fVar.f236019g = video;
        this.f236039a.a(fVar);
    }

    public void c(long j16, q04 q04Var, s4 video) {
        o.g(video, "video");
        f fVar = new f(17);
        fVar.f236018f = q04Var;
        fVar.f236022j = j16;
        fVar.f236019g = video;
        this.f236039a.a(fVar);
    }
}
