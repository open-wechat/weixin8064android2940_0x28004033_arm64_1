package com.tencent.mm.plugin.finder.nearby.ui.special.view;

import ah0.v;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import fi2.k;
import fi2.p;
import fi2.q;
import fi2.r;
import fi2.s;
import fi2.u;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import oh5.g;
import oh5.h;
import oh5.n;
import w90.e;
import wq4.nw4;
import x90.x;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u00a2\u0006\u0004\b!\u0010\"B#\b\u0016\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\u0006\u0010$\u001a\u00020#\u00a2\u0006\u0004\b!\u0010%R#\u0010\t\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00038BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR#\u0010\f\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00038BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR#\u0010\u0011\u001a\n \u0004*\u0004\u0018\u00010\r0\r8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\u0010R#\u0010\u0014\u001a\n \u0004*\u0004\u0018\u00010\r0\r8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0013\u0010\u0010R#\u0010\u0019\u001a\n \u0004*\u0004\u0018\u00010\u00150\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0017\u0010\u0018R#\u0010\u001c\u001a\n \u0004*\u0004\u0018\u00010\u00150\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u001b\u0010\u0018\u00a8\u0006&"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/ui/special/view/PlayTogetherActiveMsgLayout;", "Landroid/widget/FrameLayout;", "Lfi2/k;", "Landroid/view/View;", "kotlin.jvm.PlatformType", "h", "Loh5/g;", "getLayoutLine1", "()Landroid/view/View;", "layoutLine1", "i", "getLayoutLine2", "layoutLine2", "Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "m", "getActiveMsgIcon1", "()Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "activeMsgIcon1", "n", "getActiveMsgIcon2", "activeMsgIcon2", "Landroid/widget/TextView;", "o", "getActiveMsgText1", "()Landroid/widget/TextView;", "activeMsgText1", "p", "getActiveMsgText2", "activeMsgText2", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class PlayTogetherActiveMsgLayout extends FrameLayout implements k {

    /* renamed from: d, reason: collision with root package name */
    public q2 f115194d;

    /* renamed from: e, reason: collision with root package name */
    public long f115195e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f115196f;

    /* renamed from: g, reason: collision with root package name */
    public x0 f115197g;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final g layoutLine1;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final g layoutLine2;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final g activeMsgIcon1;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public final g activeMsgIcon2;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public final g activeMsgText1;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public final g activeMsgText2;

    /* renamed from: q, reason: collision with root package name */
    public int f115204q;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlayTogetherActiveMsgLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WeImageView getActiveMsgIcon1() {
        return (WeImageView) ((n) this.activeMsgIcon1).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WeImageView getActiveMsgIcon2() {
        return (WeImageView) ((n) this.activeMsgIcon2).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getActiveMsgText1() {
        return (TextView) ((n) this.activeMsgText1).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getActiveMsgText2() {
        return (TextView) ((n) this.activeMsgText2).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getLayoutLine1() {
        return (View) ((n) this.layoutLine1).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getLayoutLine2() {
        return (View) ((n) this.layoutLine2).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x014b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(c75.s0 r24, java.util.List r25) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.ui.special.view.PlayTogetherActiveMsgLayout.g(c75.s0, java.util.List):void");
    }

    public final void h(WeImageView weImageView, TextView textView, nw4 nw4Var) {
        int i16;
        switch (nw4Var.getInteger(0)) {
            case 1:
                i16 = R.raw.icons_filled_me;
                break;
            case 2:
                i16 = R.raw.bubble_filled;
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                i16 = R.raw.icons_filled_annocement;
                break;
            default:
                i16 = 0;
                break;
        }
        if (i16 != 0) {
            if (weImageView != null) {
                weImageView.setVisibility(0);
            }
            if (weImageView != null) {
                weImageView.setImageResource(i16);
            }
        } else if (weImageView != null) {
            weImageView.setVisibility(8);
        }
        if (textView != null) {
            x xVar = (x) n0.c(x.class);
            Context context = a3.f181960a;
            String string = nw4Var.getString(1);
            if (string == null) {
                string = "";
            }
            ((e) xVar).getClass();
            textView.setText(a0.i(context, string));
        }
    }

    public void i() {
        m2.j("PlayTogetherActiveMsgLayout", "unFocus: activeMsgSize=" + this.f115196f.size() + ", itemId=" + v.t(this.f115195e) + ", loopJob=" + this.f115194d, null);
        q2 q2Var = this.f115194d;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f115194d = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayTogetherActiveMsgLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f115196f = new ArrayList();
        this.layoutLine1 = h.a(new u(this));
        this.layoutLine2 = h.a(new fi2.v(this));
        this.activeMsgIcon1 = h.a(new p(this));
        this.activeMsgIcon2 = h.a(new q(this));
        this.activeMsgText1 = h.a(new r(this));
        this.activeMsgText2 = h.a(new s(this));
    }
}
