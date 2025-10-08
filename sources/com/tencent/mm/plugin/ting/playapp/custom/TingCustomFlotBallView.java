package com.tencent.mm.plugin.ting.playapp.custom;

import ah0.v;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import java.util.Arrays;
import ji1.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import n84.i;
import n84.j;
import n84.k;
import n84.l;
import oh5.g;
import oh5.h;
import oh5.n;
import q74.a;
import q74.b;
import qa0.t;
import s74.m0;
import vt.p0;
import wt.k0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b\u0011\u0010\u0012B#\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0007\u00a2\u0006\u0004\b\u0011\u0010\u0014J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016R\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/mm/plugin/ting/playapp/custom/TingCustomFlotBallView;", "Landroid/widget/FrameLayout;", "Lq74/a;", "Landroid/view/View$OnClickListener;", "clickListener", "Loh5/f0;", "setOnCoverClickListener", "", "h", "Loh5/g;", "getWaveSize", "()I", "waveSize", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-ting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class TingCustomFlotBallView extends FrameLayout implements a {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f164750i = 0;

    /* renamed from: d, reason: collision with root package name */
    public MMRoundCornerImageView f164751d;

    /* renamed from: e, reason: collision with root package name */
    public View.OnClickListener f164752e;

    /* renamed from: f, reason: collision with root package name */
    public b f164753f;

    /* renamed from: g, reason: collision with root package name */
    public String f164754g;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final g waveSize;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TingCustomFlotBallView(Context context) {
        this(context, null);
        o.g(context, "context");
    }

    private final int getWaveSize() {
        return ((Number) ((n) this.waveSize).getValue()).intValue();
    }

    @Override // q74.a
    public void a(b bVar) throws Resources.NotFoundException {
        String str;
        b bVar2 = this.f164753f;
        boolean zA = bVar2 != null ? bVar2.a(bVar) : false;
        this.f164753f = bVar;
        String str2 = bVar != null ? bVar.f333585d : null;
        boolean z16 = true;
        if (str2 == null || str2.length() == 0) {
            MMRoundCornerImageView mMRoundCornerImageView = this.f164751d;
            if (mMRoundCornerImageView != null) {
                mMRoundCornerImageView.setContentDescription(getResources().getString(R.string.n2d));
            }
        } else {
            MMRoundCornerImageView mMRoundCornerImageView2 = this.f164751d;
            if (mMRoundCornerImageView2 != null) {
                String string = getResources().getString(R.string.lfz);
                o.f(string, "getString(...)");
                Object[] objArr = new Object[1];
                if (bVar == null || (str = bVar.f333585d) == null) {
                    str = "";
                }
                objArr[0] = str;
                String str3 = String.format(string, Arrays.copyOf(objArr, 1));
                o.f(str3, "format(...)");
                mMRoundCornerImageView2.setContentDescription(str3);
            }
        }
        b bVar3 = this.f164753f;
        if (bVar3 != null) {
            String str4 = bVar3.f333586e;
            boolean z17 = !zA;
            m2.j("MicroMsg.TingRadioChannelFloatBallView", "updateFloatBallCover resetCover: " + z17 + ", %s", str4);
            if (str4 != null && str4.length() != 0) {
                z16 = false;
            }
            if (z16) {
                this.f164754g = "";
                m2.e("MicroMsg.TingRadioChannelFloatBallView", "onLoadCoverFailed", null);
                v.V(new j(this));
            } else {
                if (o.b(str4, this.f164754g)) {
                    m2.s("MicroMsg.TingRadioChannelFloatBallView", "updateFloatBallCover the same ignore", null);
                    return;
                }
                this.f164754g = str4;
                ((m0) ((t) n0.c(t.class))).Fa(str4, this.f164751d, z17 ? ((m0) ((t) n0.c(t.class))).ya() : 0, new k(this));
            }
        }
    }

    @Override // q74.a
    public void setOnCoverClickListener(View.OnClickListener onClickListener) {
        this.f164752e = onClickListener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TingCustomFlotBallView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TingCustomFlotBallView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f164754g = "";
        this.waveSize = h.a(new l(this));
        MMRoundCornerImageView mMRoundCornerImageView = (MMRoundCornerImageView) ad.b(getContext()).inflate(R.layout.dxb, this).findViewById(R.id.s1m);
        this.f164751d = mMRoundCornerImageView;
        if (mMRoundCornerImageView != null) {
            mMRoundCornerImageView.setVisibility(0);
        }
        MMRoundCornerImageView mMRoundCornerImageView2 = this.f164751d;
        if (mMRoundCornerImageView2 != null) {
            mMRoundCornerImageView2.setOnClickListener(new i(this));
        }
        k0 k0Var = (k0) n0.c(k0.class);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.f36546dr);
        ((p0) k0Var).getClass();
        int iA = e0.a(dimensionPixelSize);
        MMRoundCornerImageView mMRoundCornerImageView3 = this.f164751d;
        Integer num = 0;
        if (mMRoundCornerImageView3 == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = mMRoundCornerImageView3.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = iA;
            layoutParams.height = iA;
            if (num != null && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                int iIntValue = num.intValue();
                ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(iIntValue, iIntValue, iIntValue, iIntValue);
            }
        } else {
            layoutParams = null;
        }
        mMRoundCornerImageView3.setLayoutParams(layoutParams);
    }
}
