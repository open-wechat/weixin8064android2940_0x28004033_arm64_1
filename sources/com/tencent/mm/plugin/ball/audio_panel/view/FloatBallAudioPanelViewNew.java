package com.tencent.mm.plugin.ball.audio_panel.view;

import ah0.v;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import bv4.n0;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.wj;
import di1.k1;
import di1.l1;
import di1.m1;
import gi1.b;
import java.util.Arrays;
import ji1.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import qa0.t;
import s74.m0;
import x74.l;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bB#\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\n\u0010\u000eJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/ball/audio_panel/view/FloatBallAudioPanelViewNew;", "Landroid/widget/FrameLayout;", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "setOnCoverClickListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-ball_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FloatBallAudioPanelViewNew extends FrameLayout {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f87628h = 0;

    /* renamed from: d, reason: collision with root package name */
    public b f87629d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f87630e;

    /* renamed from: f, reason: collision with root package name */
    public View.OnClickListener f87631f;

    /* renamed from: g, reason: collision with root package name */
    public String f87632g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloatBallAudioPanelViewNew(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final int a(boolean z16) {
        b bVar = this.f87629d;
        if (l.g(bVar != null ? bVar.f394660p : 0)) {
            return !oj.C() ? R.drawable.co7 : R.drawable.co6;
        }
        if (z16) {
            return ((m0) ((t) n0.c(t.class))).Ba();
        }
        return 0;
    }

    public final void b(b bVar) throws Resources.NotFoundException {
        if (bVar != null) {
            bVar.b();
        }
        b bVar2 = this.f87629d;
        boolean zB = (bVar == null || bVar2 == null) ? false : o.b(bVar.f394658n, bVar2.f394658n);
        this.f87629d = bVar;
        if (bVar == null) {
            ImageView imageView = this.f87630e;
            if (imageView != null) {
                imageView.setContentDescription(getResources().getString(R.string.f49077lg3));
            }
        } else if (l.g(bVar.f394660p)) {
            ImageView imageView2 = this.f87630e;
            if (imageView2 != null) {
                String string = getResources().getString(R.string.lfz);
                o.f(string, "getString(...)");
                Object[] objArr = new Object[1];
                String str = bVar.f394655h;
                if (str == null) {
                    str = "";
                }
                objArr[0] = str;
                String str2 = String.format(string, Arrays.copyOf(objArr, 1));
                o.f(str2, "format(...)");
                imageView2.setContentDescription(str2);
            }
        } else {
            ImageView imageView3 = this.f87630e;
            if (imageView3 != null) {
                String string2 = getResources().getString(R.string.f49078lg4);
                o.f(string2, "getString(...)");
                Object[] objArr2 = new Object[1];
                String str3 = bVar.f394655h;
                if (str3 == null) {
                    str3 = "";
                }
                objArr2[0] = str3;
                String str4 = String.format(string2, Arrays.copyOf(objArr2, 1));
                o.f(str4, "format(...)");
                imageView3.setContentDescription(str4);
            }
        }
        if (bVar != null) {
            String str5 = bVar.f394656i;
            boolean z16 = !zB;
            m2.j("MicroMsg.FloatBallAudioPanelView", "updateFloatBallCover resetCover: " + z16 + ", %s", str5);
            if (str5 == null || str5.length() == 0) {
                this.f87632g = "";
                m2.e("MicroMsg.FloatBallAudioPanelView", "onLoadCoverFailed", null);
                v.V(new l1(this));
            } else if (o.b(str5, this.f87632g)) {
                m2.s("MicroMsg.FloatBallAudioPanelView", "updateFloatBallCover the same ignore", null);
            } else {
                this.f87632g = str5;
                ((m0) ((t) n0.c(t.class))).Fa(str5, this.f87630e, a(z16), new m1(this));
            }
        }
    }

    public final void setOnCoverClickListener(View.OnClickListener onClickListener) {
        this.f87631f = onClickListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatBallAudioPanelViewNew(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f87632g = "";
        ImageView imageView = (ImageView) ad.b(getContext()).inflate(R.layout.f45250bo2, this).findViewById(R.id.g8k);
        this.f87630e = imageView;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = this.f87630e;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new k1(this));
        }
        int iA = e0.a(getResources().getDimensionPixelSize(R.dimen.f36546dr));
        ImageView imageView3 = this.f87630e;
        if (imageView3 != null) {
            ViewGroup.LayoutParams layoutParams = imageView3.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = iA;
                layoutParams.height = iA;
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    wj.d(this, e0.a(getResources().getDimensionPixelSize(R.dimen.f36519d0)));
                }
            } else {
                layoutParams = null;
            }
            imageView3.setLayoutParams(layoutParams);
        }
        ImageView imageView4 = this.f87630e;
        if (imageView4 != null) {
            imageView4.setImageResource(a(true));
        }
    }
}
