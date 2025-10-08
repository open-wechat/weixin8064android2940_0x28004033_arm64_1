package com.tencent.mm.plugin.finder.voice;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelvoiceaddr.SceneVoiceInputAddrProxy;
import com.tencent.mm.plugin.finder.live.plugin.lq;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMEditText;
import g70.f;
import gw0.d;
import gw0.v;
import h70.j;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import m50.i;
import ni0.s;
import pp4.u;
import qb2.nc;
import yo2.a0;
import yo2.b;
import yo2.c;
import yo2.e;
import yo2.h;
import yo2.k;
import yo2.l;
import yo2.m;
import yo2.n;
import yo2.p;
import yo2.r;
import yo2.z;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0004\b\u000e\u0010\u000fB#\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\b\u000e\u0010\u0012J\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0086D\u00a2\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/plugin/finder/voice/FinderLiveVoiceInputLayoutImpl;", "Lcom/tencent/mm/plugin/finder/voice/FinderLiveVoiceInputLayout;", "Lyo2/b;", "getVoiceInputDrawable", "", "z", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class FinderLiveVoiceInputLayoutImpl extends FinderLiveVoiceInputLayout {
    public static final /* synthetic */ int G = 0;
    public View A;
    public TextView B;
    public b C;
    public boolean D;
    public boolean E;
    public final View.OnTouchListener F;

    /* renamed from: z, reason: collision with root package name and from kotlin metadata */
    public final String TAG;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveVoiceInputLayoutImpl(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputLayout
    public void c(boolean z16) {
        i(new l(this));
    }

    @Override // com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputLayout
    public void d(int i16) {
        i(new m(this, i16));
    }

    @Override // com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputLayout
    public void e() {
        i(new n(this));
    }

    public final void g(boolean z16, boolean z17) {
        b bVar;
        b bVar2;
        Activity activity;
        d sceneVoiceInputAddrProxy;
        getCurrentState();
        if (getCurrentState() != getSTATE_PREPARED()) {
            if (getCurrentState() != getSTATE_STARTED()) {
                if (!z16 && !z17) {
                    a();
                    return;
                } else {
                    if (!z16 || z17 || (bVar = this.C) == null) {
                        return;
                    }
                    bVar.b();
                    return;
                }
            }
            if (!z17) {
                b();
                return;
            }
            b bVar3 = this.C;
            if (bVar3 != null) {
                bVar3.b();
            }
            a();
            if (getLongClickListener() != null) {
                yo2.d longClickListener = getLongClickListener();
                o.d(longClickListener);
                FinderLiveVoiceInputPanel.b(((a0) longClickListener).f438165a, R.string.no8);
                return;
            }
            return;
        }
        if (z16 || z17) {
            if (!z16 || z17 || (bVar2 = this.C) == null) {
                return;
            }
            bVar2.b();
            return;
        }
        if (gp.b.C(getContext()) || gp.b.v(getContext()) || gp.b.e(getContext())) {
            e();
            return;
        }
        j jVar = (j) n0.c(j.class);
        Context context = getContext();
        ((f) jVar).getClass();
        if (!u.d(context, "android.permission.RECORD_AUDIO", true)) {
            if (getContext() instanceof Activity) {
                Context context2 = getContext();
                o.e(context2, "null cannot be cast to non-null type android.app.Activity");
                activity = (Activity) context2;
            } else {
                activity = null;
            }
            if (activity != null) {
                ((f) ((j) n0.c(j.class))).ga(activity, new String[]{"android.permission.RECORD_AUDIO"}, 80, null, null);
            }
            m2.j(this.f128545d, "context = " + activity, null);
            return;
        }
        if (this.currentState != this.STATE_PREPARED) {
            return;
        }
        this.currentState = this.STATE_STARTED;
        e eVar = this.voiceDetectListener;
        if (eVar != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            FinderLiveVoiceInputPanel finderLiveVoiceInputPanel = ((z) eVar).f438219a;
            finderLiveVoiceInputPanel.getClass();
            Object[] objArr = {Long.valueOf(jCurrentTimeMillis)};
            String str = finderLiveVoiceInputPanel.f128564d;
            m2.j(str, "VoiceDetectListener onDetectStart time %s", objArr);
            finderLiveVoiceInputPanel.f128577t = false;
            finderLiveVoiceInputPanel.f128578u = true;
            finderLiveVoiceInputPanel.f128579v = true;
            finderLiveVoiceInputPanel.e();
            finderLiveVoiceInputPanel.f128578u = false;
            c cVar = finderLiveVoiceInputPanel.f128582y;
            if (cVar != null) {
                cVar.f438196i = 3;
            }
            if (cVar != null) {
                cVar.a(finderLiveVoiceInputPanel.f128572o);
            }
            m2.j(str, "pauseMusic", null);
            s sVarQ0 = nc.f334681a.q0();
            if (sVarQ0 != null) {
                sVarQ0.a1(true);
            }
            MMEditText mMEditText = finderLiveVoiceInputPanel.f128572o;
            if (mMEditText != null) {
                mMEditText.setCursorVisible(false);
                MMEditText mMEditText2 = finderLiveVoiceInputPanel.f128572o;
                if (mMEditText2 != null) {
                    mMEditText2.requestFocus();
                }
                x8.s0(finderLiveVoiceInputPanel.f128565e);
            }
            Context context3 = finderLiveVoiceInputPanel.f128574q;
            if (context3 instanceof Activity) {
                o.e(context3, "null cannot be cast to non-null type android.app.Activity");
                ((Activity) context3).getWindow().addFlags(128);
            }
            TextView textView = finderLiveVoiceInputPanel.f128568h;
            if (textView != null) {
                textView.setVisibility(8);
            }
            View view = finderLiveVoiceInputPanel.f128567g;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/voice/FinderLiveVoiceInputPanel$listener$1", "onDetectStart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                a.f(view, "com/tencent/mm/plugin/finder/voice/FinderLiveVoiceInputPanel$listener$1", "onDetectStart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            MMEditText mMEditText3 = finderLiveVoiceInputPanel.f128572o;
            if (mMEditText3 != null) {
                mMEditText3.setHint(finderLiveVoiceInputPanel.getResources().getString(R.string.no6));
            }
            r rVar = finderLiveVoiceInputPanel.f128571n;
            if (rVar != null) {
                ((lq) rVar).a(true);
            }
            View view2 = finderLiveVoiceInputPanel.f128570m;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Float.valueOf(0.5f));
                Collections.reverse(arrayList2);
                a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/voice/FinderLiveVoiceInputPanel$listener$1", "onDetectStart", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
                a.f(view2, "com/tencent/mm/plugin/finder/voice/FinderLiveVoiceInputPanel$listener$1", "onDetectStart", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
        }
        e4 e4Var = this.amplitudeTimer;
        o.d(e4Var);
        e4Var.c(50L, 50L);
        h(true);
        if (a3.q()) {
            ((l50.o) ((i) n0.c(i.class))).getClass();
            sceneVoiceInputAddrProxy = new v();
        } else {
            ((l50.o) ((i) n0.c(i.class))).getClass();
            sceneVoiceInputAddrProxy = SceneVoiceInputAddrProxy.getInstance();
        }
        this.f128547f = sceneVoiceInputAddrProxy;
        if (sceneVoiceInputAddrProxy != null) {
            sceneVoiceInputAddrProxy.init(this.f128550i, 8, new h(this));
        }
        d dVar = this.f128547f;
        if (dVar != null) {
            dVar.start();
        }
    }

    public final String getTAG() {
        return this.TAG;
    }

    /* renamed from: getVoiceInputDrawable, reason: from getter */
    public final b getC() {
        return this.C;
    }

    public void h(boolean z16) {
        i(new yo2.o(this, z16));
    }

    public final void i(Runnable runnable) {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            x3.h(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveVoiceInputLayoutImpl(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.TAG = "MicroMsg.FinderLiveVoiceInputLayoutImpl";
        k kVar = new k(this);
        p pVar = new p(this);
        this.F = pVar;
        View viewInflate = View.inflate(context, R.layout.e5z, this);
        View viewFindViewById = viewInflate.findViewById(R.id.f43746p71);
        this.A = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setLayerType(1, null);
        }
        b bVar = new b(context);
        this.C = bVar;
        View view = this.A;
        if (view != null) {
            view.setBackground(bVar);
        }
        View view2 = this.A;
        if (view2 != null) {
            view2.setEnabled(true);
        }
        View view3 = this.A;
        if (view3 != null) {
            view3.setOnTouchListener(pVar);
        }
        View view4 = this.A;
        if (view4 != null) {
            view4.setOnLongClickListener(kVar);
        }
        View viewFindViewById2 = viewInflate.findViewById(R.id.t2z);
        o.e(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        this.B = (TextView) viewFindViewById2;
        f(true);
        if (isInEditMode() || w4.s(a3.f181960a)) {
            return;
        }
        i(new yo2.j(this));
        this.currentState = this.STATE_PREPARED;
        e();
        e eVar = this.voiceDetectListener;
        if (eVar != null) {
            ((z) eVar).a(12, -1, -1);
        }
    }
}
