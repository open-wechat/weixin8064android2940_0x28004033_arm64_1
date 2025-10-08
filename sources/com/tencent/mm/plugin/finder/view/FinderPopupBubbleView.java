package com.tencent.mm.plugin.finder.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.yx;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import wq4.al2;
import wq4.dt5;
import wq4.hh2;
import wq4.nk2;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0004R>\u0006SB\u0019\b\u0016\u0012\u0006\u0010M\u001a\u00020L\u0012\u0006\u0010O\u001a\u00020N\u00a2\u0006\u0004\bP\u0010QJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016R#\u0010\u0011\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R#\u0010\u0014\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R#\u0010\u0019\u001a\n \f*\u0004\u0018\u00010\u00150\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0017\u0010\u0018R#\u0010\u001c\u001a\n \f*\u0004\u0018\u00010\u00150\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u000e\u001a\u0004\b\u001b\u0010\u0018R#\u0010!\u001a\n \f*\u0004\u0018\u00010\u001d0\u001d8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u000e\u001a\u0004\b\u001f\u0010 R\u001b\u0010%\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\"\u0010\u000e\u001a\u0004\b#\u0010$R\u001b\u0010(\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b&\u0010\u000e\u001a\u0004\b'\u0010$R\u001b\u0010+\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b)\u0010\u000e\u001a\u0004\b*\u0010$R\u001b\u0010.\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b,\u0010\u000e\u001a\u0004\b-\u0010$R\u001b\u00101\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b/\u0010\u000e\u001a\u0004\b0\u0010$R\u001b\u00104\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b2\u0010\u000e\u001a\u0004\b3\u0010$R\u001b\u00107\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b5\u0010\u000e\u001a\u0004\b6\u0010$R$\u0010=\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u00068\u0002@BX\u0082\u000e\u00a2\u0006\f\n\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010E\u001a\u0004\u0018\u00010>8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010K\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010$\"\u0004\bI\u0010J\u00a8\u0006T"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderPopupBubbleView;", "Landroid/widget/FrameLayout;", "", "visible", "Loh5/f0;", "setSubTitleAlpha", "Lcom/tencent/mm/plugin/finder/view/ne;", "getPopupMode", "", "visibility", "setVisibility", "Landroid/view/View;", "kotlin.jvm.PlatformType", "d", "Loh5/g;", "getTopPlaceHolder", "()Landroid/view/View;", "topPlaceHolder", "e", "getRightPlaceHolder", "rightPlaceHolder", "Landroid/widget/TextView;", "f", "getTitle", "()Landroid/widget/TextView;", FFmpegMetadataRetriever.METADATA_KEY_TITLE, "g", "getSubTitle", "subTitle", "Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "h", "getIcon", "()Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "icon", "i", "getTopPlaceHolderHeight", "()I", "topPlaceHolderHeight", "m", "getRightPlaceHolderWidth", "rightPlaceHolderWidth", "n", "getIconSize", "iconSize", "o", "getSubTitleWidht", "subTitleWidht", "p", "getSubTitleHeight", "subTitleHeight", "s", "getSubTitleMarginTop", "subTitleMarginTop", "t", "getSubTitleMarginBottom", "subTitleMarginBottom", "value", "y", "Lcom/tencent/mm/plugin/finder/view/ne;", "setCurPopupMode", "(Lcom/tencent/mm/plugin/finder/view/ne;)V", "curPopupMode", "Lcom/tencent/mm/plugin/finder/view/me;", "z", "Lcom/tencent/mm/plugin/finder/view/me;", "getVisiblilityListener", "()Lcom/tencent/mm/plugin/finder/view/me;", "setVisiblilityListener", "(Lcom/tencent/mm/plugin/finder/view/me;)V", "visiblilityListener", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "I", "getAnimInYDistance", "setAnimInYDistance", "(I)V", "animInYDistance", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "com/tencent/mm/plugin/finder/view/le", "com/tencent/mm/plugin/finder/view/oe", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderPopupBubbleView extends FrameLayout {
    public static final le B = new le(null);

    /* renamed from: A, reason: from kotlin metadata */
    public int animInYDistance;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final oh5.g topPlaceHolder;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final oh5.g rightPlaceHolder;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final oh5.g title;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final oh5.g subTitle;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final oh5.g icon;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final oh5.g topPlaceHolderHeight;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final oh5.g rightPlaceHolderWidth;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public final oh5.g iconSize;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public final oh5.g subTitleWidht;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public final oh5.g subTitleHeight;

    /* renamed from: q, reason: collision with root package name */
    public int f123534q;

    /* renamed from: r, reason: collision with root package name */
    public int f123535r;

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public final oh5.g subTitleMarginTop;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public final oh5.g subTitleMarginBottom;

    /* renamed from: u, reason: collision with root package name */
    public hh2 f123538u;

    /* renamed from: v, reason: collision with root package name */
    public kotlinx.coroutines.q2 f123539v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f123540w;

    /* renamed from: x, reason: collision with root package name */
    public WeakReference f123541x;

    /* renamed from: y, reason: collision with root package name and from kotlin metadata */
    public ne curPopupMode;

    /* renamed from: z, reason: collision with root package name and from kotlin metadata */
    public me visiblilityListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderPopupBubbleView(Context context) {
        int i16;
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.topPlaceHolder = oh5.h.a(new cf(this));
        this.rightPlaceHolder = oh5.h.a(new te(this));
        this.title = oh5.h.a(new bf(this));
        this.subTitle = oh5.h.a(new we(this));
        this.icon = oh5.h.a(new re(this));
        this.topPlaceHolderHeight = oh5.h.a(new df(this));
        this.rightPlaceHolderWidth = oh5.h.a(new ue(this));
        this.iconSize = oh5.h.a(new se(this));
        this.subTitleWidht = oh5.h.a(new af(this));
        this.subTitleHeight = oh5.h.a(new xe(this));
        this.subTitleMarginTop = oh5.h.a(new ze(this));
        this.subTitleMarginBottom = oh5.h.a(new ye(this));
        this.curPopupMode = ne.f124674d;
        boolean z16 = true;
        LayoutInflater.from(getContext()).inflate(R.layout.du5, (ViewGroup) this, true);
        setVisibility(8);
        TextView subTitle = getSubTitle();
        com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        System.nanoTime();
        if (!com.tencent.mm.ui.oj.y() && !com.tencent.mm.ui.oj.Q() && !com.tencent.mm.ui.oj.A()) {
            z16 = false;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i17 = pgVarA.f196354a;
        if (!z16 && i17 > (i16 = pgVarA.f196355b)) {
            i17 = i16;
        }
        subTitle.setWidth(i17 - getContext().getResources().getDimensionPixelOffset(R.dimen.f36481c1));
        TextView subTitle2 = getSubTitle();
        kotlin.jvm.internal.o.f(subTitle2, "<get-subTitle>(...)");
        ah0.v.a(subTitle2, new ke(this));
    }

    public static final void a(FinderPopupBubbleView finderPopupBubbleView, hh2 hh2Var) {
        String str;
        View viewFindViewById;
        String str2;
        String str3;
        String str4;
        String str5;
        TextView title = finderPopupBubbleView.getTitle();
        String str6 = "";
        if (title != null) {
            dt5 dt5Var = hh2Var.f400792d;
            if (dt5Var == null || (str5 = dt5Var.f397624d) == null) {
                str5 = "";
            }
            title.setText(str5);
        }
        TextView subTitle = finderPopupBubbleView.getSubTitle();
        if (subTitle != null) {
            dt5 dt5Var2 = hh2Var.f400792d;
            if (dt5Var2 == null || (str4 = dt5Var2.f397625e) == null) {
                str4 = "";
            }
            subTitle.setText(str4);
        }
        dt5 dt5Var3 = hh2Var.f400792d;
        String str7 = dt5Var3 != null ? dt5Var3.f397626f : null;
        boolean z16 = false;
        if (str7 == null || str7.length() == 0) {
            WeImageView icon = finderPopupBubbleView.getIcon();
            if (icon != null) {
                icon.setImageResource(R.raw.arrow_double_regular);
            }
            WeImageView icon2 = finderPopupBubbleView.getIcon();
            if (icon2 != null) {
                icon2.setIconColor(finderPopupBubbleView.getContext().getResources().getColor(R.color.adh));
            }
        } else {
            WeImageView icon3 = finderPopupBubbleView.getIcon();
            if (icon3 != null) {
                oe2.p1 p1Var = oe2.p1.f319052a;
                fj0.d dVarE = p1Var.e();
                dt5 dt5Var4 = hh2Var.f400792d;
                if (dt5Var4 != null && (str = dt5Var4.f397626f) != null) {
                    str6 = str;
                }
                dVarE.c(new oe2.z3(str6, f40.f119621e), icon3, p1Var.h(oe2.o1.f319035q));
            }
        }
        dt5 dt5Var5 = hh2Var.f400792d;
        oh5.l lVarR = (dt5Var5 == null || (str3 = dt5Var5.f397628h) == null) ? null : finderPopupBubbleView.r(str3);
        dt5 dt5Var6 = hh2Var.f400792d;
        oh5.l lVarR2 = (dt5Var6 == null || (str2 = dt5Var6.f397629i) == null) ? null : finderPopupBubbleView.r(str2);
        StringBuilder sb6 = new StringBuilder("applyShowInfo parse text_color=");
        dt5 dt5Var7 = hh2Var.f400792d;
        sb6.append(dt5Var7 != null ? dt5Var7.f397628h : null);
        sb6.append(" suc=");
        sb6.append(lVarR != null ? (Boolean) lVarR.f319907d : null);
        sb6.append(",bg_color=");
        dt5 dt5Var8 = hh2Var.f400792d;
        sb6.append(dt5Var8 != null ? dt5Var8.f397629i : null);
        sb6.append(" suc=");
        sb6.append(lVarR2 != null ? (Boolean) lVarR2.f319907d : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderPopupBubbleView", sb6.toString(), null);
        if (lVarR != null && ((Boolean) lVarR.f319907d).booleanValue()) {
            TextView title2 = finderPopupBubbleView.getTitle();
            if (title2 != null) {
                title2.setTextColor(((Number) lVarR.f319908e).intValue());
            }
            TextView subTitle2 = finderPopupBubbleView.getSubTitle();
            if (subTitle2 != null) {
                subTitle2.setTextColor(((Number) lVarR.f319908e).intValue());
            }
            WeImageView icon4 = finderPopupBubbleView.getIcon();
            if (icon4 != null) {
                icon4.setIconColor(((Number) lVarR.f319908e).intValue());
            }
        }
        if (lVarR2 != null && ((Boolean) lVarR2.f319907d).booleanValue()) {
            z16 = true;
        }
        if (!z16 || (viewFindViewById = finderPopupBubbleView.findViewById(R.id.roq)) == null) {
            return;
        }
        viewFindViewById.setBackgroundColor(((Number) lVarR2.f319908e).intValue());
    }

    public static final void b(FinderPopupBubbleView finderPopupBubbleView) {
        CharSequence text = finderPopupBubbleView.getSubTitle().getText();
        if (text == null || text.length() == 0) {
            finderPopupBubbleView.v();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WeImageView getIcon() {
        return (WeImageView) this.icon.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getIconSize() {
        return ((Number) this.iconSize.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getRightPlaceHolder() {
        return (View) this.rightPlaceHolder.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getRightPlaceHolderWidth() {
        return ((Number) this.rightPlaceHolderWidth.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getSubTitle() {
        return (TextView) this.subTitle.getValue();
    }

    private final int getSubTitleHeight() {
        return ((Number) this.subTitleHeight.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getSubTitleMarginBottom() {
        return ((Number) this.subTitleMarginBottom.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getSubTitleMarginTop() {
        return ((Number) this.subTitleMarginTop.getValue()).intValue();
    }

    private final int getSubTitleWidht() {
        return ((Number) this.subTitleWidht.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getTitle() {
        return (TextView) this.title.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getTopPlaceHolder() {
        return (View) this.topPlaceHolder.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getTopPlaceHolderHeight() {
        return ((Number) this.topPlaceHolderHeight.getValue()).intValue();
    }

    public static final void m(FinderPopupBubbleView finderPopupBubbleView, String str, com.tencent.mm.plugin.finder.extension.reddot.ra raVar, hh2 hh2Var, al2 al2Var) {
        dt5 dt5Var;
        String str2;
        dt5 dt5Var2;
        String str3;
        String string;
        String string2;
        dt5 dt5Var3;
        dt5 dt5Var4;
        FinderItem feedObject;
        FinderObject feedObject2;
        FinderContact contact;
        FinderItem feedObject3;
        FinderObject feedObject4;
        yx yxVar;
        nk2 nk2Var;
        finderPopupBubbleView.getClass();
        long j16 = (raVar == null || (nk2Var = raVar.N) == null) ? 0L : nk2Var.getLong(3);
        String username = null;
        String str4 = raVar != null ? raVar.field_tipsId : null;
        if (str4 == null) {
            str4 = "";
        }
        String str5 = raVar != null ? raVar.field_tips_uuid : null;
        if (str5 == null) {
            str5 = "";
        }
        WeakReference weakReference = finderPopupBubbleView.f123541x;
        sf2.j5 j5VarG0 = (weakReference == null || (yxVar = (yx) weakReference.get()) == null) ? null : yxVar.G0();
        BaseFinderFeed baseFinderFeed = j5VarG0 instanceof BaseFinderFeed ? (BaseFinderFeed) j5VarG0 : null;
        if (baseFinderFeed == null) {
            StringBuilder sb6 = new StringBuilder("reportExpose weakPresenter is null=(");
            sb6.append(finderPopupBubbleView.f123541x == null);
            sb6.append(',');
            WeakReference weakReference2 = finderPopupBubbleView.f123541x;
            sb6.append((weakReference2 != null ? (yx) weakReference2.get() : null) == null);
            sb6.append(')');
            com.tencent.mm.sdk.platformtools.m2.e("FinderPopupBubbleView", sb6.toString(), null);
        }
        String sessionBuffer = (baseFinderFeed == null || (feedObject3 = baseFinderFeed.getFeedObject()) == null || (feedObject4 = feedObject3.getFeedObject()) == null) ? null : feedObject4.getSessionBuffer();
        if (baseFinderFeed != null && (feedObject = baseFinderFeed.getFeedObject()) != null && (feedObject2 = feedObject.getFeedObject()) != null && (contact = feedObject2.getContact()) != null) {
            username = contact.getUsername();
        }
        if (!kotlin.jvm.internal.o.b(str, "timeline_notice_normal") ? (dt5Var = hh2Var.f400793e) == null || (str2 = dt5Var.f397624d) == null : (dt5Var4 = hh2Var.f400792d) == null || (str2 = dt5Var4.f397624d) == null) {
            str2 = "";
        }
        if (!kotlin.jvm.internal.o.b(str, "timeline_notice_normal") ? (dt5Var2 = hh2Var.f400793e) == null || (str3 = dt5Var2.f397625e) == null : (dt5Var3 = hh2Var.f400792d) == null || (str3 = dt5Var3.f397625e) == null) {
            str3 = "";
        }
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[12];
        lVarArr[0] = new oh5.l("view_id", str);
        if (al2Var == null || (string = al2Var.getString(2)) == null) {
            string = "";
        }
        lVarArr[1] = new oh5.l("finder_tab_context_id", string);
        if (al2Var == null || (string2 = al2Var.getString(1)) == null) {
            string2 = "";
        }
        lVarArr[2] = new oh5.l("finder_context_id", string2);
        lVarArr[3] = new oh5.l("comment_scene", al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : "");
        lVarArr[4] = new oh5.l("feed_id", ah0.v.t(baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L));
        if (sessionBuffer == null) {
            sessionBuffer = "";
        }
        lVarArr[5] = new oh5.l("session_buffer", sessionBuffer);
        lVarArr[6] = new oh5.l("finder_username", username == null ? "" : username);
        lVarArr[7] = new oh5.l("notice_feedid", ah0.v.t(j16));
        lVarArr[8] = new oh5.l("notice_title", str2);
        lVarArr[9] = new oh5.l("notice_subtitle", str3);
        lVarArr[10] = new oh5.l("notice_tipsid", str4);
        lVarArr[11] = new oh5.l("notice_tipsuuid", str5);
        ((kq1.a) vVar).Qb("view_exp", null, ph5.c1.j(lVarArr), 1, true);
    }

    public static final void n(FinderPopupBubbleView finderPopupBubbleView) {
        finderPopupBubbleView.getTopPlaceHolder().getLayoutParams().height = finderPopupBubbleView.getTopPlaceHolderHeight();
        finderPopupBubbleView.getRightPlaceHolder().getLayoutParams().width = finderPopupBubbleView.getRightPlaceHolderWidth();
        finderPopupBubbleView.getIcon().getLayoutParams().width = finderPopupBubbleView.getIconSize();
        finderPopupBubbleView.getIcon().getLayoutParams().height = finderPopupBubbleView.getIconSize();
        ViewGroup.LayoutParams layoutParams = finderPopupBubbleView.getSubTitle().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.width = finderPopupBubbleView.getSubTitleWidht();
        marginLayoutParams.height = finderPopupBubbleView.getSubTitleHeight();
        marginLayoutParams.topMargin = finderPopupBubbleView.getSubTitleMarginTop();
        marginLayoutParams.bottomMargin = finderPopupBubbleView.getSubTitleMarginBottom();
    }

    public static final Object q(FinderPopupBubbleView finderPopupBubbleView, Continuation continuation) {
        String str;
        dt5 dt5Var;
        finderPopupBubbleView.getClass();
        boolean z16 = true;
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        us4.n nVar = new us4.n(rVar);
        CharSequence text = finderPopupBubbleView.getSubTitle().getText();
        if (text != null && text.length() != 0) {
            z16 = false;
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (z16) {
            TextView title = finderPopupBubbleView.getTitle();
            hh2 hh2Var = finderPopupBubbleView.f123538u;
            if (hh2Var == null || (dt5Var = hh2Var.f400793e) == null || (str = dt5Var.f397624d) == null) {
                str = "";
            }
            title.setText(str);
            nVar.a(f0Var);
        } else {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new ef(finderPopupBubbleView));
            valueAnimatorOfFloat.addListener(new ff(finderPopupBubbleView, nVar));
            valueAnimatorOfFloat.start();
            rVar.l(new gf(nVar));
        }
        Object objI = rVar.i();
        return objI == uh5.a.f373049d ? objI : f0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCurPopupMode(ne neVar) {
        if (this.curPopupMode != neVar) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderPopupBubbleView", "curPopupMode from " + this.curPopupMode + " to " + neVar, null);
        }
        this.curPopupMode = neVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSubTitleAlpha(boolean z16) {
        getSubTitle().setAlpha(z16 ? 1.0f : 0.0f);
    }

    public final int getAnimInYDistance() {
        return this.animInYDistance;
    }

    /* renamed from: getPopupMode, reason: from getter */
    public final ne getCurPopupMode() {
        return this.curPopupMode;
    }

    public final me getVisiblilityListener() {
        return this.visiblilityListener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.tencent.mm.sdk.platformtools.m2.j("FinderPopupBubbleView", "onAttachedToWindow!", null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        com.tencent.mm.plugin.finder.convert.ff ffVar;
        com.tencent.mm.plugin.finder.convert.pf pfVar;
        FinderPopupBubbleView finderPopupBubbleView;
        super.onDetachedFromWindow();
        kotlinx.coroutines.q2 q2Var = this.f123539v;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f123539v = null;
        if (getVisibility() == 0) {
            setVisibility(8);
            me meVar = this.visiblilityListener;
            if (meVar != null && (finderPopupBubbleView = (pfVar = (ffVar = (com.tencent.mm.plugin.finder.convert.ff) meVar).f97779b).f98568t) != null) {
                yx yxVar = pfVar.f98556e;
                MMActivity context = yxVar.f105314g;
                kotlin.jvm.internal.o.g(context, "context");
                jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
                finderPopupBubbleView.u("detachFromWindow", jzVar != null ? jzVar.K3(yxVar.f105321p) : null, ffVar.f97780c, yxVar.G0(), ffVar.f97778a.f355683h.f355517c);
            }
        }
        setCurPopupMode(ne.f124674d);
        com.tencent.mm.sdk.platformtools.m2.j("FinderPopupBubbleView", "onDetachedFromWindow!", null);
    }

    public final oh5.l r(String str) {
        boolean z16 = true;
        int iArgb = 0;
        if (str.length() == 0) {
            z16 = false;
        } else {
            if (!wk5.i0.w(str, "#", false)) {
                str = "#".concat(str);
            }
            try {
                int color = Color.parseColor(str);
                iArgb = Color.argb(Color.blue(color), Color.alpha(color), Color.red(color), Color.green(color));
            } catch (IllegalArgumentException unused) {
            }
        }
        return new oh5.l(Boolean.valueOf(z16), Integer.valueOf(iArgb));
    }

    public final void s() {
        kotlinx.coroutines.q2 q2Var = this.f123539v;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f123539v = null;
        setVisibility(8);
        com.tencent.mm.sdk.platformtools.m2.j("FinderPopupBubbleView", "hide!", null);
        setCurPopupMode(ne.f124674d);
    }

    public final void setAnimInYDistance(int i16) {
        this.animInYDistance = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setVisibility(int r13) {
        /*
            r12 = this;
            super.setVisibility(r13)
            boolean r0 = r12.f123540w
            r1 = 1
            r2 = 0
            if (r13 != 0) goto Lb
            r13 = r1
            goto Lc
        Lb:
            r13 = r2
        Lc:
            r12.f123540w = r13
            r3 = 0
            if (r13 != 0) goto L14
            r12.removeCallbacks(r3)
        L14:
            boolean r13 = r12.f123540w
            if (r13 == r0) goto L9b
            com.tencent.mm.plugin.finder.view.me r0 = r12.visiblilityListener
            if (r0 == 0) goto L9b
            com.tencent.mm.plugin.finder.convert.ff r0 = (com.tencent.mm.plugin.finder.convert.ff) r0
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "onVisibilityChange isShow="
            r4.<init>(r5)
            r4.append(r13)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "FinderPopupBubbleView"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r4, r3)
            com.tencent.mm.plugin.finder.convert.pf r4 = r0.f97779b
            if (r13 != 0) goto L8b
            sf2.y1 r5 = r0.f97778a
            sf2.p4 r6 = r5.f355683h
            wq4.al2 r6 = r6.f355518d
            if (r6 == 0) goto L54
            r7 = 14
            int r7 = r6.getInteger(r7)
            com.tencent.mm.plugin.finder.feed.yx r8 = r4.f98556e
            int r8 = r8.f105321p
            if (r7 != r8) goto L4a
            goto L4b
        L4a:
            r1 = r2
        L4b:
            if (r1 == 0) goto L4e
            goto L4f
        L4e:
            r6 = r3
        L4f:
            if (r6 != 0) goto L52
            goto L54
        L52:
            r8 = r6
            goto L76
        L54:
            com.tencent.mm.plugin.finder.feed.yx r1 = r4.f98556e
            com.tencent.mm.ui.MMActivity r1 = r1.f105314g
            java.lang.String r2 = "context"
            kotlin.jvm.internal.o.g(r1, r2)
            d05.z r2 = d05.z.f207384a
            d05.v r1 = r2.a(r1)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.jz> r2 = com.tencent.mm.plugin.finder.viewmodel.component.jz.class
            androidx.lifecycle.c1 r1 = r1.a(r2)
            com.tencent.mm.plugin.finder.viewmodel.component.jz r1 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) r1
            if (r1 == 0) goto L75
            com.tencent.mm.plugin.finder.feed.yx r2 = r4.f98556e
            int r2 = r2.f105321p
            wq4.al2 r3 = r1.K3(r2)
        L75:
            r8 = r3
        L76:
            com.tencent.mm.plugin.finder.view.FinderPopupBubbleView r6 = r4.f98568t
            if (r6 == 0) goto L8b
            java.lang.String r7 = "hide"
            com.tencent.mm.plugin.finder.extension.reddot.ra r9 = r0.f97780c
            com.tencent.mm.plugin.finder.feed.yx r1 = r4.f98556e
            sf2.j5 r10 = r1.G0()
            sf2.p4 r1 = r5.f355683h
            com.tencent.mm.plugin.finder.view.oe r11 = r1.f355517c
            r6.u(r7, r8, r9, r10, r11)
        L8b:
            com.tencent.mm.plugin.finder.view.FinderPopupBubbleView r1 = r4.f98568t
            if (r1 == 0) goto L9b
            com.tencent.mm.plugin.finder.convert.ef r2 = new com.tencent.mm.plugin.finder.convert.ef
            com.tencent.mm.plugin.finder.view.FinderPopupBubbleView r3 = r0.f97781d
            c75.s0 r0 = r0.f97782e
            r2.<init>(r13, r3, r4, r0)
            r1.post(r2)
        L9b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.FinderPopupBubbleView.setVisibility(int):void");
    }

    public final void setVisiblilityListener(me meVar) {
        this.visiblilityListener = meVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t(wq4.al2 r23, com.tencent.mm.plugin.finder.extension.reddot.ra r24, sf2.j5 r25) {
        /*
            Method dump skipped, instructions count: 457
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.FinderPopupBubbleView.t(wq4.al2, com.tencent.mm.plugin.finder.extension.reddot.ra, sf2.j5):void");
    }

    public final void u(String source, al2 al2Var, com.tencent.mm.plugin.finder.extension.reddot.ra raVar, sf2.j5 j5Var, oe reason) {
        String str;
        String string;
        String str2;
        dt5 dt5Var;
        String str3;
        dt5 dt5Var2;
        String str4;
        dt5 dt5Var3;
        dt5 dt5Var4;
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(reason, "reason");
        int iOrdinal = this.curPopupMode.ordinal();
        String string2 = null;
        if (iOrdinal == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderPopupBubbleView", source + " reportUnexpose fail,PopupMode=" + this.curPopupMode, null);
            return;
        }
        str = "";
        if (iOrdinal == 1) {
            hh2 hh2Var = this.f123538u;
            if (hh2Var == null || (dt5Var2 = hh2Var.f400792d) == null || (string = dt5Var2.f397624d) == null) {
                CharSequence text = getTitle().getText();
                string = text != null ? text.toString() : null;
            }
            if (string == null) {
                string = "";
            }
            hh2 hh2Var2 = this.f123538u;
            if (hh2Var2 == null || (dt5Var = hh2Var2.f400792d) == null || (str3 = dt5Var.f397625e) == null) {
                CharSequence text2 = getSubTitle().getText();
                if (text2 != null) {
                    string2 = text2.toString();
                }
            } else {
                string2 = str3;
            }
            str = string2 != null ? string2 : "";
            str2 = "timeline_notice_normal";
        } else {
            if (iOrdinal != 2) {
                str2 = "";
                str4 = str2;
                B.a(source, str2, str4, str, al2Var, raVar, j5Var, reason);
            }
            hh2 hh2Var3 = this.f123538u;
            if (hh2Var3 == null || (dt5Var4 = hh2Var3.f400793e) == null || (string = dt5Var4.f397624d) == null) {
                CharSequence text3 = getTitle().getText();
                string = text3 != null ? text3.toString() : null;
            }
            if (string == null) {
                string = "";
            }
            hh2 hh2Var4 = this.f123538u;
            if (hh2Var4 != null && (dt5Var3 = hh2Var4.f400793e) != null) {
                string2 = dt5Var3.f397625e;
            }
            str = string2 != null ? string2 : "";
            str2 = "timeline_notice_narrow";
        }
        str4 = string;
        B.a(source, str2, str4, str, al2Var, raVar, j5Var, reason);
    }

    public final void v() {
        getTopPlaceHolder().getLayoutParams().height = 1;
        getRightPlaceHolder().getLayoutParams().width = 1;
        getIcon().getLayoutParams().width = (int) (getIconSize() * 0.67f);
        getIcon().getLayoutParams().height = (int) (getIconSize() * 0.67f);
        ViewGroup.LayoutParams layoutParams = getSubTitle().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.width = 0;
        marginLayoutParams.height = 0;
        marginLayoutParams.topMargin = 0;
        marginLayoutParams.bottomMargin = 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderPopupBubbleView(Context context, AttributeSet attributeSet) {
        int i16;
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attributeSet, "attributeSet");
        this.topPlaceHolder = oh5.h.a(new cf(this));
        this.rightPlaceHolder = oh5.h.a(new te(this));
        this.title = oh5.h.a(new bf(this));
        this.subTitle = oh5.h.a(new we(this));
        this.icon = oh5.h.a(new re(this));
        this.topPlaceHolderHeight = oh5.h.a(new df(this));
        this.rightPlaceHolderWidth = oh5.h.a(new ue(this));
        this.iconSize = oh5.h.a(new se(this));
        this.subTitleWidht = oh5.h.a(new af(this));
        this.subTitleHeight = oh5.h.a(new xe(this));
        this.subTitleMarginTop = oh5.h.a(new ze(this));
        this.subTitleMarginBottom = oh5.h.a(new ye(this));
        this.curPopupMode = ne.f124674d;
        boolean z16 = true;
        LayoutInflater.from(getContext()).inflate(R.layout.du5, (ViewGroup) this, true);
        setVisibility(8);
        TextView subTitle = getSubTitle();
        com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        System.nanoTime();
        if (!com.tencent.mm.ui.oj.y() && !com.tencent.mm.ui.oj.Q() && !com.tencent.mm.ui.oj.A()) {
            z16 = false;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i17 = pgVarA.f196354a;
        if (!z16 && i17 > (i16 = pgVarA.f196355b)) {
            i17 = i16;
        }
        subTitle.setWidth(i17 - getContext().getResources().getDimensionPixelOffset(R.dimen.f36481c1));
        TextView subTitle2 = getSubTitle();
        kotlin.jvm.internal.o.f(subTitle2, "<get-subTitle>(...)");
        ah0.v.a(subTitle2, new ke(this));
    }
}
