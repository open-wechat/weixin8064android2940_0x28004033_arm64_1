package com.tencent.mm.plugin.finder.thanksbutton;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import bv4.n0;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.h2;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.FinderCollapsibleTextView;
import com.tencent.mm.plugin.finder.view.i3;
import com.tencent.mm.plugin.finder.viewmodel.component.dr;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.vj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import d05.z;
import g32.j3;
import g32.y6;
import gl.dd;
import hl2.j;
import hl2.k;
import hl2.l;
import hl2.m;
import hl2.n;
import hl2.p;
import hl2.s;
import hl2.t;
import is4.a;
import j42.a1;
import jm2.a2;
import jm2.d1;
import jm2.d2;
import jm2.i0;
import jm2.p0;
import jm2.q0;
import jm2.s0;
import k00.f;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l00.e;
import oh5.f0;
import oh5.g;
import oh5.h;
import org.chromium.base.BaseSwitches;
import org.libpag.PAGFile;
import org.libpag.PAGText;
import org.libpag.PAGView;
import q52.i;
import sf2.e1;
import wq4.al2;
import wq4.df2;
import wq4.xm2;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u00101\u001a\u000200\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000102\u0012\b\b\u0002\u00104\u001a\u00020\u0003\u00a2\u0006\u0004\b5\u00106J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002R$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001c8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020!8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\"\u0010\u0013\u001a\u0004\b#\u0010$R\u001b\u0010(\u001a\u00020!8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b&\u0010\u0013\u001a\u0004\b'\u0010$R$\u0010/\u001a\u00020)2\u0006\u0010*\u001a\u00020)8\u0002@BX\u0082\u000e\u00a2\u0006\f\n\u0004\b+\u0010,\"\u0004\b-\u0010.\u00a8\u00067"}, d2 = {"Lcom/tencent/mm/plugin/finder/thanksbutton/FinderThanksButton;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lhl2/t;", "", "getThankIconColor", "getThankIconImage", "", "getThankTextString", "getThankTextColor", "Lhl2/p;", BaseSwitches.V, "Lhl2/p;", "getListener", "()Lhl2/p;", "setListener", "(Lhl2/p;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/widget/LinearLayout;", "w", "Loh5/g;", "getThankBtn", "()Landroid/widget/LinearLayout;", "thankBtn", "Landroid/widget/TextView;", "x", "getThankTextView", "()Landroid/widget/TextView;", "thankTextView", "Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "y", "getThankStaticIcon", "()Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "thankStaticIcon", "Lorg/libpag/PAGView;", "z", "getNormalThankPag", "()Lorg/libpag/PAGView;", "normalThankPag", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getBigThankPag", "bigThankPag", "Lhl2/s;", "value", "D", "Lhl2/s;", "setViewModel", "(Lhl2/s;)V", "viewModel", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderThanksButton extends ConstraintLayout implements t {

    /* renamed from: A, reason: from kotlin metadata */
    public final g bigThankPag;
    public n B;
    public boolean C;

    /* renamed from: D, reason: from kotlin metadata */
    public s viewModel;

    /* renamed from: v, reason: collision with root package name and from kotlin metadata */
    public p listener;

    /* renamed from: w, reason: collision with root package name and from kotlin metadata */
    public final g thankBtn;

    /* renamed from: x, reason: collision with root package name and from kotlin metadata */
    public final g thankTextView;

    /* renamed from: y, reason: collision with root package name and from kotlin metadata */
    public final g thankStaticIcon;

    /* renamed from: z, reason: collision with root package name and from kotlin metadata */
    public final g normalThankPag;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderThanksButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public static final void E(FinderThanksButton finderThanksButton) {
        boolean z16;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        boolean z17;
        String str9;
        String str10;
        String str11;
        boolean z18;
        String str12;
        Object[] objArr;
        f0 f0Var;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        boolean z19;
        finderThanksButton.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - i.f333220a >= 500) {
            z16 = false;
        } else {
            m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + i.f333220a, null);
            z16 = true;
        }
        i.f333220a = jCurrentTimeMillis;
        if (z16 || finderThanksButton.C) {
            return;
        }
        if (!finderThanksButton.viewModel.f263196f) {
            finderThanksButton.C = true;
            int i16 = finderThanksButton.B.f263173a;
            if (i16 == 1 || i16 == 2 || i16 == 3) {
                vj.f197778a.a();
            }
            int i17 = finderThanksButton.B.f263173a;
            if (i17 == 1) {
                Context context = finderThanksButton.getContext();
                o.f(context, "getContext(...)");
                z zVar = z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((dr) zVar.a((AppCompatActivity) context).a(dr.class)).E3(finderThanksButton.getThankStaticIcon(), "[Firecracker]", finderThanksButton.B.f263174b, false);
            } else if (i17 == 3) {
                Context context2 = finderThanksButton.getContext();
                o.f(context2, "getContext(...)");
                z zVar2 = z.f207384a;
                if (!(context2 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((dr) zVar2.a((AppCompatActivity) context2).a(dr.class)).E3(finderThanksButton.getThankStaticIcon(), "[Party]", finderThanksButton.B.f263174b, false);
            }
            a1.d(finderThanksButton);
            int i18 = finderThanksButton.B.f263173a;
            String str18 = i18 != 0 ? i18 != 3 ? null : "finder_thanks_pag_party.pag" : "finder_thanks_pag_normal.pag";
            if (str18 == null || str18.length() == 0) {
                return;
            }
            PAGView bigThankPag = finderThanksButton.B.f263173a == 0 ? finderThanksButton.getBigThankPag() : finderThanksButton.getNormalThankPag();
            finderThanksButton.getThankStaticIcon().setVisibility(4);
            finderThanksButton.getThankTextView().setAlpha(0.0f);
            bigThankPag.setVisibility(0);
            bigThankPag.stop();
            PAGFile pAGFileLoad = PAGFile.Load(finderThanksButton.getContext().getAssets(), str18);
            if (pAGFileLoad.numTexts() > 0) {
                PAGText textData = pAGFileLoad.getTextData(0);
                textData.text = "";
                pAGFileLoad.replaceText(0, textData);
            }
            bigThankPag.setComposition(pAGFileLoad);
            bigThankPag.setRepeatCount(1);
            bigThankPag.setProgress(0.0d);
            bigThankPag.play();
            bigThankPag.flush();
            bigThankPag.addListener(new hl2.i(bigThankPag, finderThanksButton));
        }
        s sVar = finderThanksButton.viewModel;
        Context context3 = finderThanksButton.getContext();
        o.f(context3, "getContext(...)");
        sVar.getClass();
        int i19 = sVar.f263196f ? 2 : 1;
        String finderUsername = ((f) ((e) n0.c(e.class))).sa(context3);
        jz jzVar = context3 instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context3).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        String str19 = sVar.f263197g;
        int i26 = i19;
        long j16 = sVar.f263192b;
        int i27 = sVar.f263191a;
        if (i27 != 2) {
            if (i27 != 3) {
                if (i27 != 6) {
                    if (i27 == 7) {
                        if (j16 == 0) {
                            m2.e("FinderThanksButtonViewModel", "empty feedId for interactionType:" + i27, null);
                        } else if (str19 == null) {
                            m2.e("FinderThanksButtonViewModel", "empty username for interactionType:" + i27, null);
                        } else {
                            xm2 xm2Var = sVar.f263200j;
                            if (xm2Var != null) {
                                if (((Boolean) a20.f118939a.d1().p()).booleanValue()) {
                                    str13 = "FinderThanksButtonViewModel";
                                    str14 = " status to ";
                                    str15 = "mod interactionType:";
                                    str16 = " feedId:";
                                    str17 = " wxUsername:";
                                    d1.c(d1.f281081b, !sVar.f263196f, sVar.f263192b, str19, sVar.f263191a, sVar.f263198h, finderUsername, al2VarJ3, false, xm2Var, 128, null);
                                    z19 = true;
                                } else {
                                    str13 = "FinderThanksButtonViewModel";
                                    str14 = " status to ";
                                    str15 = "mod interactionType:";
                                    str16 = " feedId:";
                                    str17 = " wxUsername:";
                                    d2 d2Var = d2.f281083d;
                                    int i28 = sVar.f263198h;
                                    d2Var.getClass();
                                    o.g(finderUsername, "finderUsername");
                                    a2 a2Var = new a2(finderUsername, str19, i26, 7, i28, al2VarJ3, xm2Var);
                                    a2Var.f281067l = Long.valueOf(j16);
                                    d2Var.b(a2Var);
                                    z19 = true;
                                    IEvent iEventD = a2Var.d(true);
                                    if (iEventD != null) {
                                        iEventD.e();
                                    }
                                }
                                str12 = str13;
                                objArr = null;
                                m2.j(str12, str15 + i27 + str14 + (sVar.f263196f ^ z19) + str16 + j16 + str17 + str19, null);
                                f0Var = f0.f319900a;
                            } else {
                                str12 = "FinderThanksButtonViewModel";
                                objArr = null;
                                f0Var = null;
                            }
                            if (f0Var == null) {
                                m2.e(str12, "empty shareUserInfo for interactionType:" + i27, objArr);
                            }
                        }
                    }
                } else if (j16 == 0) {
                    m2.e("FinderThanksButtonViewModel", "empty feedId for interactionType:" + i27, null);
                } else if (str19 == null) {
                    m2.e("FinderThanksButtonViewModel", "empty username for interactionType:" + i27, null);
                } else {
                    if (((Boolean) a20.f118939a.d1().p()).booleanValue()) {
                        d1 d1Var = d1.f281081b;
                        boolean z26 = !sVar.f263196f;
                        d1Var.getClass();
                        o.g(finderUsername, "finderUsername");
                        str9 = "FinderThanksButtonViewModel";
                        str10 = " wxUsername:";
                        y6 y6Var = new y6(z26, finderUsername, str19, 6, 4, null, Long.valueOf(j16), null, 160, null);
                        y6Var.a(false);
                        new j3(y6Var, al2VarJ3).j().K(new jm2.n0(y6Var));
                        h2.a(d1Var.f281082a, 600L, "friendsLikeThank_" + j16 + '_' + str19, new p0(y6Var, al2VarJ3), null, null, 24, null);
                        str11 = " status to ";
                        z18 = true;
                    } else {
                        str9 = "FinderThanksButtonViewModel";
                        str10 = " wxUsername:";
                        d2 d2Var2 = d2.f281083d;
                        d2Var2.getClass();
                        o.g(finderUsername, "finderUsername");
                        str11 = " status to ";
                        a2 a2Var2 = new a2(finderUsername, str19, i26, 6, 4, al2VarJ3, null, 64, null);
                        a2Var2.f281067l = Long.valueOf(j16);
                        d2Var2.b(a2Var2);
                        z18 = true;
                        IEvent iEventD2 = a2Var2.d(true);
                        if (iEventD2 != null) {
                            iEventD2.e();
                        }
                    }
                    m2.j(str9, "mod interactionType:" + i27 + str11 + (sVar.f263196f ^ z18) + " feedId:" + j16 + str10 + str19, null);
                }
            } else if (j16 == 0) {
                m2.e("FinderThanksButtonViewModel", "empty feedId for interactionType:" + i27, null);
            } else if (str19 == null) {
                m2.e("FinderThanksButtonViewModel", "empty username for interactionType:" + i27, null);
            } else {
                if (((Boolean) a20.f118939a.d1().p()).booleanValue()) {
                    d1 d1Var2 = d1.f281081b;
                    boolean z27 = !sVar.f263196f;
                    d1Var2.getClass();
                    o.g(finderUsername, "finderUsername");
                    str7 = "FinderThanksButtonViewModel";
                    y6 y6Var2 = new y6(z27, finderUsername, str19, 3, 1, null, Long.valueOf(j16), null, 160, null);
                    y6Var2.a(false);
                    h2.a(d1Var2.f281082a, 600L, "favThank_" + j16, new i0(y6Var2, al2VarJ3), null, null, 24, null);
                    str8 = " status to ";
                    z17 = true;
                } else {
                    str7 = "FinderThanksButtonViewModel";
                    d2 d2Var3 = d2.f281083d;
                    d2Var3.getClass();
                    o.g(finderUsername, "finderUsername");
                    str8 = " status to ";
                    a2 a2Var3 = new a2(finderUsername, str19, i26, 3, 1, al2VarJ3, null, 64, null);
                    a2Var3.f281067l = Long.valueOf(j16);
                    d2Var3.b(a2Var3);
                    z17 = true;
                    IEvent iEventD3 = a2Var3.d(true);
                    if (iEventD3 != null) {
                        iEventD3.e();
                    }
                }
                m2.j(str7, "mod interactionType:" + i27 + str8 + (sVar.f263196f ^ z17) + " feedId:" + j16 + " wxUsername:" + str19, null);
            }
        } else if (j16 == 0) {
            m2.e("FinderThanksButtonViewModel", "empty feedId for interactionType:" + i27, null);
        } else if (str19 == null) {
            m2.e("FinderThanksButtonViewModel", "empty username for interactionType:" + i27, null);
        } else {
            a20 a20Var = a20.f118939a;
            if (((Boolean) a20Var.d1().p()).booleanValue()) {
                str3 = "FinderThanksButtonViewModel";
                str2 = " wxUsername:";
                str = " feedId:";
                str4 = "finderUsername";
                d1.c(d1.f281081b, !sVar.f263196f, sVar.f263192b, str19, sVar.f263191a, 2, finderUsername, al2VarJ3, false, null, 384, null);
                str5 = " status to ";
                str6 = finderUsername;
            } else {
                str = " feedId:";
                str2 = " wxUsername:";
                str3 = "FinderThanksButtonViewModel";
                str4 = "finderUsername";
                str5 = " status to ";
                str6 = finderUsername;
                d2.f281083d.a(sVar.f263192b, finderUsername, str19, i26, al2VarJ3);
            }
            if (((Boolean) a20Var.d1().p()).booleanValue()) {
                d1 d1Var3 = d1.f281081b;
                boolean z28 = !sVar.f263196f;
                d1Var3.getClass();
                o.g(str6, str4);
                y6 y6Var3 = new y6(z28, str6, str19, 2, 2, null, Long.valueOf(j16), null, 160, null);
                y6Var3.a(false);
                new j3(y6Var3, al2VarJ3).j().K(new q0(y6Var3));
                h2.a(d1Var3.f281082a, 600L, "likeThank_" + j16, new s0(y6Var3, al2VarJ3), null, null, 24, null);
            } else {
                d2.f281083d.a(sVar.f263192b, str6, str19, i26, al2VarJ3);
            }
            StringBuilder sb6 = new StringBuilder("mod interactionType:");
            sb6.append(i27);
            sb6.append(str5);
            sb6.append(!sVar.f263196f);
            sb6.append(str);
            sb6.append(j16);
            sb6.append(str2);
            sb6.append(str19);
            m2.j(str3, sb6.toString(), null);
        }
        p pVar = finderThanksButton.listener;
        if (pVar != null) {
            pVar.a();
        }
    }

    public static void F(FinderThanksButton finderThanksButton, long j16, String wxUsername, boolean z16, int i16, n config, FinderCommentInfo finderCommentInfo, e1 e1Var, int i17, df2 df2Var, xm2 xm2Var, int i18, Object obj) {
        FinderCommentInfo finderCommentInfo2 = (i18 & 32) != 0 ? null : finderCommentInfo;
        e1 e1Var2 = (i18 & 64) != 0 ? null : e1Var;
        int i19 = (i18 & 128) != 0 ? 0 : i17;
        df2 df2Var2 = (i18 & 256) != 0 ? null : df2Var;
        xm2 xm2Var2 = (i18 & 512) != 0 ? null : xm2Var;
        finderThanksButton.getClass();
        o.g(wxUsername, "wxUsername");
        o.g(config, "config");
        finderThanksButton.setViewModel(new s(z16, j16, wxUsername, i16, finderThanksButton, finderCommentInfo2, e1Var2, i19, df2Var2, xm2Var2));
        finderThanksButton.B = config;
        finderThanksButton.G();
    }

    private final PAGView getBigThankPag() {
        Object value = ((oh5.n) this.bigThankPag).getValue();
        o.f(value, "getValue(...)");
        return (PAGView) value;
    }

    private final PAGView getNormalThankPag() {
        Object value = ((oh5.n) this.normalThankPag).getValue();
        o.f(value, "getValue(...)");
        return (PAGView) value;
    }

    private final LinearLayout getThankBtn() {
        Object value = ((oh5.n) this.thankBtn).getValue();
        o.f(value, "getValue(...)");
        return (LinearLayout) value;
    }

    private final int getThankIconColor() {
        n nVar = this.B;
        int i16 = nVar.f263173a;
        if (i16 == 1 || i16 == 3) {
            return 0;
        }
        if (i16 == 2) {
            return getContext().getResources().getColor(R.color.OrangeRed_100);
        }
        if (this.viewModel.f263196f) {
            return 0;
        }
        Integer num = nVar.f263181i;
        return num != null ? num.intValue() : getContext().getResources().getColor(R.color.FG_0);
    }

    private final int getThankIconImage() {
        n nVar = this.B;
        int i16 = nVar.f263173a;
        if (i16 == 1) {
            return R.drawable.f38582cr1;
        }
        if (i16 == 2) {
            return this.viewModel.f263196f ? R.raw.icons_filled_finder_red_envelope : R.raw.icons_outlined_red_envelope;
        }
        if (i16 == 3) {
            return R.drawable.cwy;
        }
        if (this.viewModel.f263196f) {
            return R.raw.icons_filled_thanks_new;
        }
        Integer num = nVar.f263182j;
        return num != null ? num.intValue() : R.raw.icons_outlined_finder_thanksful;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WeImageView getThankStaticIcon() {
        Object value = ((oh5.n) this.thankStaticIcon).getValue();
        o.f(value, "getValue(...)");
        return (WeImageView) value;
    }

    private final int getThankTextColor() {
        if (this.viewModel.f263196f) {
            Integer num = this.B.f263177e;
            return num != null ? num.intValue() : getContext().getColor(R.color.FG_2);
        }
        Integer num2 = this.B.f263176d;
        return num2 != null ? num2.intValue() : getContext().getColor(R.color.FG_0);
    }

    private final CharSequence getThankTextString() throws Resources.NotFoundException {
        CharSequence text;
        s sVar = this.viewModel;
        if (sVar.f263196f) {
            if (this.B.f263173a == 2) {
                text = getContext().getResources().getText(R.string.m2w);
            } else if (sVar.f263191a == 7) {
                ((ap.i) n0.c(ap.i.class)).getClass();
                a20 a20Var = a20.f118939a;
                text = ((Boolean) ((o32.g) ((oh5.n) a20.X4).getValue()).p()).booleanValue() ? getContext().getResources().getText(R.string.nge) : getContext().getResources().getText(R.string.d0o);
            } else {
                text = getContext().getResources().getText(R.string.d0o);
            }
            o.d(text);
        } else {
            text = this.B.f263180h;
            if (text == null) {
                text = getContext().getResources().getText(R.string.f47961f82);
            }
            o.d(text);
        }
        return text;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getThankTextView() {
        Object value = ((oh5.n) this.thankTextView).getValue();
        o.f(value, "getValue(...)");
        return (TextView) value;
    }

    private final void setViewModel(s sVar) {
        s sVar2 = this.viewModel;
        sVar2.f263195e = null;
        sVar2.f263201k.dead();
        this.viewModel = sVar;
    }

    public final void G() {
        getThankTextView().setText(getThankTextString());
        getThankTextView().setTextColor(getThankTextColor());
        Float f16 = this.B.f263178f;
        if (f16 != null) {
            getThankTextView().setTextSize(f16.floatValue());
        }
        Integer num = this.B.f263179g;
        if (num != null) {
            int iIntValue = num.intValue();
            if (Build.VERSION.SDK_INT >= 28) {
                getThankTextView().setTypeface(Typeface.create(null, iIntValue, false));
            }
        }
        getThankTextView().invalidate();
        getThankTextView().requestLayout();
        int thankIconColor = getThankIconColor();
        if (thankIconColor == 0) {
            getThankStaticIcon().setLayerPaint(null);
            getThankStaticIcon().setIconColor(0);
        } else {
            getThankStaticIcon().setIconColor(thankIconColor);
        }
        getThankStaticIcon().setImageResource(getThankIconImage());
        if (!this.viewModel.f263196f) {
            getThankStaticIcon().setAlpha(1.0f);
        }
        Integer num2 = this.B.f263175c;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            Drawable background = getThankBtn().getBackground();
            Drawable drawableMutate = background != null ? background.mutate() : null;
            GradientDrawable gradientDrawable = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
            if (gradientDrawable != null) {
                gradientDrawable.setColor(iIntValue2);
            }
        }
    }

    public final void H(dd mention, n config) {
        o.g(mention, "mention");
        o.g(config, "config");
        setViewModel(new s(mention, this));
        this.B = config;
        G();
    }

    public final p getListener() {
        return this.listener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        int iB = a.b(getContext(), 16);
        i3 i3Var = FinderCollapsibleTextView.f123105x;
        int i16 = FinderCollapsibleTextView.f123106y;
        i3Var.a(this, iB, iB, i16, i16);
        setOnClickListener(new j(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        s sVar = this.viewModel;
        sVar.f263195e = null;
        sVar.f263201k.dead();
    }

    public final void setListener(p pVar) {
        this.listener = pVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderThanksButton(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.thankBtn = h.a(new k(this));
        this.thankTextView = h.a(new m(this));
        this.thankStaticIcon = h.a(new l(this));
        this.normalThankPag = h.a(new hl2.h(this));
        this.bigThankPag = h.a(new hl2.g(this));
        this.B = new n(0, 0L, null, null, null, null, null, null, null, null, 1023, null);
        this.viewModel = new s();
        LayoutInflater.from(context).inflate(R.layout.dud, (ViewGroup) this, true);
        setClickable(true);
        setFocusable(true);
        getBigThankPag().setScaleMode(3);
        setLayoutParams(new ViewGroup.LayoutParams(-2, R.dimen.f36526d7));
    }
}
