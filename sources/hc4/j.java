package hc4;

import android.graphics.Rect;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorPlatformVideoPluginLayout;
import di5.p;
import kotlin.jvm.internal.q;

/* loaded from: classes13.dex */
public final class j extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimelineEditorPlatformVideoPluginLayout f260555d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AudioCacheInfo f260556e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Rect f260557f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Rect f260558g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Rect f260559h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f260560i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(TimelineEditorPlatformVideoPluginLayout timelineEditorPlatformVideoPluginLayout, AudioCacheInfo audioCacheInfo, Rect rect, Rect rect2, Rect rect3, boolean z16) {
        super(2);
        this.f260555d = timelineEditorPlatformVideoPluginLayout;
        this.f260556e = audioCacheInfo;
        this.f260557f = rect;
        this.f260558g = rect2;
        this.f260559h = rect3;
        this.f260560i = z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005e  */
    @Override // di5.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r13, java.lang.Object r14) {
        /*
            r12 = this;
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            r4 = r14
            java.lang.String r4 = (java.lang.String) r4
            r14 = 0
            com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorPlatformVideoPluginLayout r0 = r12.f260555d
            if (r13 == 0) goto L5e
            if (r4 == 0) goto L19
            int r13 = r4.length()
            if (r13 != 0) goto L17
            goto L19
        L17:
            r13 = 0
            goto L1a
        L19:
            r13 = 1
        L1a:
            if (r13 == 0) goto L1d
            goto L5e
        L1d:
            java.lang.String r13 = r0.C()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "download music success, "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r13, r0, r14)
            kotlin.jvm.internal.h0 r2 = new kotlin.jvm.internal.h0
            r2.<init>()
            r2.f292782d = r4
            kotlinx.coroutines.h2 r13 = kotlinx.coroutines.h2.f293122d
            kotlinx.coroutines.o0 r14 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r14 = kotlinx.coroutines.internal.b0.f293133a
            r10 = 0
            hc4.i r11 = new hc4.i
            com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo r1 = r12.f260556e
            com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorPlatformVideoPluginLayout r3 = r12.f260555d
            android.graphics.Rect r5 = r12.f260557f
            android.graphics.Rect r6 = r12.f260558g
            android.graphics.Rect r7 = r12.f260559h
            boolean r8 = r12.f260560i
            r9 = 0
            r0 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r9 = 2
            r0 = 0
            r5 = r13
            r6 = r14
            r7 = r10
            r8 = r11
            r10 = r0
            kotlinx.coroutines.l.d(r5, r6, r7, r8, r9, r10)
            goto L74
        L5e:
            java.lang.String r13 = r0.C()
            java.lang.String r1 = "download music failed"
            com.tencent.mm.sdk.platformtools.m2.e(r13, r1, r14)
            java.lang.Class<dc4.d1> r13 = dc4.d1.class
            ki3.r2 r13 = r0.j(r13)
            dc4.d1 r13 = (dc4.d1) r13
            if (r13 == 0) goto L74
            r13.z()
        L74:
            oh5.f0 r13 = oh5.f0.f319900a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: hc4.j.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
