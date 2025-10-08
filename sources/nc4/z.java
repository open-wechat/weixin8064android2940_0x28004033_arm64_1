package nc4;

import android.content.Context;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.vlog.model.f0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;

/* loaded from: classes13.dex */
public final class z extends qr4.b {

    /* renamed from: b, reason: collision with root package name */
    public final ei3.r f309998b;

    /* renamed from: c, reason: collision with root package name */
    public final fn0.b f309999c;

    /* renamed from: d, reason: collision with root package name */
    public final RecordConfigProvider f310000d;

    /* renamed from: e, reason: collision with root package name */
    public jc4.a f310001e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f310002f;

    /* renamed from: g, reason: collision with root package name */
    public final cj3.f f310003g;

    /* renamed from: h, reason: collision with root package name */
    public final jc4.x f310004h;

    /* renamed from: i, reason: collision with root package name */
    public final ei3.s f310005i;

    /* renamed from: j, reason: collision with root package name */
    public final di5.p f310006j;

    /* renamed from: k, reason: collision with root package name */
    public final String f310007k;

    /* renamed from: l, reason: collision with root package name */
    public com.tencent.mm.plugin.vlog.model.n f310008l;

    public z(ei3.r encode, fn0.b bVar, RecordConfigProvider recordConfigProvider, jc4.a aVar, Context context, cj3.f fVar, jc4.x xVar, ei3.s editConfig, di5.p pVar, String taskId) {
        kotlin.jvm.internal.o.g(encode, "encode");
        kotlin.jvm.internal.o.g(editConfig, "editConfig");
        kotlin.jvm.internal.o.g(taskId, "taskId");
        this.f309998b = encode;
        this.f309999c = bVar;
        this.f310000d = recordConfigProvider;
        this.f310001e = aVar;
        this.f310002f = context;
        this.f310003g = fVar;
        this.f310004h = xVar;
        this.f310005i = editConfig;
        this.f310006j = pVar;
        this.f310007k = taskId;
    }

    @Override // qr4.b
    public boolean b() {
        StringBuilder sb6 = new StringBuilder("cancel ");
        com.tencent.mm.plugin.vlog.model.n nVar = this.f310008l;
        sb6.append(nVar != null ? nVar.hashCode() : 0);
        m2.j("MicroMsg.VideoForegroundRemuxChain", sb6.toString(), null);
        com.tencent.mm.plugin.vlog.model.n nVar2 = this.f310008l;
        if (nVar2 != null) {
            f0.b(nVar2, null, 1, null);
        }
        return true;
    }

    @Override // qr4.b
    public Object d(l53.d dVar, l53.e eVar, Continuation continuation) {
        return kotlinx.coroutines.l.g(p1.f293216c, new y(this, dVar, null), continuation);
    }
}
