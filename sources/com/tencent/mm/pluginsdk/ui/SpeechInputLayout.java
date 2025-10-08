package com.tencent.mm.pluginsdk.ui;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.chatting.RepairerConfigVoiceInput;
import com.tencent.mm.repairer.config.chatting.RepairerConfigVoiceInputNewGuide;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0006\tB\u001d\b\u0007\u0012\u0006\u0010'\u001a\u00020&\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(\u00a2\u0006\u0004\b*\u0010+J\f\u0010\u0005\u001a\u00020\u0004*\u00020\u0003H\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\tR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0016\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001a8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010\"\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u000fR\u001b\u0010%\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010\u000f\u00a8\u0006,"}, d2 = {"Lcom/tencent/mm/pluginsdk/ui/SpeechInputLayout;", "Landroid/widget/FrameLayout;", "Lcom/tencent/mm/ui/tools/w3;", "Landroid/view/View;", "Loh5/f0;", "setVisible", "Lcom/tencent/mm/pluginsdk/ui/z2;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnSpeechInputListener", "Lcom/tencent/mm/pluginsdk/ui/a3;", "setOnSpeechInputShowListener", "", "d", "I", "getCurV2TStatus", "()I", "setCurV2TStatus", "(I)V", "curV2TStatus", "", "e", "Z", "isShowKeyboard", "()Z", "setShowKeyboard", "(Z)V", "Landroid/animation/ObjectAnimator;", "r", "Loh5/g;", "getBgAnimator", "()Landroid/animation/ObjectAnimator;", "bgAnimator", "s", "getMaxWave", "maxWave", "t", "getMinWave", "minWave", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class SpeechInputLayout extends FrameLayout implements com.tencent.mm.ui.tools.w3 {

    /* renamed from: d, reason: from kotlin metadata */
    public int curV2TStatus;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean isShowKeyboard;

    /* renamed from: f */
    public final View f179536f;

    /* renamed from: g */
    public final View f179537g;

    /* renamed from: h */
    public final WeImageView f179538h;

    /* renamed from: i */
    public final View f179539i;

    /* renamed from: m */
    public final WeImageView f179540m;

    /* renamed from: n */
    public final View f179541n;

    /* renamed from: o */
    public z2 f179542o;

    /* renamed from: p */
    public a3 f179543p;

    /* renamed from: q */
    public int f179544q;

    /* renamed from: r, reason: from kotlin metadata */
    public final oh5.g bgAnimator;

    /* renamed from: s, reason: from kotlin metadata */
    public final oh5.g maxWave;

    /* renamed from: t, reason: from kotlin metadata */
    public final oh5.g minWave;

    /* renamed from: u */
    public final com.tencent.mm.ui.tools.z3 f179548u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpeechInputLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.bgAnimator = oh5.h.a(new c3(this));
        this.maxWave = oh5.h.a(new d3(context));
        this.minWave = oh5.h.a(new e3(context));
        LayoutInflater.from(context).inflate(R.layout.ecn, this);
        if ((context instanceof Activity ? (Activity) context : null) != null) {
            com.tencent.mm.ui.tools.z3 z3Var = new com.tencent.mm.ui.tools.z3((Activity) context);
            this.f179548u = z3Var;
            z3Var.f197543b = this;
        }
        View viewFindViewById = findViewById(R.id.u3r);
        this.f179536f = viewFindViewById;
        this.f179537g = findViewById(R.id.u3n);
        this.f179538h = (WeImageView) findViewById(R.id.u3o);
        this.f179539i = findViewById(R.id.u3p);
        this.f179540m = (WeImageView) findViewById(R.id.u3q);
        this.f179541n = findViewById(R.id.u3s);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new y2(this));
        }
        this.f179544q = context.getResources().getColor(R.color.adg);
        b();
    }

    private final int getMaxWave() {
        return ((Number) ((oh5.n) this.maxWave).getValue()).intValue();
    }

    private final int getMinWave() {
        return ((Number) ((oh5.n) this.minWave).getValue()).intValue();
    }

    public final void setVisible(View view) {
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/SpeechInputLayout", "setVisible", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/SpeechInputLayout", "setVisible", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/SpeechInputLayout", "setVisible", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/SpeechInputLayout", "setVisible", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    public final void b() {
        int iC = qy1.d.g().c(new RepairerConfigVoiceInputNewGuide());
        WeImageView weImageView = this.f179540m;
        WeImageView weImageView2 = this.f179538h;
        if (iC == 1 || qy1.d.g().c(new RepairerConfigVoiceInputNewGuide()) == 4) {
            this.f179544q = getContext().getResources().getColor(R.color.abw);
            if (weImageView2 != null) {
                weImageView2.setImageResource(R.raw.voice_input_heavy);
            }
            if (weImageView != null) {
                weImageView.setImageResource(R.raw.voice_input_filled);
            }
        } else {
            this.f179544q = getContext().getResources().getColor(R.color.adg);
            if (weImageView2 != null) {
                weImageView2.setImageResource(R.raw.mike_on_heavy);
            }
            if (weImageView != null) {
                weImageView.setImageResource(R.raw.mike_on_filled);
            }
        }
        if (weImageView2 != null) {
            weImageView2.setIconColor(this.f179544q);
        }
    }

    public final void c(int i16) {
        View view = this.f179541n;
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        int i17 = layoutParams != null ? layoutParams.width : 0;
        if (i17 > 0) {
            int iMin = Math.min(Math.max(i16 < 10 ? i17 - 2 : i17 + 2, getMinWave()), getMaxWave());
            if (layoutParams != null) {
                layoutParams.width = iMin;
            }
            if (layoutParams != null) {
                layoutParams.height = iMin;
            }
            if (view != null) {
                view.setLayoutParams(layoutParams);
            }
            if (view != null) {
                view.requestLayout();
            }
        }
    }

    public final void d(int i16) {
        Activity activity;
        View view;
        View view2;
        View view3;
        a3 a3Var;
        if (qy1.d.g().c(new RepairerConfigVoiceInput()) == 0) {
            a3 a3Var2 = this.f179543p;
            if (a3Var2 != null) {
                a3Var2.onHide();
                return;
            }
            return;
        }
        int i17 = this.curV2TStatus;
        if (i16 == i17) {
            return;
        }
        this.curV2TStatus = i16;
        View view4 = this.f179536f;
        View view5 = this.f179537g;
        if (i16 != 0) {
            View view6 = this.f179541n;
            View view7 = this.f179539i;
            View view8 = this.f179540m;
            WeImageView weImageView = this.f179538h;
            if (i16 == 1) {
                a3 a3Var3 = this.f179543p;
                if (a3Var3 != null) {
                    a3Var3.onShow();
                }
                ObjectAnimator bgAnimator = getBgAnimator();
                if (bgAnimator != null) {
                    bgAnimator.cancel();
                }
                if (weImageView != null) {
                    weImageView.setIconColor(this.f179544q);
                }
                if (i17 == 0) {
                    if (weImageView != null) {
                        setVisible(weImageView);
                    }
                    if (view4 != null) {
                        setVisible(view4);
                    }
                    if (view6 != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(8);
                        Collections.reverse(arrayList);
                        ie0.a.d(view6, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/SpeechInputLayout", "onStatusChanged", "(II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view6.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(view6, "com/tencent/mm/pluginsdk/ui/SpeechInputLayout", "onStatusChanged", "(II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    if (view7 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(8);
                        Collections.reverse(arrayList2);
                        ie0.a.d(view7, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/SpeechInputLayout", "onStatusChanged", "(II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view7.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view7, "com/tencent/mm/pluginsdk/ui/SpeechInputLayout", "onStatusChanged", "(II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    if (view8 != null) {
                        view8.setVisibility(8);
                    }
                    if (view5 != null) {
                        kw4.a.b(view5, 0.0f, 150L, h3.f180414d, 1, null);
                    }
                } else {
                    if (view5 != null) {
                        view = view8;
                        view2 = view7;
                        view3 = view6;
                        kw4.a.b(view5, 0.0f, 150L, null, 5, null);
                    } else {
                        view = view8;
                        view2 = view7;
                        view3 = view6;
                    }
                    if (weImageView != null) {
                        setVisible(weImageView);
                    }
                    if (view3 != null) {
                        kw4.a.c(view3, 50, 0L, null, 6, null);
                    }
                    if (view2 != null) {
                        kw4.a.c(view2, 50, 0L, null, 6, null);
                    }
                    if (view != null) {
                        kw4.a.c(view, 50, 0L, null, 6, null);
                    }
                }
                z2 z2Var = this.f179542o;
                if (z2Var != null) {
                    z2Var.f();
                }
            } else if (i16 == 2) {
                a3 a3Var4 = this.f179543p;
                if (a3Var4 != null) {
                    a3Var4.a();
                }
                if (!this.isShowKeyboard && (a3Var = this.f179543p) != null) {
                    a3Var.c();
                }
                a3 a3Var5 = this.f179543p;
                if (a3Var5 != null) {
                    a3Var5.onShow();
                }
                if (weImageView != null) {
                    weImageView.setIconColor(getContext().getResources().getColor(R.color.Brand_80));
                }
                if (view6 != null) {
                    kw4.a.b(view6, 0.0f, 100L, null, 5, null);
                }
                if (view4 != null) {
                    setVisible(view4);
                }
            } else if (i16 == 3 && i17 == 2) {
                if (weImageView != null) {
                    kw4.a.c(weImageView, 0, 150L, null, 5, null);
                }
                if (view7 != null) {
                    setVisible(view7);
                }
                ObjectAnimator bgAnimator2 = getBgAnimator();
                if (bgAnimator2 != null) {
                    bgAnimator2.start();
                }
                if (view8 != null) {
                    setVisible(view8);
                }
                if (view8 != null) {
                    kw4.a.b(view8, 0.0f, 150L, null, 5, null);
                }
            }
        } else {
            if (i17 == 1) {
                if (view5 != null) {
                    kw4.a.c(view5, 0, 150L, new f3(this), 1, null);
                }
            } else if (i17 < 2) {
                a3 a3Var6 = this.f179543p;
                if (a3Var6 != null) {
                    a3Var6.onHide();
                }
            } else if (view4 != null) {
                kw4.a.c(view4, 0, 150L, new g3(this), 1, null);
            }
            z2 z2Var2 = this.f179542o;
            if (z2Var2 != null) {
                z2Var2.f();
            }
        }
        if (i16 == 2) {
            z2 z2Var3 = this.f179542o;
            if (z2Var3 != null) {
                z2Var3.g(i17);
            }
            Context context = getContext();
            activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                activity.getWindow().addFlags(128);
                return;
            }
            return;
        }
        if (i17 == 3) {
            z2 z2Var4 = this.f179542o;
            if (z2Var4 != null) {
                z2Var4.a();
            }
            Context context2 = getContext();
            activity = context2 instanceof Activity ? (Activity) context2 : null;
            if (activity != null) {
                activity.getWindow().clearFlags(128);
            }
        }
    }

    public final ObjectAnimator getBgAnimator() {
        return (ObjectAnimator) ((oh5.n) this.bgAnimator).getValue();
    }

    public final int getCurV2TStatus() {
        return this.curV2TStatus;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        a3 a3Var;
        a3 a3Var2;
        boolean z17 = i16 > 0;
        this.isShowKeyboard = z17;
        if (z17) {
            if (this.curV2TStatus != 0 || (a3Var2 = this.f179543p) == null) {
                return;
            }
            a3Var2.b(1);
            return;
        }
        if (!(qy1.d.g().c(new RepairerConfigVoiceInputNewGuide()) >= 2) && this.curV2TStatus == 1 && (a3Var = this.f179543p) != null) {
            a3Var.b(0);
        }
        if (this.curV2TStatus >= 2) {
            z2 z2Var = this.f179542o;
            if (z2Var != null) {
                z2Var.e(52);
            }
            d(1);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i16) {
        super.onWindowVisibilityChanged(i16);
        com.tencent.mm.ui.tools.z3 z3Var = this.f179548u;
        if (i16 == 0) {
            if (z3Var != null) {
                z3Var.e();
                return;
            } else {
                kotlin.jvm.internal.o.o("keyboardHeightProvider");
                throw null;
            }
        }
        if (z3Var != null) {
            z3Var.d();
        } else {
            kotlin.jvm.internal.o.o("keyboardHeightProvider");
            throw null;
        }
    }

    public final void setCurV2TStatus(int i16) {
        this.curV2TStatus = i16;
    }

    public final void setOnSpeechInputListener(z2 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f179542o = listener;
    }

    public final void setOnSpeechInputShowListener(a3 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f179543p = listener;
    }

    public final void setShowKeyboard(boolean z16) {
        this.isShowKeyboard = z16;
    }
}
