package hc4;

import com.tencent.mm.plugin.vlog.model.h1;
import com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorBaseVideoPluginLayout;
import com.tencent.mm.plugin.vlog.ui.widget.VLogThumbView;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import tb4.b0;
import tb4.f4;
import vh5.l;

/* loaded from: classes13.dex */
public final class c extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimelineEditorBaseVideoPluginLayout f260525d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f260526e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f260527f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(TimelineEditorBaseVideoPluginLayout timelineEditorBaseVideoPluginLayout, h1 h1Var, long j16, Continuation continuation) {
        super(2, continuation);
        this.f260525d = timelineEditorBaseVideoPluginLayout;
        this.f260526e = h1Var;
        this.f260527f = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f260525d, this.f260526e, this.f260527f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c cVar = (c) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        cVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        VLogThumbView vLogThumbView;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        TimelineEditorBaseVideoPluginLayout timelineEditorBaseVideoPluginLayout = this.f260525d;
        f4 f4Var = (f4) timelineEditorBaseVideoPluginLayout.j(f4.class);
        if (f4Var != null) {
            b0.v(f4Var, this.f260526e, 0L, false, 6, null);
        }
        m2.j("MicroMsg.TimelineProfile", "VLogThumbViewPlugin:" + (System.currentTimeMillis() - this.f260527f), null);
        timelineEditorBaseVideoPluginLayout.setSingleTrackPlayRange(true);
        f4 f4Var2 = (f4) timelineEditorBaseVideoPluginLayout.j(f4.class);
        if (f4Var2 != null && (vLogThumbView = f4Var2.f363105h) != null) {
            vLogThumbView.f166082n = true;
        }
        return f0.f319900a;
    }
}
