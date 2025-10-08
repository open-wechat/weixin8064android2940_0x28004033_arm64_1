package xs0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class q1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.recordvideo.ui.editor.music.component.c f427440d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f427441e;

    public q1(com.tencent.mm.plugin.recordvideo.ui.editor.music.component.c cVar, String str) {
        this.f427440d = cVar;
        this.f427441e = str;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        float fFloatValue = ((Number) obj).floatValue();
        com.tencent.mm.plugin.recordvideo.ui.editor.music.component.c cVar = this.f427440d;
        if (cVar != null) {
            ((com.tencent.mm.plugin.recordvideo.ui.editor.music.component.e1) cVar).a(new jk3.g(fFloatValue), this.f427441e);
        }
        return oh5.f0.f319900a;
    }
}
