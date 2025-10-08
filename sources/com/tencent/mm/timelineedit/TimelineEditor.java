package com.tencent.mm.timelineedit;

import android.content.res.AssetManager;
import android.graphics.Rect;
import com.tencent.cso.CsoLoader;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.xeffect.effect.EffectManager;
import di5.l;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import jv4.b;
import jv4.e;
import jv4.q;
import jv4.r;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import kv4.f;
import l65.w;
import ra5.g;
import ra5.y;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u0007\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001RJ\u0011\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0082 J!\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0082 J\u0011\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0082 J\u001b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000bH\u0082 J#\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0082 J\u001b\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0006H\u0082 J\u001b\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0006H\u0082 J\u001b\u0010\u0017\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0006H\u0082 J\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0082 J#\u0010\u001b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002H\u0082 J\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0082 J\u001b\u0010\u001e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0002H\u0082 J\u0019\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0082 J!\u0010\"\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0002H\u0082 J!\u0010&\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u000fH\u0082 J\u0019\u0010'\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0082 J!\u0010(\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0002H\u0082 J!\u0010)\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u000fH\u0082 J\u0019\u0010*\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0082 J!\u0010+\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0002H\u0082 J!\u0010,\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u000fH\u0082 J\u0019\u0010-\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0082 J!\u0010.\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0002H\u0082 J!\u0010/\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u000fH\u0082 J\u0019\u00100\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0082 J!\u00101\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0002H\u0082 J!\u00102\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u000fH\u0082 J\u0019\u00103\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0082 J!\u00104\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0002H\u0082 J!\u00105\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u000fH\u0082 J!\u00108\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00106\u001a\u00020\u00022\u0006\u00107\u001a\u00020\u000bH\u0082 J!\u00109\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00106\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0002H\u0082 J\u0019\u0010:\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00106\u001a\u00020\u0002H\u0082 J;\u0010?\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u00022\u0006\u0010>\u001a\u00020\u0002H\u0082 J\u001b\u0010@\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010<\u001a\u00020\u0006H\u0082 J\u0013\u0010A\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0082 J\u0011\u0010B\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0082 J\u001b\u0010C\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0082 J\u001b\u0010D\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0006H\u0082 J\u0019\u0010F\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010E\u001a\u00020\u0002H\u0082 JS\u0010P\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010G\u001a\u00020\u00112\u0006\u0010I\u001a\u00020H2\u0006\u0010J\u001a\u00020H2\u0006\u0010K\u001a\u00020\u00022\u0006\u0010L\u001a\u00020\u00112\u0006\u0010M\u001a\u00020H2\u0006\u0010N\u001a\u00020H2\u0006\u0010O\u001a\u00020\u0002H\u0082 J\u0011\u0010Q\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0082 \u00a8\u0006S"}, d2 = {"Lcom/tencent/mm/timelineedit/TimelineEditor;", "", "", "nPtr", "Loh5/f0;", "nSetNativeLog", "", "canvasRectBytes", "validRectBytes", "editorConfig", "nCreate", "", "nSave", "replace", "nRestore", "", ConstantsKinda.INTENT_LITEAPP_PATH, "", "type", "nCreateTrack", "trackBytes", "nAddTrack", "nUpdateTrack", "nRemoveTrack", "nAddWrapDurationAudioTrack", "startMs", "endMs", "nUpdateCompositionDuration", "nGetNoTransitionComposition", "trackId", "nGetSingleFullRangeComposition", "nCreateTransitionEffectPath", "bytes", "length", "nCreateTransitionEffectBytes", "Landroid/content/res/AssetManager;", "asset", "assetPath", "nCreateTransitionEffectAsset", "nCreatePAGStickerEffectPath", "nCreatePAGStickerEffectBytes", "nCreatePAGStickerEffectAsset", "nCreateTextEffectPath", "nCreateTextEffectBytes", "nCreateTextEffectAsset", "nCreateVideoTemplateEffectPath", "nCreateVideoTemplateEffectBytes", "nCreateVideoTemplateEffectAsset", "nCreateGlobalAnimationEffectPath", "nCreateGlobalAnimationEffectBytes", "nCreateGlobalAnimationEffectAsset", "nCreateDecodeStickerEffectPath", "nCreateDecodeStickerEffectBytes", "nCreateDecodeStickerEffectAsset", "effectPtr", "bindTrack", "nAddEffectToTimeline", "nAddEffectToTimelineBindToTrack", "nRemoveEffect", "beforeTrack", "afterTrack", "transitionEffect", "durationMs", "nSetTransition", "nRemoveTransition", "nClearTransition", "nGetEffectManager", "nUpdateValidRect", "nUpdateConfig", "displayTime", "nUpdateDisplayTime", "actionA", "", "pointAX", "pointAY", "keyA", "actionB", "pointBX", "pointBY", "keyB", "nTouchMotionEvent", "nDestroy", "Companion", "timelinelib_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes13.dex */
public final class TimelineEditor {

