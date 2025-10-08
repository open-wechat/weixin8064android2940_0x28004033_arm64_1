package vt1;

import com.tencent.mm.plugin.emoji.editor.widgets.CircularProgressBar;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes3.dex */
public final class f implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CircularProgressBar f386028d;

    public f(CircularProgressBar circularProgressBar) {
        this.f386028d = circularProgressBar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        float fFloatValue = ((Number) obj).floatValue();
        m2.j("MicroMsg.VideoRenderViewController", "progress: " + fFloatValue, null);
        this.f386028d.setProgress(fFloatValue);
        return f0.f319900a;
    }
}
