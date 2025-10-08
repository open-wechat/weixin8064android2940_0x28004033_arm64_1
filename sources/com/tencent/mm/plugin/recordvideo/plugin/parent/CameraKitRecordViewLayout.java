package com.tencent.mm.plugin.recordvideo.plugin.parent;

import am0.b;
import am0.h;
import android.content.Context;
import android.opengl.GLES20;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.b0;
import androidx.lifecycle.m;
import androidx.lifecycle.y;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.tencent.mm.R;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import em0.j;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;
import ql0.c;
import uh5.a;
import ui3.r;
import ui3.t;
import ui3.u;
import um0.g;
import um0.i;
import wi3.l;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001b\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bB#\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\n\u0010\u000eJ\b\u0010\u0005\u001a\u00020\u0004H\u0016\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/plugin/parent/CameraKitRecordViewLayout;", "Landroid/widget/FrameLayout;", "Lql0/c;", "Landroidx/lifecycle/y;", "Landroidx/lifecycle/o;", "getLifecycle", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class CameraKitRecordViewLayout extends FrameLayout implements c, y {

    /* renamed from: d */
    public final b0 f146586d;

    /* renamed from: e */
    public final l f146587e;

    /* renamed from: f */
    public final j f146588f;

    /* renamed from: g */
    public final x0 f146589g;

    /* renamed from: h */
    public u f146590h;

    /* renamed from: i */
    public t f146591i;

    /* renamed from: m */
    public int f146592m;

    /* renamed from: n */
    public int f146593n;

    /* renamed from: o */
    public boolean f146594o;

    /* renamed from: p */
    public boolean f146595p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraKitRecordViewLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f146586d = new b0(this);
        l lVar = new l(false, 1, null);
        this.f146587e = lVar;
        x0 x0VarA = y0.a(((b3) r3.a(null, 1, null)).plus(p1.f293216c));
        this.f146589g = x0VarA;
        LayoutInflater.from(getContext()).inflate(R.layout.dma, (ViewGroup) this, true);
        KeyEvent.Callback callbackFindViewById = findViewById(R.id.b5a);
        o.f(callbackFindViewById, "findViewById(...)");
        j jVar = (j) callbackFindViewById;
        this.f146588f = jVar;
        jVar.m0(this);
        jVar.setCustomRender(this);
        kotlinx.coroutines.l.d(x0VarA, null, null, new r(this, null), 3, null);
        lVar.i(true);
    }

    @Override // ql0.c
    public Object a(Continuation continuation) {
        Object objA = this.f146587e.a(continuation);
        return objA == a.f373049d ? objA : f0.f319900a;
    }

    public final void b(t openCallback, u previewCallback, String recordResultPath, int i16, int i17, int i18, int i19, int i26) {
        o.g(openCallback, "openCallback");
        o.g(previewCallback, "previewCallback");
        o.g(recordResultPath, "recordResultPath");
        m2.j("MicroMsg.CameraKitRecordViewLayout", hashCode() + " initCamera " + recordResultPath, null);
        this.f146591i = openCallback;
        this.f146590h = previewCallback;
        this.f146592m = i18;
        this.f146593n = 0;
        this.f146595p = false;
        RecordConfigProvider recordConfigProvider = new RecordConfigProvider();
        recordConfigProvider.A = w6.i(recordResultPath, true);
        VideoTransPara videoTransPara = new SightParams(1, 1).f140016f;
        recordConfigProvider.f146462n = videoTransPara;
        videoTransPara.f66753d = i16;
        videoTransPara.f66754e = i17;
        videoTransPara.f66756g = i19;
        recordConfigProvider.M.putInt("key_record_bitrate_ratio", i26);
        ei3.t tVar = ei3.t.f221688a;
        VideoTransPara videoParam = recordConfigProvider.f146462n;
        o.f(videoParam, "videoParam");
        tVar.c(videoParam, 1, true);
        this.f146587e.e(recordConfigProvider, false);
        m2.j("MicroMsg.CameraKitRecordViewLayout", "initCamera " + recordConfigProvider, null);
    }

    public final void c() {
        m2.j("MicroMsg.CameraKitRecordViewLayout", "onCreate", null);
        try {
            this.f146586d.f(m.ON_CREATE);
        } catch (Exception e16) {
            m2.e("MicroMsg.CameraKitRecordViewLayout", "onCreate error " + e16.getMessage(), null);
        }
    }

    public final void d() {
        m2.j("MicroMsg.CameraKitRecordViewLayout", hashCode() + " onDestroy", null);
        try {
            this.f146586d.f(m.ON_DESTROY);
        } catch (Exception e16) {
            m2.e("MicroMsg.CameraKitRecordViewLayout", "onDestroy error " + e16.getMessage(), null);
        }
        y0.e(this.f146589g, null, 1, null);
    }

    public final void e() {
        m2.j("MicroMsg.CameraKitRecordViewLayout", "onPause", null);
        this.f146595p = false;
        if (this.f146594o) {
            return;
        }
        try {
            this.f146594o = true;
            this.f146586d.f(m.ON_PAUSE);
        } catch (Exception e16) {
            m2.e("MicroMsg.CameraKitRecordViewLayout", "onPause error " + e16.getMessage(), null);
        }
    }

    @Override // ql0.c
    public Object f(Continuation continuation) {
        Object objF = this.f146587e.f(continuation);
        return objF == a.f373049d ? objF : f0.f319900a;
    }

    @Override // ql0.c
    public Object g(lm0.c cVar, Continuation continuation) {
        byte[] bArrArray;
        u uVar;
        System.currentTimeMillis();
        int i16 = this.f146593n;
        int i17 = this.f146592m;
        boolean z16 = this.f146595p;
        if (i16 % i17 == 0 && z16) {
            g gVar = i.f374260a;
            if (cVar == null) {
                bArrArray = null;
            } else {
                int i18 = cVar.f298746e;
                int i19 = cVar.f298751m;
                int i26 = cVar.f298752n;
                int[] iArr = new int[1];
                GLES20.glGenFramebuffers(1, iArr, 0);
                GLES20.glBindFramebuffer(36160, iArr[0]);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, i18, 0);
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i19 * i26 * 4);
                GLES20.glReadPixels(0, 0, i19, i26, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, byteBufferAllocate);
                bArrArray = byteBufferAllocate.array();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glDeleteFramebuffers(1, iArr, 0);
            }
            if (bArrArray != null && (uVar = this.f146590h) != null) {
                uVar.a(bArrArray);
            }
        }
        this.f146593n++;
        return this.f146587e.g(cVar, continuation);
    }

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        return this.f146586d;
    }

    public final void h() {
        m2.j("MicroMsg.CameraKitRecordViewLayout", "onResume", null);
        this.f146594o = false;
        try {
            this.f146586d.f(m.ON_RESUME);
        } catch (Exception e16) {
            m2.e("MicroMsg.CameraKitRecordViewLayout", "onResume error " + e16.getMessage(), null);
        }
    }

    public final void i(int i16) {
        m2.j("MicroMsg.CameraKitRecordViewLayout", "startPreview " + i16, null);
        Context context = getContext();
        o.f(context, "getContext(...)");
        this.f146588f.n(context, new h(null, new am0.c(3, 0, i16, null, null, true, 26, null), new am0.g(-1, -1), new b(false, false, false, false, false, 7, null), 1, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object j(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof ui3.s
            if (r0 == 0) goto L13
            r0 = r7
            ui3.s r0 = (ui3.s) r0
            int r1 = r0.f373185f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f373185f = r1
            goto L18
        L13:
            ui3.s r0 = new ui3.s
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f373183d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f373185f
            java.lang.String r3 = "MicroMsg.CameraKitRecordViewLayout"
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L32
            if (r2 != r5) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)
            goto L46
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L32:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.String r7 = "stopRecord"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r7, r4)
            r0.f373185f = r5
            wi3.l r7 = r6.f146587e
            java.lang.Object r7 = r7.k(r5, r0)
            if (r7 != r1) goto L46
            return r1
        L46:
            oh5.l r7 = (oh5.l) r7
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "stop result >> "
            r0.<init>(r1)
            java.lang.Object r1 = r7.f319907d
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r4)
            oh5.l r0 = new oh5.l
            java.lang.Object r1 = r7.f319908e
            fn0.b r1 = (fn0.b) r1
            if (r1 == 0) goto L6c
            java.lang.String r4 = r1.f231923a
        L6c:
            java.lang.Object r7 = r7.f319907d
            r0.<init>(r7, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitRecordViewLayout.j(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraKitRecordViewLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f146586d = new b0(this);
        l lVar = new l(false, 1, null);
        this.f146587e = lVar;
        x0 x0VarA = y0.a(((b3) r3.a(null, 1, null)).plus(p1.f293216c));
        this.f146589g = x0VarA;
        LayoutInflater.from(getContext()).inflate(R.layout.dma, (ViewGroup) this, true);
        KeyEvent.Callback callbackFindViewById = findViewById(R.id.b5a);
        o.f(callbackFindViewById, "findViewById(...)");
        j jVar = (j) callbackFindViewById;
        this.f146588f = jVar;
        jVar.m0(this);
        jVar.setCustomRender(this);
        kotlinx.coroutines.l.d(x0VarA, null, null, new r(this, null), 3, null);
        lVar.i(true);
    }
}
