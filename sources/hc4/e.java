package hc4;

import com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorBaseVideoPluginLayout;
import dc4.l0;
import dc4.r;
import dc4.u;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import l65.w;
import oh5.f0;
import vh5.l;

/* loaded from: classes13.dex */
public final class e extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f260535d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f260536e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f260537f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f260538g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f260539h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f260540i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ TimelineEditorBaseVideoPluginLayout f260541m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(u uVar, int i16, long j16, long j17, boolean z16, TimelineEditorBaseVideoPluginLayout timelineEditorBaseVideoPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f260536e = uVar;
        this.f260537f = i16;
        this.f260538g = j16;
        this.f260539h = j17;
        this.f260540i = z16;
        this.f260541m = timelineEditorBaseVideoPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f260536e, this.f260537f, this.f260538g, this.f260539h, this.f260540i, this.f260541m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f260535d;
        u uVar = this.f260536e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int i17 = this.f260537f;
            long j16 = this.f260538g;
            long j17 = this.f260539h;
            this.f260535d = 1;
            uVar.getClass();
            if (kotlinx.coroutines.l.g(p1.f293216c, new r(i17, uVar, j16, j17, null), this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        w wVarZ = uVar.z();
        if (wVarZ != null) {
            l65.j jVar = (l65.j) wVarZ.f296265l.get(this.f260537f);
            long j18 = this.f260540i ? jVar.f296189d : jVar.f296190e;
            TimelineEditorBaseVideoPluginLayout timelineEditorBaseVideoPluginLayout = this.f260541m;
            l0 l0Var = (l0) timelineEditorBaseVideoPluginLayout.j(l0.class);
            if (l0Var != null) {
                l0Var.f210036m = wVarZ;
                l0Var.f210032f.n(wVarZ, false, true, j18);
            }
            dc4.p pVar = (dc4.p) timelineEditorBaseVideoPluginLayout.j(dc4.p.class);
            if (pVar != null) {
                pVar.A().b(null, j18);
            }
        }
        return f0.f319900a;
    }
}
