package hc4;

import android.graphics.Rect;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorPlatformVideoPluginLayout;
import di5.p;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes13.dex */
public final class i extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f260545d;

    /* renamed from: e, reason: collision with root package name */
    public int f260546e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AudioCacheInfo f260547f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h0 f260548g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TimelineEditorPlatformVideoPluginLayout f260549h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f260550i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Rect f260551m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Rect f260552n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Rect f260553o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f260554p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(AudioCacheInfo audioCacheInfo, h0 h0Var, TimelineEditorPlatformVideoPluginLayout timelineEditorPlatformVideoPluginLayout, String str, Rect rect, Rect rect2, Rect rect3, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f260547f = audioCacheInfo;
        this.f260548g = h0Var;
        this.f260549h = timelineEditorPlatformVideoPluginLayout;
        this.f260550i = str;
        this.f260551m = rect;
        this.f260552n = rect2;
        this.f260553o = rect3;
        this.f260554p = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f260547f, this.f260548g, this.f260549h, this.f260550i, this.f260551m, this.f260552n, this.f260553o, this.f260554p, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0088  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hc4.i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
