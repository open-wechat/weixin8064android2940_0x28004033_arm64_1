package com.tencent.mm.plugin.ting.widget;

import ah0.v;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.graphics.e;
import com.tencent.mm.sdk.platformtools.f4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.vfs.w6;
import com.tencent.neattextview.textview.layout.NeatLayout;
import f94.b;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import qa0.q;
import qa0.t;
import rb5.c;
import rj.k;
import s74.m0;
import ta0.s;
import ta0.u;
import ta0.w;
import wq4.th4;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\u0004\b\u001a\u0010\u001bB#\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0006\u0010\u001c\u001a\u00020\n\u00a2\u0006\u0004\b\u001a\u0010\u001dJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\t\u001a\u00020\bR\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0012\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\u001b\u0010\u0015\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0014\u0010\u000e\u00a8\u0006\u001e"}, d2 = {"Lcom/tencent/mm/plugin/ting/widget/MusicView;", "Landroid/widget/RelativeLayout;", "Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "getMusicMediaIcon", "Landroid/widget/ImageView;", "getMusicCover", "Landroid/view/View;", "getMusicContainer", "", "getAccessibilityDesc", "", "o", "Loh5/g;", "getOtherWidth", "()I", "otherWidth", "p", "getMusicViewHeight", "musicViewHeight", "q", "getTwoDp", "twoDp", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ting-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class MusicView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public View f164869d;

    /* renamed from: e, reason: collision with root package name */
    public View f164870e;

    /* renamed from: f, reason: collision with root package name */
    public View f164871f;

    /* renamed from: g, reason: collision with root package name */
    public MMRoundCornerImageView f164872g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f164873h;

    /* renamed from: i, reason: collision with root package name */
    public MMNeat7extView f164874i;

    /* renamed from: m, reason: collision with root package name */
    public WeImageView f164875m;

    /* renamed from: n, reason: collision with root package name */
    public th4 f164876n;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public final g otherWidth;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public final g musicViewHeight;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public final g twoDp;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MusicView(Context context) {
        this(context, null);
        o.g(context, "context");
    }

    private final int getMusicViewHeight() {
        return ((Number) ((n) this.musicViewHeight).getValue()).intValue();
    }

    private final int getOtherWidth() {
        return ((Number) ((n) this.otherWidth).getValue()).intValue();
    }

    private final int getTwoDp() {
        return ((Number) ((n) this.twoDp).getValue()).intValue();
    }

    public final void a(boolean z16, boolean z17) {
        if (!z16) {
            WeImageView weImageView = this.f164875m;
            if (weImageView != null) {
                weImageView.setVisibility(8);
                return;
            } else {
                o.o("mediaIcon");
                throw null;
            }
        }
        WeImageView weImageView2 = this.f164875m;
        if (weImageView2 == null) {
            o.o("mediaIcon");
            throw null;
        }
        boolean z18 = false;
        weImageView2.setVisibility(0);
        th4 th4Var = this.f164876n;
        if (th4Var != null && th4Var.f410767q) {
            z18 = true;
        }
        if (z18) {
            WeImageView weImageView3 = this.f164875m;
            if (weImageView3 == null) {
                o.o("mediaIcon");
                throw null;
            }
            o.d(th4Var);
            int i16 = th4Var.f410768r;
            th4 th4Var2 = this.f164876n;
            o.d(th4Var2);
            weImageView3.s(i16, th4Var2.f410769s);
            WeImageView weImageView4 = this.f164875m;
            if (weImageView4 != null) {
                weImageView4.setImportantForAccessibility(2);
                return;
            } else {
                o.o("mediaIcon");
                throw null;
            }
        }
        int i17 = R.color.FG_0;
        int i18 = R.color.BW_100_Alpha_0_9;
        if (z17) {
            WeImageView weImageView5 = this.f164875m;
            if (weImageView5 == null) {
                o.o("mediaIcon");
                throw null;
            }
            if (th4Var != null) {
                if (!th4Var.f410766p) {
                    i17 = R.color.BW_100_Alpha_0_9;
                }
                i18 = i17;
            }
            weImageView5.s(R.raw.icons_filled_pause, i18);
            WeImageView weImageView6 = this.f164875m;
            if (weImageView6 == null) {
                o.o("mediaIcon");
                throw null;
            }
            weImageView6.setImportantForAccessibility(1);
            WeImageView weImageView7 = this.f164875m;
            if (weImageView7 != null) {
                weImageView7.setContentDescription(getContext().getResources().getString(R.string.lo6));
                return;
            } else {
                o.o("mediaIcon");
                throw null;
            }
        }
        WeImageView weImageView8 = this.f164875m;
        if (weImageView8 == null) {
            o.o("mediaIcon");
            throw null;
        }
        if (th4Var != null) {
            if (!th4Var.f410766p) {
                i17 = R.color.BW_100_Alpha_0_9;
            }
            i18 = i17;
        }
        weImageView8.s(R.raw.icons_filled_specialplay, i18);
        WeImageView weImageView9 = this.f164875m;
        if (weImageView9 == null) {
            o.o("mediaIcon");
            throw null;
        }
        weImageView9.setImportantForAccessibility(1);
        WeImageView weImageView10 = this.f164875m;
        if (weImageView10 != null) {
            weImageView10.setContentDescription(getContext().getResources().getString(R.string.lo5));
        } else {
            o.o("mediaIcon");
            throw null;
        }
    }

    public final void b(int i16, int i17) {
        MMNeat7extView mMNeat7extView = this.f164874i;
        if (mMNeat7extView == null) {
            o.o("musicSongName");
            throw null;
        }
        if (mMNeat7extView == null) {
            o.o("musicSongName");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = mMNeat7extView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = i16;
        }
        mMNeat7extView.setLayoutParams(layoutParams);
        MMNeat7extView mMNeat7extView2 = this.f164874i;
        if (mMNeat7extView2 != null) {
            mMNeat7extView2.setMaxLines(i17);
        } else {
            o.o("musicSongName");
            throw null;
        }
    }

    public final void c(th4 musicViewData) throws Exception {
        Bitmap bitmapA;
        o.g(musicViewData, "musicViewData");
        this.f164876n = musicViewData;
        q qVar = (q) n0.c(q.class);
        o.f(getContext(), "getContext(...)");
        MMRoundCornerImageView mMRoundCornerImageView = this.f164872g;
        if (mMRoundCornerImageView == null) {
            o.o("musicCover");
            throw null;
        }
        View view = this.f164869d;
        if (view == null) {
            o.o("blurBg");
            throw null;
        }
        w wVar = (w) qVar;
        wVar.getClass();
        mMRoundCornerImageView.setImageResource(((m0) ((t) n0.c(t.class))).Ba());
        v.V(new s(view, musicViewData, wVar));
        com.tencent.mm.protobuf.g gVar = musicViewData.f410761h;
        if (gVar != null) {
            byte[] bArr = gVar.f181696a;
            if (bArr != null && (bitmapA = e.a(bArr, 0, bArr.length)) != null && !bitmapA.isRecycled()) {
                mMRoundCornerImageView.setImageBitmap(bitmapA);
                wVar.da(musicViewData, k.g(bArr), view, bitmapA);
            }
        } else if (!w6.k(musicViewData.f410760g)) {
            String str = musicViewData.f410759f;
            if (!(str == null || str.length() == 0)) {
                String coverUrl = musicViewData.f410759f;
                o.f(coverUrl, "coverUrl");
                wVar.da(musicViewData, coverUrl, view, null);
                ((m0) ((t) n0.c(t.class))).Ia(coverUrl, mMRoundCornerImageView, new u(wVar, musicViewData, coverUrl, view));
            }
        } else if (!musicViewData.f410762i) {
            String coverLocalPath = musicViewData.f410760g;
            o.f(coverLocalPath, "coverLocalPath");
            wVar.da(musicViewData, coverLocalPath, view, null);
            t tVar = (t) n0.c(t.class);
            f4 f4Var = f4.f182064b;
            ta0.t tVar2 = new ta0.t(wVar, view, musicViewData);
            m0 m0Var = (m0) tVar;
            m0Var.getClass();
            m0Var.Ca(coverLocalPath, mMRoundCornerImageView, m0Var.Ba(), 512, 512, f4Var, tVar2);
        }
        String str2 = musicViewData.f410758e;
        if (str2 == null) {
            str2 = "";
        }
        if (str2.length() > 0) {
            TextView textView = this.f164873h;
            if (textView == null) {
                o.o("musicSinger");
                throw null;
            }
            textView.setText(str2);
            TextView textView2 = this.f164873h;
            if (textView2 == null) {
                o.o("musicSinger");
                throw null;
            }
            textView2.setVisibility(0);
        } else {
            TextView textView3 = this.f164873h;
            if (textView3 == null) {
                o.o("musicSinger");
                throw null;
            }
            textView3.setText("");
            TextView textView4 = this.f164873h;
            if (textView4 == null) {
                o.o("musicSinger");
                throw null;
            }
            textView4.setVisibility(8);
        }
        if (musicViewData.f410766p) {
            TextView textView5 = this.f164873h;
            if (textView5 == null) {
                o.o("musicSinger");
                throw null;
            }
            textView5.setTextColor(getContext().getColor(R.color.adg));
        } else {
            TextView textView6 = this.f164873h;
            if (textView6 == null) {
                o.o("musicSinger");
                throw null;
            }
            textView6.setTextColor(getContext().getColor(R.color.BW_100_Alpha_0_5));
        }
        MMNeat7extView mMNeat7extView = this.f164874i;
        if (mMNeat7extView == null) {
            o.o("musicSongName");
            throw null;
        }
        mMNeat7extView.b(musicViewData.f410757d);
        if (musicViewData.f410766p) {
            MMNeat7extView mMNeat7extView2 = this.f164874i;
            if (mMNeat7extView2 == null) {
                o.o("musicSongName");
                throw null;
            }
            mMNeat7extView2.setTextColor(getContext().getColor(R.color.abw));
        } else {
            MMNeat7extView mMNeat7extView3 = this.f164874i;
            if (mMNeat7extView3 == null) {
                o.o("musicSongName");
                throw null;
            }
            mMNeat7extView3.setTextColor(getContext().getColor(R.color.BW_100_Alpha_0_9));
        }
        if (musicViewData.f410765o == 0) {
            musicViewData.f410765o = getMeasuredWidth();
        }
        int iMax = Integer.max(musicViewData.f410765o - getOtherWidth(), 0);
        boolean z16 = a.n(getContext()) > 1.0f;
        MMNeat7extView mMNeat7extView4 = this.f164874i;
        if (mMNeat7extView4 == null) {
            o.o("musicSongName");
            throw null;
        }
        rb5.a aVarI = mMNeat7extView4.i(iMax, Integer.MAX_VALUE);
        if (aVarI == null) {
            m2.s("MicroMsg.MusicMvView", "updateTitle layout null, isLargeFont: " + z16, null);
            b(0, z16 ? 2 : 3);
        } else {
            int i16 = ((NeatLayout) aVarI).L;
            if (z16) {
                if (i16 >= 3) {
                    MMNeat7extView mMNeat7extView5 = this.f164874i;
                    if (mMNeat7extView5 == null) {
                        o.o("musicSongName");
                        throw null;
                    }
                    int lineHeight = mMNeat7extView5.getLineHeight();
                    int musicViewHeight = getMusicViewHeight();
                    TextView textView7 = this.f164873h;
                    if (textView7 == null) {
                        o.o("musicSinger");
                        throw null;
                    }
                    if ((lineHeight * 2) + ((c) aVarI).e(0) <= musicViewHeight - textView7.getLineHeight()) {
                        b(0, 3);
                    } else {
                        b(getTwoDp(), 2);
                    }
                } else {
                    b(getTwoDp(), 2);
                }
            } else if (i16 >= 3) {
                b(0, 3);
            } else {
                b(getTwoDp(), 2);
            }
        }
        a(musicViewData.f410763m, musicViewData.f410764n);
    }

    public final String getAccessibilityDesc() {
        StringBuffer stringBuffer = new StringBuffer(",");
        MMNeat7extView mMNeat7extView = this.f164874i;
        if (mMNeat7extView == null) {
            o.o("musicSongName");
            throw null;
        }
        CharSequence charSequenceA = mMNeat7extView.a();
        if (!(charSequenceA == null || charSequenceA.length() == 0)) {
            StringBuilder sb6 = new StringBuilder();
            MMNeat7extView mMNeat7extView2 = this.f164874i;
            if (mMNeat7extView2 == null) {
                o.o("musicSongName");
                throw null;
            }
            sb6.append((Object) mMNeat7extView2.a());
            sb6.append(',');
            stringBuffer.append(sb6.toString());
        }
        TextView textView = this.f164873h;
        if (textView == null) {
            o.o("musicSinger");
            throw null;
        }
        CharSequence text = textView.getText();
        if (!(text == null || text.length() == 0)) {
            StringBuilder sb7 = new StringBuilder();
            TextView textView2 = this.f164873h;
            if (textView2 == null) {
                o.o("musicSinger");
                throw null;
            }
            sb7.append((Object) textView2.getText());
            sb7.append(',');
            stringBuffer.append(sb7.toString());
        }
        String string = stringBuffer.toString();
        o.f(string, "toString(...)");
        return string;
    }

    public final View getMusicContainer() {
        View view = this.f164871f;
        if (view != null) {
            return view;
        }
        o.o("container");
        throw null;
    }

    public final ImageView getMusicCover() {
        MMRoundCornerImageView mMRoundCornerImageView = this.f164872g;
        if (mMRoundCornerImageView != null) {
            return mMRoundCornerImageView;
        }
        o.o("musicCover");
        throw null;
    }

    public final WeImageView getMusicMediaIcon() {
        WeImageView weImageView = this.f164875m;
        if (weImageView != null) {
            return weImageView;
        }
        o.o("mediaIcon");
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MusicView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.otherWidth = h.a(new b(this));
        this.musicViewHeight = h.a(new f94.a(this));
        this.twoDp = h.a(new f94.c(this));
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.c5h, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R.id.asz);
        o.f(viewFindViewById, "findViewById(...)");
        this.f164869d = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.m7j);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f164870e = viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.jyc);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f164871f = viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.bpn);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f164872g = (MMRoundCornerImageView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.bpq);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f164873h = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.bpr);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f164874i = (MMNeat7extView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R.id.bpo);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f164875m = (WeImageView) viewFindViewById7;
        MMNeat7extView mMNeat7extView = this.f164874i;
        if (mMNeat7extView != null) {
            mMNeat7extView.setMaxLines(5);
            TextView textView = this.f164873h;
            if (textView != null) {
                textView.setMaxLines(1);
                return;
            } else {
                o.o("musicSinger");
                throw null;
            }
        }
        o.o("musicSongName");
        throw null;
    }
}