    /* renamed from: e, reason: collision with root package name */
    public static volatile boolean f184833e;

    /* renamed from: f, reason: collision with root package name */
    public static final Companion f184834f = new Companion(null);

    /* renamed from: c, reason: collision with root package name */
    public EffectManager f184837c;

    /* renamed from: a, reason: collision with root package name */
    public long f184835a = -1;

    /* renamed from: b, reason: collision with root package name */
    public long f184836b = -1;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f184838d = new HashMap();

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\b\u0010\t\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/timelineedit/TimelineEditor$Companion;", "", "Loh5/f0;", "checkInitJNI", "", "TAG", "Ljava/lang/String;", "", "jniInit", "Z", "timelinelib_release"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        public Companion(i iVar) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void checkInitJNI() {
            if (TimelineEditor.f184833e) {
                return;
            }
            new EffectManager();
            TimelineEditor.f184833e = true;
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("WeEffect");
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/mm/timelineedit/TimelineEditor", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        a.f(obj, "com/tencent/mm/timelineedit/TimelineEditor", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("xlabeffect");
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        a.d(obj2, arrayList2.toArray(), "com/tencent/mm/timelineedit/TimelineEditor", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList2.get(0));
        a.f(obj2, "com/tencent/mm/timelineedit/TimelineEditor", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add("timeline-editor");
        Object obj3 = new Object();
        Collections.reverse(arrayList3);
        a.d(obj3, arrayList3.toArray(), "com/tencent/mm/timelineedit/TimelineEditor", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList3.get(0));
        a.f(obj3, "com/tencent/mm/timelineedit/TimelineEditor", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    private final native long nAddEffectToTimeline(long nPtr, long effectPtr, boolean bindTrack);

    private final native long nAddEffectToTimelineBindToTrack(long nPtr, long effectPtr, long trackId);

    /* JADX INFO: Access modifiers changed from: private */
    public final native byte[] nAddTrack(long nPtr, byte[] trackBytes);

    /* JADX INFO: Access modifiers changed from: private */
    public final native byte[] nAddWrapDurationAudioTrack(long nPtr, String path);

    private final native byte[] nClearTransition(long nPtr);

    private final native long nCreate(byte[] canvasRectBytes, byte[] validRectBytes, byte[] editorConfig);

    private final native long nCreateDecodeStickerEffectAsset(long nPtr, AssetManager asset, String assetPath);

    private final native long nCreateDecodeStickerEffectBytes(long nPtr, byte[] bytes, long length);

    private final native long nCreateDecodeStickerEffectPath(long nPtr, String path);

    private final native long nCreateGlobalAnimationEffectAsset(long nPtr, AssetManager asset, String assetPath);

    private final native long nCreateGlobalAnimationEffectBytes(long nPtr, byte[] bytes, long length);

    private final native long nCreateGlobalAnimationEffectPath(long nPtr, String path);

    private final native long nCreatePAGStickerEffectAsset(long nPtr, AssetManager asset, String assetPath);

    private final native long nCreatePAGStickerEffectBytes(long nPtr, byte[] bytes, long length);

    private final native long nCreatePAGStickerEffectPath(long nPtr, String path);

    private final native long nCreateTextEffectAsset(long nPtr, AssetManager asset, String assetPath);

    private final native long nCreateTextEffectBytes(long nPtr, byte[] bytes, long length);

    private final native long nCreateTextEffectPath(long nPtr, String path);

    /* JADX INFO: Access modifiers changed from: private */
    public final native byte[] nCreateTrack(long nPtr, String path, int type);

    private final native long nCreateTransitionEffectAsset(long nPtr, AssetManager asset, String assetPath);

    private final native long nCreateTransitionEffectBytes(long nPtr, byte[] bytes, long length);

    private final native long nCreateTransitionEffectPath(long nPtr, String path);

    private final native long nCreateVideoTemplateEffectAsset(long nPtr, AssetManager asset, String assetPath);

    private final native long nCreateVideoTemplateEffectBytes(long nPtr, byte[] bytes, long length);

    private final native long nCreateVideoTemplateEffectPath(long nPtr, String path);

    private final native boolean nDestroy(long nPtr);

    private final native long nGetEffectManager(long nPtr);

    /* JADX INFO: Access modifiers changed from: private */
    public final native byte[] nGetNoTransitionComposition(long nPtr);

    /* JADX INFO: Access modifiers changed from: private */
    public final native byte[] nGetSingleFullRangeComposition(long nPtr, long trackId);

    private final native boolean nRemoveEffect(long nPtr, long effectPtr);

    /* JADX INFO: Access modifiers changed from: private */
    public final native byte[] nRemoveTrack(long nPtr, byte[] trackBytes);

    private final native byte[] nRemoveTransition(long nPtr, byte[] afterTrack);

    /* JADX INFO: Access modifiers changed from: private */
    public final native byte[] nRestore(long nPtr, boolean replace);

    private final native boolean nSave(long nPtr);

    private final native void nSetNativeLog(long j16);

    private final native byte[] nSetTransition(long nPtr, String path, byte[] beforeTrack, byte[] afterTrack, long transitionEffect, long durationMs);

    private final native byte[] nTouchMotionEvent(long nPtr, int actionA, float pointAX, float pointAY, long keyA, int actionB, float pointBX, float pointBY, long keyB);

    private final native byte[] nUpdateCompositionDuration(long nPtr, long startMs, long endMs);

    /* JADX INFO: Access modifiers changed from: private */
    public final native byte[] nUpdateConfig(long nPtr, byte[] editorConfig);

    private final native void nUpdateDisplayTime(long j16, long j17);

    /* JADX INFO: Access modifiers changed from: private */
    public final native byte[] nUpdateTrack(long nPtr, byte[] trackBytes);

    private final native byte[] nUpdateValidRect(long nPtr, byte[] canvasRectBytes);

    public final void j(y effect, boolean z16) {
        o.h(effect, "effect");
        long jNAddEffectToTimeline = nAddEffectToTimeline(this.f184835a, effect.f343886c, z16);
        if (jNAddEffectToTimeline > 0) {
            synchronized (this.f184838d) {
                this.f184838d.put(Long.valueOf(jNAddEffectToTimeline), effect);
            }
        }
    }

    public final void k(y effect, long j16) {
        o.h(effect, "effect");
        long jNAddEffectToTimelineBindToTrack = nAddEffectToTimelineBindToTrack(this.f184835a, effect.f343886c, j16);
        if (jNAddEffectToTimelineBindToTrack > 0) {
            synchronized (this.f184838d) {
                this.f184838d.put(Long.valueOf(jNAddEffectToTimelineBindToTrack), effect);
            }
        }
    }

    public final w l(f track) {
        o.h(track, "track");
        return (w) s(new jv4.a(this, track), new b(this));
    }

    public final boolean m(Rect canvasRect, Rect validRect, kv4.b config) {
        o.h(canvasRect, "canvasRect");
        o.h(validRect, "validRect");
        o.h(config, "config");
        f184834f.checkInitJNI();
        byte[] byteArray = kv4.a.a(canvasRect).toByteArray();
        o.c(byteArray, "canvasRect.toProto().toByteArray()");
        byte[] byteArray2 = kv4.a.a(validRect).toByteArray();
        o.c(byteArray2, "validRect.toProto().toByteArray()");
        long jNCreate = nCreate(byteArray, byteArray2, config.b());
        this.f184835a = jNCreate;
        return jNCreate >= 0;
    }

    public final ra5.w n(String path) {
        o.h(path, "path");
        Long lValueOf = Long.valueOf(nCreateDecodeStickerEffectPath(this.f184835a, path));
        if (!(lValueOf.longValue() > 0)) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            return new ra5.w(lValueOf.longValue());
        }
        return null;
    }

    public final f o(String path, int i16) {
        o.h(path, "path");
        return (f) s(new e(this, path, i16), jv4.f.f284359d);
    }

    public final boolean p() {
        return nDestroy(this.f184835a);
    }

    public final EffectManager q() {
        if (this.f184836b == -1) {
            long jNGetEffectManager = nGetEffectManager(this.f184835a);
            this.f184836b = jNGetEffectManager;
            g gVar = EffectManager.f201426c;
            this.f184837c = new EffectManager(jNGetEffectManager, null);
        }
        return this.f184837c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final oh5.l r(android.view.MotionEvent r19) {
        /*
            Method dump skipped, instructions count: 209
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.timelineedit.TimelineEditor.r(android.view.MotionEvent):oh5.l");
    }

    public final Object s(di5.a aVar, l lVar) {
        Object objInvoke = aVar.invoke();
        if (objInvoke == null) {
            return null;
        }
        try {
            return lVar.invoke(objInvoke);
        } catch (Exception unused) {
            return null;
        }
    }

    public final boolean t() {
        return nSave(this.f184835a);
    }

    public final w u(f track) {
        o.h(track, "track");
        return (w) s(new q(this, track), new r(this));
    }
}
