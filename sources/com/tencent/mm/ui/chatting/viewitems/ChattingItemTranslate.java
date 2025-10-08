package com.tencent.mm.ui.chatting.viewitems;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.anim.content.AnimSizeRelativeLayout;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class ChattingItemTranslate extends AnimSizeRelativeLayout {

    /* renamed from: e */
    public MMNeat7extView f190446e;

    /* renamed from: f */
    public LinearLayout f190447f;

    /* renamed from: g */
    public ProgressBar f190448g;

    /* renamed from: h */
    public TextView f190449h;

    /* renamed from: i */
    public int f190450i;

    /* renamed from: m */
    public boolean f190451m;

    /* renamed from: n */
    public com.tencent.mm.sdk.platformtools.e4 f190452n;

    /* renamed from: o */
    public WeakReference f190453o;

    /* renamed from: p */
    public long f190454p;

    /* renamed from: q */
    public com.tencent.neattextview.textview.view.f f190455q;

    /* renamed from: r */
    public final SpannableStringBuilder f190456r;

    /* renamed from: s */
    public final int f190457s;

    /* renamed from: t */
    public final CharacterStyle f190458t;

    /* renamed from: u */
    public final GestureDetector f190459u;

    public ChattingItemTranslate(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f190450i = 0;
        this.f190451m = false;
        this.f190452n = null;
        this.f190453o = null;
        this.f190454p = 0L;
        this.f190456r = new SpannableStringBuilder();
        this.f190457s = 3;
        this.f190458t = new ForegroundColorSpan(-5066062);
        this.f190459u = new GestureDetector(getContext(), new hq(this));
    }

    public static void a(ChattingItemTranslate chattingItemTranslate) {
        iq iqVar;
        if (chattingItemTranslate.getContentView() == null || (iqVar = (iq) chattingItemTranslate.getContentView().getTag()) == null) {
            return;
        }
        int iC = iqVar.c();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemTranslate", "scrollToVisibility!! position:%s", Integer.valueOf(iC));
        View viewK0 = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) ((nx4.c) chattingItemTranslate.f190453o.get()).f315255c.a(hx4.w.class))).K0(iC);
        if (viewK0 == null || viewK0.getTop() <= 0) {
            return;
        }
        nx4.c cVar = (nx4.c) chattingItemTranslate.f190453o.get();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iC));
        Collections.reverse(arrayList);
        ie0.a.d(cVar, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemTranslate", "scrollToVisibility", "()V", "Undefined", "scrollToPosition", "(I)V");
        cVar.K(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(cVar, "com/tencent/mm/ui/chatting/viewitems/ChattingItemTranslate", "scrollToVisibility", "()V", "Undefined", "scrollToPosition", "(I)V");
    }

    private boolean getNewAnimationConfig() {
        return true;
    }

    public final void b(CharSequence charSequence, int i16, long j16, boolean z16) {
        if (i16 <= this.f190450i && !getNewAnimationConfig()) {
            this.f190450i = i16 - 2;
        }
        Object[] objArr = new Object[5];
        objArr[0] = Integer.valueOf(this.f190446e.hashCode());
        objArr[1] = Long.valueOf(j16);
        objArr[2] = charSequence != null ? com.tencent.mm.sdk.platformtools.x8.G1(charSequence.toString()) : "null";
        objArr[3] = Integer.valueOf(i16);
        objArr[4] = Integer.valueOf(this.f190450i);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemTranslate", "doVoiceTextAnimation(%s) %s %s %s %s", objArr);
        com.tencent.mm.sdk.platformtools.e4 e4Var = new com.tencent.mm.sdk.platformtools.e4(Looper.getMainLooper(), (com.tencent.mm.sdk.platformtools.d4) new eq(this, charSequence, j16, i16), true);
        this.f190452n = e4Var;
        e4Var.c(0L, getNewAnimationConfig() ? 150L : 200L);
    }

    public void c() {
        this.f190446e = (MMNeat7extView) findViewById(R.id.brv);
        this.f190448g = (ProgressBar) findViewById(R.id.brw);
        this.f190447f = (LinearLayout) findViewById(R.id.brt);
        this.f190449h = (TextView) findViewById(R.id.brs);
        getSizeAnimController().f274850c = false;
    }

    public void d() {
        getSizeAnimController().f274850c = false;
        iw4.l sizeAnimController = getSizeAnimController();
        sizeAnimController.f274852e = false;
        sizeAnimController.f274855h = -1;
        sizeAnimController.f274856i = null;
        ValueAnimator valueAnimator = sizeAnimController.f274857j;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        sizeAnimController.f274857j = null;
    }

    public void e(CharSequence charSequence, kq kqVar, long j16) throws Exception {
        f(charSequence, kqVar, false, jq.Text, j16, null);
    }

    public void f(CharSequence charSequence, kq kqVar, boolean z16, jq jqVar, long j16, nx4.c cVar) throws Exception {
        int length;
        int i16;
        if (com.tencent.mm.sdk.platformtools.x8.J0(charSequence)) {
            if (kqVar != kq.NoTransform) {
                d();
                gn.d dVar = gn.d.f254624a;
                if ((!gn.d.f254626c.containsKey(Long.valueOf(j16))) & (j16 != gn.d.f254632i)) {
                    this.f190448g.setVisibility(0);
                }
                this.f190448g.setEnabled(true);
                this.f190446e.setVisibility(8);
                g(false);
                setVisibility(8);
                return;
            }
            return;
        }
        if (cVar != null) {
            this.f190453o = new WeakReference(cVar);
        }
        this.f190446e.setMaxWidth(((int) (com.tencent.mm.ui.chatting.l5.e(com.tencent.mm.sdk.platformtools.a3.f181960a) / js4.e.f284028g)) - is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 5));
        this.f190446e.setVisibility(0);
        this.f190448g.setVisibility(8);
        jq jqVar2 = jq.Voice;
        kq kqVar2 = kq.Transformed;
        kq kqVar3 = kq.Transforming;
        if (jqVar == jqVar2) {
            if (getNewAnimationConfig()) {
                getSizeAnimController().f274850c = true;
                getSizeAnimController().f274853f = 125;
                getSizeAnimController().f274854g = true;
            }
            g(false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemTranslate", "setContent(%s) msgId:%s currentMsgId:%s content:%s status:%s canAnimation:%s currentContentLength:%s", Integer.valueOf(this.f190446e.hashCode()), Long.valueOf(j16), Long.valueOf(this.f190454p), com.tencent.mm.sdk.platformtools.x8.G1(charSequence.toString()), kqVar, Boolean.valueOf(z16), Integer.valueOf(this.f190450i));
            if (this.f190454p != j16) {
                this.f190446e.b("");
                this.f190450i = 0;
                com.tencent.mm.sdk.platformtools.e4 e4Var = this.f190452n;
                if (e4Var != null) {
                    e4Var.d();
                }
                this.f190452n = null;
                this.f190451m = false;
            }
            this.f190454p = j16;
            if (z16) {
                this.f190446e.b("");
                this.f190450i = 0;
                com.tencent.mm.sdk.platformtools.e4 e4Var2 = this.f190452n;
                if (e4Var2 != null) {
                    e4Var2.d();
                }
                this.f190452n = null;
                this.f190451m = true;
            }
            if (kqVar == kqVar2 && z16) {
                com.tencent.mm.sdk.platformtools.e4 e4Var3 = this.f190452n;
                if (e4Var3 != null) {
                    e4Var3.d();
                }
                b(charSequence, charSequence.length(), j16, true);
                this.f190451m = false;
            } else if (kqVar == kqVar3 || z16) {
                com.tencent.mm.sdk.platformtools.e4 e4Var4 = this.f190452n;
                if (e4Var4 != null) {
                    e4Var4.d();
                }
                if (getNewAnimationConfig()) {
                    b(charSequence, charSequence.length(), j16, true);
                } else if (charSequence.length() > 3) {
                    b(charSequence, charSequence.length() - 3, j16, false);
                } else {
                    this.f190446e.c(charSequence, TextView.BufferType.SPANNABLE, null);
                }
            } else if (kqVar != kqVar2 || this.f190452n == null) {
                d();
                this.f190446e.c(charSequence, TextView.BufferType.SPANNABLE, null);
            } else if (this.f190450i == charSequence.length()) {
                if (!this.f190446e.a().toString().equals(charSequence.toString())) {
                    this.f190446e.c(charSequence, TextView.BufferType.SPANNABLE, null);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemTranslate", "no need update content", null);
            } else if (this.f190451m) {
                com.tencent.mm.sdk.platformtools.e4 e4Var5 = this.f190452n;
                if (e4Var5 != null) {
                    e4Var5.d();
                }
                b(charSequence, charSequence.length(), j16, false);
                this.f190451m = false;
            }
        } else {
            if (kqVar == kqVar3) {
                SpannableStringBuilder spannableStringBuilder = this.f190456r;
                spannableStringBuilder.clear();
                MMNeat7extView mMNeat7extView = this.f190446e;
                if (charSequence != null && charSequence.length() != 0) {
                    int length2 = charSequence.length();
                    int i17 = this.f190457s;
                    if (length2 < i17) {
                        length = charSequence.length();
                        i16 = 0;
                    } else {
                        length = charSequence.length();
                        i16 = length - i17;
                    }
                    spannableStringBuilder.append(charSequence).setSpan(this.f190458t, i16, length, 33);
                }
                mMNeat7extView.c(spannableStringBuilder, TextView.BufferType.SPANNABLE, null);
            } else {
                this.f190446e.c(charSequence, TextView.BufferType.SPANNABLE, null);
            }
            if (kqVar == kqVar2) {
                g(true);
            } else {
                g(false);
            }
        }
        setVisibility(0);
    }

    public final void g(boolean z16) {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        if (context == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemTranslate", "showVoiceTransformFinishIcon: %s --%s", Boolean.valueOf(z16), new com.tencent.mm.sdk.platformtools.c4());
        if (z16) {
            this.f190446e.setPadding(is4.a.b(context, 10), is4.a.b(context, 8), is4.a.b(context, 10), is4.a.b(context, 4));
            this.f190447f.setVisibility(0);
        } else {
            this.f190446e.setPadding(is4.a.b(context, 10), is4.a.b(context, 8), is4.a.b(context, 10), is4.a.b(context, 8));
            this.f190447f.setVisibility(8);
        }
    }

    public MMNeat7extView getContentView() {
        return this.f190446e;
    }

    public com.tencent.mm.pluginsdk.ui.span.w getTouchListener() {
        return null;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        GestureDetector gestureDetector;
        motionEvent.getAction();
        boolean zOnTouchEvent = false;
        if (this.f190455q != null && (gestureDetector = this.f190459u) != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(motionEvent);
            Collections.reverse(arrayList);
            ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemTranslate", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
            zOnTouchEvent = gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0));
            ie0.a.g(gestureDetector, zOnTouchEvent, "com/tencent/mm/ui/chatting/viewitems/ChattingItemTranslate", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        }
        return !zOnTouchEvent ? super.onTouchEvent(motionEvent) : zOnTouchEvent;
    }

    public void setBrandWording(String str) {
        this.f190449h.setText(str);
    }

    public void setOnDoubleClickListener(com.tencent.neattextview.textview.view.f fVar) {
        this.f190455q = fVar;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemTranslate", "ChattingItemTranslate setVisibility:%s currentMsg:%s -- %s", Integer.valueOf(i16), Long.valueOf(this.f190454p), new com.tencent.mm.sdk.platformtools.c4());
        if (i16 == 8) {
            this.f190448g.setVisibility(8);
        }
    }
}
