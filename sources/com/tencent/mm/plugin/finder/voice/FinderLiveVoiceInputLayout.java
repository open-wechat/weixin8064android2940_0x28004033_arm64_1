package com.tencent.mm.plugin.finder.voice;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.finder.live.plugin.lq;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.widget.MMEditText;
import gw0.d;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.chromium.base.BaseSwitches;
import yo2.c;
import yo2.e;
import yo2.f;
import yo2.g;
import yo2.i;
import yo2.r;
import yo2.z;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0002\u0002\tB\u001b\b\u0016\u0012\u0006\u0010F\u001a\u00020E\u0012\b\u0010H\u001a\u0004\u0018\u00010G\u00a2\u0006\u0004\bI\u0010JB#\b\u0016\u0012\u0006\u0010F\u001a\u00020E\u0012\b\u0010H\u001a\u0004\u0018\u00010G\u0012\u0006\u0010K\u001a\u00020\u0006\u00a2\u0006\u0004\bI\u0010LJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0018\u001a\u00020\u00118\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001d\u001a\u00020\u00068\u0006X\u0086D\u00a2\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\u00020\u00068\u0006X\u0086D\u00a2\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u001cR\u001a\u0010#\u001a\u00020\u00068\u0006X\u0086D\u00a2\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b\"\u0010\u001cR\u001a\u0010&\u001a\u00020\u00068\u0006X\u0086D\u00a2\u0006\f\n\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010\u001cR\u001a\u0010)\u001a\u00020\u00068\u0006X\u0086D\u00a2\u0006\f\n\u0004\b'\u0010\u001a\u001a\u0004\b(\u0010\u001cR\"\u0010.\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b*\u0010\u001a\u001a\u0004\b+\u0010\u001c\"\u0004\b,\u0010-R$\u00105\u001a\u0004\u0018\u00010\u00028\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001c\u0010;\u001a\u0004\u0018\u0001068\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001c\u0010>\u001a\u0004\u0018\u0001068\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b<\u00108\u001a\u0004\b=\u0010:R\u001c\u0010D\u001a\u0004\u0018\u00010?8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\u00a8\u0006M"}, d2 = {"Lcom/tencent/mm/plugin/finder/voice/FinderLiveVoiceInputLayout;", "Landroid/widget/LinearLayout;", "Lyo2/d;", "lisnter", "Loh5/f0;", "setLongClickLisnter", "", "langType", "setLangType", "Lyo2/e;", "e", "Lyo2/e;", "getVoiceDetectListener", "()Lyo2/e;", "setVoiceDetectListener", "(Lyo2/e;)V", "voiceDetectListener", "", "g", "Z", "getMFromFullScreen", "()Z", "setMFromFullScreen", "(Z)V", "mFromFullScreen", "m", "I", "getSTATE_PREPARED", "()I", "STATE_PREPARED", "n", "getSTATE_STARTED", "STATE_STARTED", "o", "getSTATE_WAITING", "STATE_WAITING", "p", "getSTATE_CLICK_START", "STATE_CLICK_START", "q", "getSTATE_CLICK_STATUS", "STATE_CLICK_STATUS", "t", "getCurrentState", "setCurrentState", "(I)V", "currentState", "u", "Lyo2/d;", "getLongClickListener", "()Lyo2/d;", "setLongClickListener", "(Lyo2/d;)V", "longClickListener", "Lcom/tencent/mm/sdk/platformtools/q3;", BaseSwitches.V, "Lcom/tencent/mm/sdk/platformtools/q3;", "getMmHandler", "()Lcom/tencent/mm/sdk/platformtools/q3;", "mmHandler", "w", "getCallUiHandler", "callUiHandler", "Lcom/tencent/mm/sdk/platformtools/e4;", "x", "Lcom/tencent/mm/sdk/platformtools/e4;", "getAmplitudeTimer", "()Lcom/tencent/mm/sdk/platformtools/e4;", "amplitudeTimer", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public class FinderLiveVoiceInputLayout extends LinearLayout {

    /* renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f128544y = 0;

    /* renamed from: d, reason: collision with root package name */
    public final String f128545d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public e voiceDetectListener;

    /* renamed from: f, reason: collision with root package name */
    public d f128547f;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public boolean mFromFullScreen;

    /* renamed from: h, reason: collision with root package name */
    public final int f128549h;

    /* renamed from: i, reason: collision with root package name */
    public int f128550i;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final int STATE_PREPARED;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public final int STATE_STARTED;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public final int STATE_WAITING;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public final int STATE_CLICK_START;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public final int STATE_CLICK_STATUS;

    /* renamed from: r, reason: collision with root package name */
    public final int f128556r;

    /* renamed from: s, reason: collision with root package name */
    public final int f128557s;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public int currentState;

    /* renamed from: u, reason: collision with root package name and from kotlin metadata */
    public yo2.d longClickListener;

    /* renamed from: v, reason: collision with root package name and from kotlin metadata */
    public final q3 mmHandler;

    /* renamed from: w, reason: collision with root package name and from kotlin metadata */
    public final q3 callUiHandler;

    /* renamed from: x, reason: collision with root package name and from kotlin metadata */
    public final e4 amplitudeTimer;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveVoiceInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() {
        /*
            r14 = this;
            int r0 = r14.currentState
            int r1 = r14.STATE_PREPARED
            if (r0 != r1) goto L7
            return
        L7:
            r14.currentState = r1
            yo2.e r0 = r14.voiceDetectListener
            r1 = 1
            if (r0 == 0) goto Ld7
            kotlin.jvm.internal.o.d(r0)
            yo2.z r0 = (yo2.z) r0
            com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputPanel r0 = r0.f438219a
            java.lang.String r2 = r0.f128564d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "VoiceDetectListener onDetectCancel time "
            r3.<init>(r4)
            long r4 = java.lang.System.currentTimeMillis()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r4)
            com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputPanel.a(r0)
            yo2.c r2 = r0.f128582y
            if (r2 == 0) goto L39
            com.tencent.mm.ui.widget.MMEditText r3 = r0.f128572o
            r2.b(r3)
        L39:
            r0.e()
            android.content.Context r2 = r0.f128574q
            boolean r3 = r2 instanceof android.app.Activity
            if (r3 == 0) goto L52
            java.lang.String r3 = "null cannot be cast to non-null type android.app.Activity"
            kotlin.jvm.internal.o.e(r2, r3)
            android.app.Activity r2 = (android.app.Activity) r2
            android.view.Window r2 = r2.getWindow()
            r3 = 128(0x80, float:1.8E-43)
            r2.clearFlags(r3)
        L52:
            yo2.r r2 = r0.f128571n
            r3 = 0
            if (r2 == 0) goto L5c
            com.tencent.mm.plugin.finder.live.plugin.lq r2 = (com.tencent.mm.plugin.finder.live.plugin.lq) r2
            r2.a(r3)
        L5c:
            com.tencent.mm.ui.widget.MMEditText r2 = r0.f128572o
            if (r2 == 0) goto L63
            r2.setHint(r4)
        L63:
            android.view.View r2 = r0.f128570m
            if (r2 != 0) goto L68
            goto Lae
        L68:
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.lang.ThreadLocal r5 = je0.c.f279565a
            r5 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            r13.add(r5)
            java.util.Collections.reverse(r13)
            java.lang.Object[] r6 = r13.toArray()
            java.lang.String r7 = "com/tencent/mm/plugin/finder/voice/FinderLiveVoiceInputPanel$listener$1"
            java.lang.String r8 = "onDetectCancel"
            java.lang.String r9 = "()V"
            java.lang.String r10 = "android/view/View_EXEC_"
            java.lang.String r11 = "setAlpha"
            java.lang.String r12 = "(F)V"
            r5 = r2
            ie0.a.d(r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.Object r5 = r13.get(r3)
            java.lang.Float r5 = (java.lang.Float) r5
            float r5 = r5.floatValue()
            r2.setAlpha(r5)
            java.lang.String r6 = "com/tencent/mm/plugin/finder/voice/FinderLiveVoiceInputPanel$listener$1"
            java.lang.String r7 = "onDetectCancel"
            java.lang.String r8 = "()V"
            java.lang.String r9 = "android/view/View_EXEC_"
            java.lang.String r10 = "setAlpha"
            java.lang.String r11 = "(F)V"
            r5 = r2
            ie0.a.f(r5, r6, r7, r8, r9, r10, r11)
        Lae:
            android.widget.TextView r2 = r0.f128569i
            if (r2 != 0) goto Lb3
            goto Ld7
        Lb3:
            java.util.ArrayList r5 = r0.C
            int r5 = r5.size()
            r6 = 2
            if (r5 < r6) goto Ld2
            com.tencent.mm.ui.widget.MMEditText r0 = r0.f128572o
            if (r0 == 0) goto Lc4
            android.text.Editable r4 = r0.getText()
        Lc4:
            if (r4 == 0) goto Lcf
            int r0 = r4.length()
            if (r0 != 0) goto Lcd
            goto Lcf
        Lcd:
            r0 = r3
            goto Ld0
        Lcf:
            r0 = r1
        Ld0:
            if (r0 != 0) goto Ld4
        Ld2:
            r3 = 8
        Ld4:
            r2.setVisibility(r3)
        Ld7:
            gw0.d r0 = r14.f128547f
            if (r0 == 0) goto Le1
            kotlin.jvm.internal.o.d(r0)
            r0.cancel(r1)
        Le1:
            r14.e()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputLayout.a():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            r14 = this;
            int r0 = r14.currentState
            int r1 = r14.STATE_PREPARED
            if (r0 == r1) goto Lcd
            int r1 = r14.STATE_STARTED
            if (r0 == r1) goto Lc
            goto Lcd
        Lc:
            int r0 = r14.STATE_WAITING
            r14.currentState = r0
            yo2.e r0 = r14.voiceDetectListener
            r1 = 0
            r2 = 1
            if (r0 == 0) goto La5
            kotlin.jvm.internal.o.d(r0)
            yo2.z r0 = (yo2.z) r0
            com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputPanel r0 = r0.f438219a
            yo2.r r3 = r0.f128571n
            if (r3 == 0) goto L26
            com.tencent.mm.plugin.finder.live.plugin.lq r3 = (com.tencent.mm.plugin.finder.live.plugin.lq) r3
            r3.a(r1)
        L26:
            com.tencent.mm.ui.widget.MMEditText r3 = r0.f128572o
            r4 = 0
            if (r3 == 0) goto L2e
            r3.setHint(r4)
        L2e:
            android.view.View r3 = r0.f128570m
            if (r3 != 0) goto L33
            goto L79
        L33:
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.lang.ThreadLocal r5 = je0.c.f279565a
            r5 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            r13.add(r5)
            java.util.Collections.reverse(r13)
            java.lang.Object[] r6 = r13.toArray()
            java.lang.String r7 = "com/tencent/mm/plugin/finder/voice/FinderLiveVoiceInputPanel$listener$1"
            java.lang.String r8 = "onDetectStop"
            java.lang.String r9 = "()V"
            java.lang.String r10 = "android/view/View_EXEC_"
            java.lang.String r11 = "setAlpha"
            java.lang.String r12 = "(F)V"
            r5 = r3
            ie0.a.d(r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.Object r5 = r13.get(r1)
            java.lang.Float r5 = (java.lang.Float) r5
            float r5 = r5.floatValue()
            r3.setAlpha(r5)
            java.lang.String r6 = "com/tencent/mm/plugin/finder/voice/FinderLiveVoiceInputPanel$listener$1"
            java.lang.String r7 = "onDetectStop"
            java.lang.String r8 = "()V"
            java.lang.String r9 = "android/view/View_EXEC_"
            java.lang.String r10 = "setAlpha"
            java.lang.String r11 = "(F)V"
            r5 = r3
            ie0.a.f(r5, r6, r7, r8, r9, r10, r11)
        L79:
            android.widget.TextView r3 = r0.f128569i
            if (r3 != 0) goto L7e
            goto La5
        L7e:
            java.util.ArrayList r5 = r0.C
            int r5 = r5.size()
            r6 = 2
            if (r5 < r6) goto La0
            com.tencent.mm.ui.widget.MMEditText r0 = r0.f128572o
            if (r0 == 0) goto L8f
            android.text.Editable r4 = r0.getText()
        L8f:
            if (r4 == 0) goto L9a
            int r0 = r4.length()
            if (r0 != 0) goto L98
            goto L9a
        L98:
            r0 = r1
            goto L9b
        L9a:
            r0 = r2
        L9b:
            if (r0 != 0) goto L9e
            goto La0
        L9e:
            r0 = r1
            goto La2
        La0:
            r0 = 8
        La2:
            r3.setVisibility(r0)
        La5:
            com.tencent.mm.sdk.platformtools.e4 r0 = r14.amplitudeTimer
            if (r0 == 0) goto Lac
            r0.d()
        Lac:
            com.tencent.mm.sdk.platformtools.q3 r0 = r14.mmHandler
            kotlin.jvm.internal.o.d(r0)
            r0.removeMessages(r1)
            int r3 = r14.f128556r
            long r3 = (long) r3
            r0.sendEmptyMessageDelayed(r1, r3)
            int r1 = r14.f128557s
            long r3 = (long) r1
            r0.sendEmptyMessageDelayed(r2, r3)
            r14.c(r2)
            gw0.d r0 = r14.f128547f
            if (r0 == 0) goto Lcd
            kotlin.jvm.internal.o.d(r0)
            r0.stop(r2)
        Lcd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputLayout.b():void");
    }

    public void c(boolean z16) {
    }

    public void d(int i16) {
    }

    public void e() {
    }

    public final void f(boolean z16) {
        e eVar;
        int i16 = this.currentState;
        int i17 = this.STATE_PREPARED;
        if (i16 == i17) {
            return;
        }
        this.currentState = i17;
        e();
        if (!z16 || (eVar = this.voiceDetectListener) == null) {
            return;
        }
        o.d(eVar);
        FinderLiveVoiceInputPanel finderLiveVoiceInputPanel = ((z) eVar).f438219a;
        m2.j(finderLiveVoiceInputPanel.f128564d, "VoiceDetectListener onStateReset time %s", Long.valueOf(System.currentTimeMillis()));
        c cVar = finderLiveVoiceInputPanel.f128582y;
        if (cVar != null) {
            cVar.b(finderLiveVoiceInputPanel.f128572o);
        }
        finderLiveVoiceInputPanel.e();
        Context context = finderLiveVoiceInputPanel.f128574q;
        if (context instanceof Activity) {
            o.e(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).getWindow().clearFlags(128);
        }
        r rVar = finderLiveVoiceInputPanel.f128571n;
        if (rVar != null) {
            ((lq) rVar).a(false);
        }
        MMEditText mMEditText = finderLiveVoiceInputPanel.f128572o;
        if (mMEditText != null) {
            mMEditText.setHint((CharSequence) null);
        }
    }

    public final e4 getAmplitudeTimer() {
        return this.amplitudeTimer;
    }

    public final q3 getCallUiHandler() {
        return this.callUiHandler;
    }

    public final int getCurrentState() {
        return this.currentState;
    }

    public final yo2.d getLongClickListener() {
        return this.longClickListener;
    }

    public final boolean getMFromFullScreen() {
        return this.mFromFullScreen;
    }

    public final q3 getMmHandler() {
        return this.mmHandler;
    }

    public final int getSTATE_CLICK_START() {
        return this.STATE_CLICK_START;
    }

    public final int getSTATE_CLICK_STATUS() {
        return this.STATE_CLICK_STATUS;
    }

    public final int getSTATE_PREPARED() {
        return this.STATE_PREPARED;
    }

    public final int getSTATE_STARTED() {
        return this.STATE_STARTED;
    }

    public final int getSTATE_WAITING() {
        return this.STATE_WAITING;
    }

    public final e getVoiceDetectListener() {
        return this.voiceDetectListener;
    }

    public final void setCurrentState(int i16) {
        this.currentState = i16;
    }

    public final void setLangType(int i16) {
        this.f128550i = i16;
    }

    public final void setLongClickLisnter(yo2.d dVar) {
        this.longClickListener = dVar;
    }

    public final void setLongClickListener(yo2.d dVar) {
        this.longClickListener = dVar;
    }

    public final void setMFromFullScreen(boolean z16) {
        this.mFromFullScreen = z16;
    }

    public final void setVoiceDetectListener(e eVar) {
        this.voiceDetectListener = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveVoiceInputLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f128545d = "MicroMsg.FinderLiveVoiceInputLayout";
        this.f128549h = 1;
        this.f128550i = 1;
        this.STATE_PREPARED = 1;
        this.STATE_STARTED = 2;
        this.STATE_WAITING = 3;
        this.STATE_CLICK_START = 4;
        this.STATE_CLICK_STATUS = 5;
        this.f128556r = 3000;
        this.f128557s = 10000;
        this.currentState = 1;
        this.mmHandler = new i(this);
        this.callUiHandler = new g(this);
        this.amplitudeTimer = new e4(new f(this), true);
    }
}
