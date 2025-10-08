package ur3;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.kiss.widget.textview.PLSysTextView;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.AsyncNormalTextView;
import com.tencent.mm.plugin.sns.ui.AsyncTextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsAvatarImageView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.rtmp.TXLiveConstants;
import d05.z;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import oh5.h;
import oh5.n;
import vr3.m;
import vr3.q;
import vr3.s;
import yz3.r;

/* loaded from: classes4.dex */
public final class f extends m implements s {

    /* renamed from: j, reason: collision with root package name */
    public final oh5.g f375263j = h.a(d.f375260d);

    /* renamed from: k, reason: collision with root package name */
    public final oh5.g f375264k = h.a(c.f375259d);

    /* renamed from: l, reason: collision with root package name */
    public final int f375265l;

    /* renamed from: m, reason: collision with root package name */
    public final int f375266m;

    /* renamed from: n, reason: collision with root package name */
    public final int f375267n;

    /* renamed from: o, reason: collision with root package name */
    public View f375268o;

    /* renamed from: p, reason: collision with root package name */
    public int f375269p;

    public f() {
        int iA = er3.b.a(14);
        this.f375265l = iA;
        SnsMethodCalculate.markStartTimeMs("getNormalPadding", "com.tencent.mm.plugin.sns.ad.improve.base.AdItemLayoutAttribute");
        int iIntValue = ((Number) ((n) this.f385655b).getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getNormalPadding", "com.tencent.mm.plugin.sns.ad.improve.base.AdItemLayoutAttribute");
        this.f375266m = iIntValue;
        this.f375267n = iA + i() + h();
    }

    @Override // vr3.s
    public void a(int i16) {
        SnsMethodCalculate.markStartTimeMs("onConfigChange", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider");
        q qVarB = b();
        e eVar = qVarB instanceof e ? (e) qVarB : null;
        if (this.f375268o == null || eVar == null) {
            m2.e("AdTimelineItemBaseLayout", "onConfigChange, view==null, curMode=" + this.f375269p + ", newMode=" + i16 + ", hash=" + hashCode(), null);
            SnsMethodCalculate.markEndTimeMs("onConfigChange", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider");
            return;
        }
        m2.j("AdTimelineItemBaseLayout", "onConfigChange, curMode=" + this.f375269p + ", newMode=" + i16 + ", hash=" + hashCode(), null);
        this.f375269p = i16;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i17 = this.f375267n;
        int i18 = this.f375265l;
        int i19 = this.f375266m;
        if (i16 == 0) {
            k(i19, eVar);
            SnsMethodCalculate.markStartTimeMs("getContentLinearLayout", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider$TimelineAdItemViewHolder");
            View view = eVar.f375261y;
            SnsMethodCalculate.markEndTimeMs("getContentLinearLayout", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider$TimelineAdItemViewHolder");
            if (view != null) {
                view.setPadding(i18, view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
            }
            LinearLayout linearLayoutD = eVar.d();
            if (linearLayoutD != null) {
                linearLayoutD.setPadding(0, linearLayoutD.getPaddingTop(), linearLayoutD.getPaddingRight(), linearLayoutD.getPaddingBottom());
                linearLayoutD.setPadding(linearLayoutD.getPaddingLeft(), linearLayoutD.getPaddingTop(), 0, linearLayoutD.getPaddingBottom());
                ViewGroup.LayoutParams layoutParams = linearLayoutD.getLayoutParams();
                LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    er3.a.i();
                    layoutParams2.width = -1;
                    layoutParams2.gravity = -1;
                    layoutParams2.leftMargin = i17;
                    layoutParams2.rightMargin = i19;
                } else {
                    layoutParams2 = null;
                }
                if (layoutParams2 != null) {
                    linearLayoutD.setLayoutParams(layoutParams2);
                }
            }
        } else if (i16 == 1) {
            int i26 = nk.b(a3.f181960a).x;
            int i27 = nk.b(a3.f181960a).y;
            int i28 = ((i26 - i18) - i()) - h();
            r rVar = yz3.s.f440704d;
            int iA = ((i28 - rVar.a()) - i19) / 2;
            StringBuilder sb6 = new StringBuilder("screenW=");
            sb6.append(i26);
            sb6.append(", screenH=");
            sb6.append(i27);
            sb6.append(", viewW=");
            View view2 = this.f375268o;
            sb6.append(view2 != null ? Integer.valueOf(view2.getWidth()) : null);
            m2.j("AdTimelineItemBaseLayout", sb6.toString(), null);
            k(iA + i19, eVar);
            SnsMethodCalculate.markStartTimeMs("getContentLinearLayout", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider$TimelineAdItemViewHolder");
            View view3 = eVar.f375261y;
            SnsMethodCalculate.markEndTimeMs("getContentLinearLayout", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider$TimelineAdItemViewHolder");
            if (view3 != null) {
                view3.setPadding(iA + i18, view3.getPaddingTop(), view3.getPaddingRight(), view3.getPaddingBottom());
            }
            LinearLayout linearLayoutD2 = eVar.d();
            if (linearLayoutD2 != null) {
                linearLayoutD2.setPadding(i17, linearLayoutD2.getPaddingTop(), linearLayoutD2.getPaddingRight(), linearLayoutD2.getPaddingBottom());
                linearLayoutD2.setPadding(linearLayoutD2.getPaddingLeft(), linearLayoutD2.getPaddingTop(), i19, linearLayoutD2.getPaddingBottom());
                ViewGroup.LayoutParams layoutParams3 = linearLayoutD2.getLayoutParams();
                LinearLayout.LayoutParams layoutParams4 = layoutParams3 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams3 : null;
                if (layoutParams4 != null) {
                    layoutParams4.width = linearLayoutD2.getPaddingLeft() + rVar.a() + linearLayoutD2.getPaddingRight();
                    layoutParams4.gravity = 1;
                    layoutParams4.leftMargin = 0;
                    layoutParams4.rightMargin = 0;
                } else {
                    layoutParams4 = null;
                }
                if (layoutParams4 != null) {
                    linearLayoutD2.setLayoutParams(layoutParams4);
                }
            }
        }
        StringBuilder sb7 = new StringBuilder("onConfigChange, cost=");
        xr3.c cVar = xr3.c.f427282a;
        SnsMethodCalculate.markStartTimeMs("costTime", "com.tencent.mm.plugin.sns.ad.improve.helper.AdTrace$Companion");
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        SnsMethodCalculate.markEndTimeMs("costTime", "com.tencent.mm.plugin.sns.ad.improve.helper.AdTrace$Companion");
        sb7.append(jCurrentTimeMillis2);
        m2.j("AdTimelineItemBaseLayout", sb7.toString(), null);
        SnsMethodCalculate.markEndTimeMs("onConfigChange", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider");
    }

    @Override // vr3.s
    public q b() {
        SnsMethodCalculate.markStartTimeMs("getViewHolder", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider");
        View view = this.f375268o;
        Object tag = view != null ? view.getTag(R.id.qae) : null;
        e eVar = tag instanceof e ? (e) tag : null;
        SnsMethodCalculate.markEndTimeMs("getViewHolder", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider");
        return eVar;
    }

    @Override // vr3.s
    public View c(Context context) {
        SnsMethodCalculate.markStartTimeMs("getLayout", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider");
        o.g(context, "context");
        if (this.f375268o == null) {
            z zVar = z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            tr3.f fVar = (tr3.f) zVar.a((AppCompatActivity) context).a(tr3.f.class);
            fVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getCacheBaseItemLayout", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
            vr3.o oVar = fVar.f366752g;
            oVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getLayout", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdLayoutCachePool");
            View view = (View) ((LinkedList) oVar.f385688b).poll();
            SnsMethodCalculate.markEndTimeMs("getLayout", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdLayoutCachePool");
            g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_GET_METADATA, view != null ? 3 : 4);
            SnsMethodCalculate.markEndTimeMs("getCacheBaseItemLayout", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
            if (view != null) {
                m2.j("SnsAdBizUIC", "hit cacheView", null);
                this.f375268o = view;
            } else {
                this.f375268o = d(context);
                m2.j("SnsAdBizUIC", "not hit cacheView", null);
            }
        }
        View view2 = this.f375268o;
        SnsMethodCalculate.markEndTimeMs("getLayout", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider");
        return view2;
    }

    @Override // zr3.a
    public View d(Context context) throws Resources.NotFoundException {
        int i16;
        int i17;
        int i18;
        SnsMethodCalculate.markStartTimeMs("buildLayout", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider");
        o.g(context, "context");
        e eVar = new e();
        LinearLayout linearLayout = new LinearLayout(context);
        er3.a.j();
        linearLayout.setOrientation(1);
        er3.a.i();
        if (linearLayout.getLayoutParams() == null) {
            er3.a.l();
            linearLayout.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        } else {
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            layoutParams.width = -1;
            linearLayout.setLayoutParams(layoutParams);
        }
        er3.a.l();
        if (linearLayout.getLayoutParams() == null) {
            er3.a.l();
            linearLayout.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        } else {
            ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
            layoutParams2.height = -2;
            linearLayout.setLayoutParams(layoutParams2);
        }
        linearLayout.setBackgroundResource(R.drawable.bfj);
        linearLayout.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop(), linearLayout.getPaddingRight(), f());
        FrameLayout frameLayout = new FrameLayout(linearLayout.getContext());
        linearLayout.addView(frameLayout);
        er3.a.i();
        if (frameLayout.getLayoutParams() == null) {
            er3.a.l();
            frameLayout.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        } else {
            ViewGroup.LayoutParams layoutParams3 = frameLayout.getLayoutParams();
            layoutParams3.width = -1;
            frameLayout.setLayoutParams(layoutParams3);
        }
        er3.a.l();
        if (frameLayout.getLayoutParams() == null) {
            er3.a.l();
            frameLayout.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        } else {
            ViewGroup.LayoutParams layoutParams4 = frameLayout.getLayoutParams();
            layoutParams4.height = -2;
            frameLayout.setLayoutParams(layoutParams4);
        }
        SnsMethodCalculate.markStartTimeMs("setBreakFrameContainer", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        SnsMethodCalculate.markEndTimeMs("setBreakFrameContainer", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        LinearLayout linearLayout2 = new LinearLayout(frameLayout.getContext());
        frameLayout.addView(linearLayout2);
        er3.a.h();
        linearLayout2.setOrientation(0);
        er3.a.i();
        if (linearLayout2.getLayoutParams() == null) {
            er3.a.l();
            linearLayout2.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        } else {
            ViewGroup.LayoutParams layoutParams5 = linearLayout2.getLayoutParams();
            layoutParams5.width = -1;
            linearLayout2.setLayoutParams(layoutParams5);
        }
        er3.a.l();
        if (linearLayout2.getLayoutParams() == null) {
            er3.a.l();
            linearLayout2.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        } else {
            ViewGroup.LayoutParams layoutParams6 = linearLayout2.getLayoutParams();
            layoutParams6.height = -2;
            linearLayout2.setLayoutParams(layoutParams6);
        }
        linearLayout2.setPadding(this.f375265l, linearLayout2.getPaddingTop(), linearLayout2.getPaddingRight(), linearLayout2.getPaddingBottom());
        linearLayout2.setPadding(linearLayout2.getPaddingLeft(), e(), linearLayout2.getPaddingRight(), linearLayout2.getPaddingBottom());
        SnsMethodCalculate.markStartTimeMs("setContentLinearLayout", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider$TimelineAdItemViewHolder");
        eVar.f375261y = linearLayout2;
        SnsMethodCalculate.markEndTimeMs("setContentLinearLayout", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider$TimelineAdItemViewHolder");
        SnsAvatarImageView snsAvatarImageView = new SnsAvatarImageView(linearLayout2.getContext());
        linearLayout2.addView(snsAvatarImageView);
        snsAvatarImageView.setId(R.id.f39540od);
        int i19 = i();
        if (snsAvatarImageView.getLayoutParams() == null) {
            er3.a.l();
            snsAvatarImageView.setLayoutParams(new ViewGroup.MarginLayoutParams(i19, -2));
        } else {
            ViewGroup.LayoutParams layoutParams7 = snsAvatarImageView.getLayoutParams();
            layoutParams7.width = i19;
            snsAvatarImageView.setLayoutParams(layoutParams7);
        }
        int i26 = i();
        if (snsAvatarImageView.getLayoutParams() == null) {
            er3.a.l();
            snsAvatarImageView.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, i26));
        } else {
            ViewGroup.LayoutParams layoutParams8 = snsAvatarImageView.getLayoutParams();
            layoutParams8.height = i26;
            snsAvatarImageView.setLayoutParams(layoutParams8);
        }
        int iE = e();
        snsAvatarImageView.setPadding(iE, iE, iE, iE);
        String string = snsAvatarImageView.getContext().getString(R.string.a6x);
        o.f(string, "getString(...)");
        snsAvatarImageView.setContentDescription(string);
        snsAvatarImageView.setFocusable(false);
        snsAvatarImageView.setImageResource(R.drawable.bhm);
        SnsMethodCalculate.markStartTimeMs("setAvatarImage", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        eVar.f385664b = snsAvatarImageView;
        SnsMethodCalculate.markEndTimeMs("setAvatarImage", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        LinearLayout linearLayout3 = new LinearLayout(linearLayout2.getContext());
        linearLayout2.addView(linearLayout3);
        linearLayout3.setPadding(linearLayout3.getPaddingLeft(), e(), linearLayout3.getPaddingRight(), linearLayout3.getPaddingBottom());
        er3.a.i();
        if (linearLayout3.getLayoutParams() == null) {
            er3.a.l();
            linearLayout3.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        } else {
            ViewGroup.LayoutParams layoutParams9 = linearLayout3.getLayoutParams();
            layoutParams9.width = -1;
            linearLayout3.setLayoutParams(layoutParams9);
        }
        er3.a.l();
        if (linearLayout3.getLayoutParams() == null) {
            er3.a.l();
            linearLayout3.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        } else {
            ViewGroup.LayoutParams layoutParams10 = linearLayout3.getLayoutParams();
            layoutParams10.height = -2;
            linearLayout3.setLayoutParams(layoutParams10);
        }
        int iH = h();
        ViewGroup.LayoutParams layoutParams11 = linearLayout3.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams11 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams11 : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.leftMargin = iH;
        }
        er3.a.j();
        linearLayout3.setOrientation(1);
        SnsMethodCalculate.markStartTimeMs("setRightContentContainer", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        SnsMethodCalculate.markEndTimeMs("setRightContentContainer", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        LinearLayout linearLayout4 = new LinearLayout(linearLayout3.getContext());
        linearLayout3.addView(linearLayout4);
        linearLayout4.setId(R.id.kbe);
        er3.a.i();
        if (linearLayout4.getLayoutParams() == null) {
            er3.a.l();
            linearLayout4.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        } else {
            ViewGroup.LayoutParams layoutParams12 = linearLayout4.getLayoutParams();
            layoutParams12.width = -1;
            linearLayout4.setLayoutParams(layoutParams12);
        }
        er3.a.l();
        if (linearLayout4.getLayoutParams() == null) {
            er3.a.l();
            linearLayout4.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        } else {
            ViewGroup.LayoutParams layoutParams13 = linearLayout4.getLayoutParams();
            layoutParams13.height = -2;
            linearLayout4.setLayoutParams(layoutParams13);
        }
        ViewGroup.LayoutParams layoutParams14 = linearLayout4.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams14 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams14 : null;
        int i27 = this.f375266m;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.rightMargin = i27;
        }
        er3.a.h();
        linearLayout4.setOrientation(0);
        SnsMethodCalculate.markStartTimeMs("setNickLayout", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider$TimelineAdItemViewHolder");
        eVar.f375262z = linearLayout4;
        SnsMethodCalculate.markEndTimeMs("setNickLayout", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider$TimelineAdItemViewHolder");
        AsyncTextView asyncTextView = new AsyncTextView(linearLayout4.getContext());
        linearLayout4.addView(asyncTextView);
        asyncTextView.setId(R.id.kbq);
        if (asyncTextView.getLayoutParams() == null) {
            er3.a.l();
            asyncTextView.setLayoutParams(new ViewGroup.MarginLayoutParams(0, -2));
        } else {
            ViewGroup.LayoutParams layoutParams15 = asyncTextView.getLayoutParams();
            layoutParams15.width = 0;
            asyncTextView.setLayoutParams(layoutParams15);
        }
        er3.a.l();
        if (asyncTextView.getLayoutParams() == null) {
            er3.a.l();
            asyncTextView.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        } else {
            ViewGroup.LayoutParams layoutParams16 = asyncTextView.getLayoutParams();
            layoutParams16.height = -2;
            asyncTextView.setLayoutParams(layoutParams16);
        }
        ViewGroup.LayoutParams layoutParams17 = asyncTextView.getLayoutParams();
        LinearLayout.LayoutParams layoutParams18 = layoutParams17 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams17 : null;
        if (layoutParams18 != null) {
            layoutParams18.weight = 1;
        }
        asyncTextView.setEllipsize(er3.a.b());
        asyncTextView.setSingleLine(true);
        asyncTextView.setTextColor(is4.a.d(asyncTextView.getContext(), R.color.f35572fp));
        asyncTextView.setTextSize(0, is4.a.p(a3.f181960a, R.dimen.f36708ia));
        SnsMethodCalculate.markStartTimeMs("setNickNameText", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        eVar.f385665c = asyncTextView;
        SnsMethodCalculate.markEndTimeMs("setNickNameText", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        SnsMethodCalculate.markStartTimeMs("buildAdTagView", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider");
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setId(R.id.f39377jw);
        er3.a.l();
        if (linearLayout5.getLayoutParams() == null) {
            er3.a.l();
            linearLayout5.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        } else {
            ViewGroup.LayoutParams layoutParams19 = linearLayout5.getLayoutParams();
            layoutParams19.width = -2;
            linearLayout5.setLayoutParams(layoutParams19);
        }
        int iA = er3.b.a(24);
        if (linearLayout5.getLayoutParams() == null) {
            er3.a.l();
            linearLayout5.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, iA));
        } else {
            ViewGroup.LayoutParams layoutParams20 = linearLayout5.getLayoutParams();
            layoutParams20.height = iA;
            linearLayout5.setLayoutParams(layoutParams20);
        }
        linearLayout5.setBackgroundResource(R.drawable.b0r);
        er3.a.h();
        linearLayout5.setOrientation(0);
        SnsMethodCalculate.markStartTimeMs("setAdTagLayout", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        eVar.f385668f = linearLayout5;
        SnsMethodCalculate.markEndTimeMs("setAdTagLayout", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        WeImageView weImageView = new WeImageView(linearLayout5.getContext());
        linearLayout5.addView(weImageView);
        weImageView.setId(R.id.f39381k0);
        int iA2 = er3.b.a(9);
        if (weImageView.getLayoutParams() == null) {
            er3.a.l();
            weImageView.setLayoutParams(new ViewGroup.MarginLayoutParams(iA2, -2));
        } else {
            ViewGroup.LayoutParams layoutParams21 = weImageView.getLayoutParams();
            layoutParams21.width = iA2;
            weImageView.setLayoutParams(layoutParams21);
        }
        int iA3 = er3.b.a(12);
        if (weImageView.getLayoutParams() == null) {
            er3.a.l();
            weImageView.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, iA3));
        } else {
            ViewGroup.LayoutParams layoutParams22 = weImageView.getLayoutParams();
            layoutParams22.height = iA3;
            weImageView.setLayoutParams(layoutParams22);
        }
        weImageView.setImageResource(R.raw.album_advertise_lbs_info_icon);
        int iD = er3.a.d();
        ViewGroup.LayoutParams layoutParams23 = weImageView.getLayoutParams();
        LinearLayout.LayoutParams layoutParams24 = layoutParams23 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams23 : null;
        if (layoutParams24 != null) {
            layoutParams24.gravity = iD;
        } else {
            ViewGroup.LayoutParams layoutParams25 = weImageView.getLayoutParams();
            FrameLayout.LayoutParams layoutParams26 = layoutParams25 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams25 : null;
            if (layoutParams26 != null) {
                layoutParams26.gravity = iD;
            }
        }
        int iA4 = er3.b.a(3);
        ViewGroup.LayoutParams layoutParams27 = weImageView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams27 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams27 : null;
        if (marginLayoutParams3 != null) {
            marginLayoutParams3.rightMargin = iA4;
        }
        int iA5 = er3.b.a(5);
        ViewGroup.LayoutParams layoutParams28 = weImageView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams28 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams28 : null;
        if (marginLayoutParams4 != null) {
            marginLayoutParams4.leftMargin = iA5;
        }
        er3.a.c();
        weImageView.setVisibility(8);
        SnsMethodCalculate.markStartTimeMs("setAdTagLbsIcon", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        eVar.f385669g = weImageView;
        SnsMethodCalculate.markEndTimeMs("setAdTagLbsIcon", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        TextView textView = new TextView(linearLayout5.getContext());
        linearLayout5.addView(textView);
        textView.setId(R.id.f39378jx);
        er3.a.l();
        if (textView.getLayoutParams() == null) {
            er3.a.l();
            i16 = -2;
            textView.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        } else {
            i16 = -2;
            ViewGroup.LayoutParams layoutParams29 = textView.getLayoutParams();
            layoutParams29.width = -2;
            textView.setLayoutParams(layoutParams29);
        }
        er3.a.l();
        if (textView.getLayoutParams() == null) {
            er3.a.l();
            textView.setLayoutParams(new ViewGroup.MarginLayoutParams(i16, i16));
        } else {
            ViewGroup.LayoutParams layoutParams30 = textView.getLayoutParams();
            layoutParams30.height = i16;
            textView.setLayoutParams(layoutParams30);
        }
        textView.setMaxWidth(is4.a.f(textView.getContext(), R.dimen.f36598f7));
        int iD2 = er3.a.d();
        ViewGroup.LayoutParams layoutParams31 = textView.getLayoutParams();
        LinearLayout.LayoutParams layoutParams32 = layoutParams31 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams31 : null;
        if (layoutParams32 != null) {
            layoutParams32.gravity = iD2;
        } else {
            ViewGroup.LayoutParams layoutParams33 = textView.getLayoutParams();
            FrameLayout.LayoutParams layoutParams34 = layoutParams33 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams33 : null;
            if (layoutParams34 != null) {
                layoutParams34.gravity = iD2;
            }
        }
        int iA6 = er3.b.a(7);
        ViewGroup.LayoutParams layoutParams35 = textView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams35 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams35 : null;
        if (marginLayoutParams5 != null) {
            marginLayoutParams5.leftMargin = iA6;
        }
        textView.setSingleLine(true);
        textView.setEllipsize(er3.a.b());
        textView.setTextColor(is4.a.d(textView.getContext(), R.color.a5z));
        textView.setTextSize(0, j(R.dimen.f36741j9));
        SnsMethodCalculate.markStartTimeMs("setAdTagText", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        eVar.f385670h = textView;
        SnsMethodCalculate.markEndTimeMs("setAdTagText", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        WeImageView weImageView2 = new WeImageView(linearLayout5.getContext());
        linearLayout5.addView(weImageView2);
        weImageView2.setId(R.id.f39379jy);
        int iA7 = er3.b.a(9);
        if (weImageView2.getLayoutParams() == null) {
            er3.a.l();
            weImageView2.setLayoutParams(new ViewGroup.MarginLayoutParams(iA7, -2));
        } else {
            ViewGroup.LayoutParams layoutParams36 = weImageView2.getLayoutParams();
            layoutParams36.width = iA7;
            weImageView2.setLayoutParams(layoutParams36);
        }
        int iA8 = er3.b.a(5);
        if (weImageView2.getLayoutParams() == null) {
            er3.a.l();
            weImageView2.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, iA8));
        } else {
            ViewGroup.LayoutParams layoutParams37 = weImageView2.getLayoutParams();
            layoutParams37.height = iA8;
            weImageView2.setLayoutParams(layoutParams37);
        }
        int iA9 = er3.b.a(4);
        ViewGroup.LayoutParams layoutParams38 = weImageView2.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams6 = layoutParams38 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams38 : null;
        if (marginLayoutParams6 != null) {
            marginLayoutParams6.leftMargin = iA9;
        }
        int iA10 = er3.b.a(5);
        ViewGroup.LayoutParams layoutParams39 = weImageView2.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams7 = layoutParams39 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams39 : null;
        if (marginLayoutParams7 != null) {
            marginLayoutParams7.rightMargin = iA10;
        }
        int iD3 = er3.a.d();
        ViewGroup.LayoutParams layoutParams40 = weImageView2.getLayoutParams();
        LinearLayout.LayoutParams layoutParams41 = layoutParams40 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams40 : null;
        if (layoutParams41 != null) {
            layoutParams41.gravity = iD3;
        } else {
            ViewGroup.LayoutParams layoutParams42 = weImageView2.getLayoutParams();
            FrameLayout.LayoutParams layoutParams43 = layoutParams42 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams42 : null;
            if (layoutParams43 != null) {
                layoutParams43.gravity = iD3;
            }
        }
        weImageView2.setImageResource(R.raw.icon_arrow_light);
        weImageView2.setIconColor(is4.a.d(weImageView2.getContext(), R.color.a4p));
        SnsMethodCalculate.markStartTimeMs("setAdTagArrowIcon", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        eVar.f385671i = weImageView2;
        SnsMethodCalculate.markEndTimeMs("setAdTagArrowIcon", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        SnsMethodCalculate.markEndTimeMs("buildAdTagView", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider");
        linearLayout4.addView(linearLayout5);
        ViewStub viewStub = new ViewStub(linearLayout3.getContext());
        linearLayout3.addView(viewStub);
        er3.a.i();
        if (viewStub.getLayoutParams() == null) {
            er3.a.l();
            viewStub.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        } else {
            ViewGroup.LayoutParams layoutParams44 = viewStub.getLayoutParams();
            layoutParams44.width = -1;
            viewStub.setLayoutParams(layoutParams44);
        }
        er3.a.l();
        if (viewStub.getLayoutParams() == null) {
            er3.a.l();
            viewStub.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        } else {
            ViewGroup.LayoutParams layoutParams45 = viewStub.getLayoutParams();
            layoutParams45.height = -2;
            viewStub.setLayoutParams(layoutParams45);
        }
        SnsMethodCalculate.markStartTimeMs("getSmallerPadding", "com.tencent.mm.plugin.sns.ad.improve.base.AdItemLayoutAttribute");
        int iIntValue = ((Number) ((n) this.f385657d).getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getSmallerPadding", "com.tencent.mm.plugin.sns.ad.improve.base.AdItemLayoutAttribute");
        ViewGroup.LayoutParams layoutParams46 = viewStub.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams8 = layoutParams46 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams46 : null;
        if (marginLayoutParams8 != null) {
            marginLayoutParams8.topMargin = iIntValue;
        }
        ViewGroup.LayoutParams layoutParams47 = viewStub.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams9 = layoutParams47 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams47 : null;
        if (marginLayoutParams9 != null) {
            marginLayoutParams9.rightMargin = i27;
        }
        SnsMethodCalculate.markStartTimeMs("setContentTextStub", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        eVar.f385666d = viewStub;
        SnsMethodCalculate.markEndTimeMs("setContentTextStub", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        FrameLayout frameLayout2 = new FrameLayout(linearLayout3.getContext());
        linearLayout3.addView(frameLayout2);
        er3.a.i();
        if (frameLayout2.getLayoutParams() == null) {
            er3.a.l();
            frameLayout2.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        } else {
            ViewGroup.LayoutParams layoutParams48 = frameLayout2.getLayoutParams();
            layoutParams48.width = -1;
            frameLayout2.setLayoutParams(layoutParams48);
        }
        er3.a.l();
        if (frameLayout2.getLayoutParams() == null) {
            er3.a.l();
            frameLayout2.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        } else {
            ViewGroup.LayoutParams layoutParams49 = frameLayout2.getLayoutParams();
            layoutParams49.height = -2;
            frameLayout2.setLayoutParams(layoutParams49);
        }
        SnsMethodCalculate.markStartTimeMs("getSmallestPadding", "com.tencent.mm.plugin.sns.ad.improve.base.AdItemLayoutAttribute");
        int iIntValue2 = ((Number) ((n) this.f385658e).getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getSmallestPadding", "com.tencent.mm.plugin.sns.ad.improve.base.AdItemLayoutAttribute");
        ViewGroup.LayoutParams layoutParams50 = frameLayout2.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams10 = layoutParams50 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams50 : null;
        if (marginLayoutParams10 != null) {
            marginLayoutParams10.bottomMargin = iIntValue2;
        }
        SnsMethodCalculate.markStartTimeMs("getMiddlePadding", "com.tencent.mm.plugin.sns.ad.improve.base.AdItemLayoutAttribute");
        int iIntValue3 = ((Number) ((n) this.f385659f).getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getMiddlePadding", "com.tencent.mm.plugin.sns.ad.improve.base.AdItemLayoutAttribute");
        ViewGroup.LayoutParams layoutParams51 = frameLayout2.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams11 = layoutParams51 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams51 : null;
        if (marginLayoutParams11 != null) {
            marginLayoutParams11.topMargin = iIntValue3;
        }
        ViewGroup.LayoutParams layoutParams52 = frameLayout2.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams12 = layoutParams52 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams52 : null;
        if (marginLayoutParams12 != null) {
            marginLayoutParams12.rightMargin = i27;
        }
        SnsMethodCalculate.markStartTimeMs("setMediaContainer", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        eVar.f385672j = frameLayout2;
        SnsMethodCalculate.markEndTimeMs("setMediaContainer", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        LinearLayout linearLayout6 = new LinearLayout(linearLayout3.getContext());
        linearLayout3.addView(linearLayout6);
        er3.a.i();
        if (linearLayout6.getLayoutParams() == null) {
            er3.a.l();
            linearLayout6.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        } else {
            ViewGroup.LayoutParams layoutParams53 = linearLayout6.getLayoutParams();
            layoutParams53.width = -1;
            linearLayout6.setLayoutParams(layoutParams53);
        }
        er3.a.l();
        if (linearLayout6.getLayoutParams() == null) {
            er3.a.l();
            linearLayout6.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        } else {
            ViewGroup.LayoutParams layoutParams54 = linearLayout6.getLayoutParams();
            layoutParams54.height = -2;
            linearLayout6.setLayoutParams(layoutParams54);
        }
        ViewGroup.LayoutParams layoutParams55 = linearLayout6.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams13 = layoutParams55 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams55 : null;
        if (marginLayoutParams13 != null) {
            marginLayoutParams13.rightMargin = i27;
        }
        SnsMethodCalculate.markStartTimeMs("setSubContentContainer", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        eVar.f385673k = linearLayout6;
        SnsMethodCalculate.markEndTimeMs("setSubContentContainer", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        er3.a.c();
        linearLayout6.setVisibility(8);
        ViewStub viewStub2 = new ViewStub(linearLayout3.getContext());
        linearLayout3.addView(viewStub2);
        er3.a.l();
        if (viewStub2.getLayoutParams() == null) {
            er3.a.l();
            i17 = -2;
            viewStub2.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        } else {
            i17 = -2;
            ViewGroup.LayoutParams layoutParams56 = viewStub2.getLayoutParams();
            layoutParams56.width = -2;
            viewStub2.setLayoutParams(layoutParams56);
        }
        er3.a.l();
        if (viewStub2.getLayoutParams() == null) {
            er3.a.l();
            viewStub2.setLayoutParams(new ViewGroup.MarginLayoutParams(i17, i17));
        } else {
            ViewGroup.LayoutParams layoutParams57 = viewStub2.getLayoutParams();
            layoutParams57.height = i17;
            viewStub2.setLayoutParams(layoutParams57);
        }
        SnsMethodCalculate.markStartTimeMs("getNormalPadding", "com.tencent.mm.plugin.sns.ad.improve.base.AdItemLayoutAttribute");
        int iIntValue4 = ((Number) ((n) this.f385655b).getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getNormalPadding", "com.tencent.mm.plugin.sns.ad.improve.base.AdItemLayoutAttribute");
        ViewGroup.LayoutParams layoutParams58 = viewStub2.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams14 = layoutParams58 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams58 : null;
        if (marginLayoutParams14 != null) {
            marginLayoutParams14.topMargin = iIntValue4;
        }
        int iF = f();
        ViewGroup.LayoutParams layoutParams59 = viewStub2.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams15 = layoutParams59 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams59 : null;
        if (marginLayoutParams15 != null) {
            marginLayoutParams15.bottomMargin = iF;
        }
        ViewGroup.LayoutParams layoutParams60 = viewStub2.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams16 = layoutParams60 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams60 : null;
        if (marginLayoutParams16 != null) {
            marginLayoutParams16.rightMargin = i27;
        }
        SnsMethodCalculate.markStartTimeMs("setLinkViewLayoutStub", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        eVar.f385677o = viewStub2;
        SnsMethodCalculate.markEndTimeMs("setLinkViewLayoutStub", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        ViewStub viewStub3 = new ViewStub(linearLayout3.getContext());
        linearLayout3.addView(viewStub3);
        er3.a.l();
        if (viewStub3.getLayoutParams() == null) {
            er3.a.l();
            i18 = -2;
            viewStub3.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        } else {
            i18 = -2;
            ViewGroup.LayoutParams layoutParams61 = viewStub3.getLayoutParams();
            layoutParams61.width = -2;
            viewStub3.setLayoutParams(layoutParams61);
        }
        er3.a.l();
        if (viewStub3.getLayoutParams() == null) {
            er3.a.l();
            viewStub3.setLayoutParams(new ViewGroup.MarginLayoutParams(i18, i18));
        } else {
            ViewGroup.LayoutParams layoutParams62 = viewStub3.getLayoutParams();
            layoutParams62.height = i18;
            viewStub3.setLayoutParams(layoutParams62);
        }
        int iF2 = f();
        ViewGroup.LayoutParams layoutParams63 = viewStub3.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams17 = layoutParams63 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams63 : null;
        if (marginLayoutParams17 != null) {
            marginLayoutParams17.topMargin = iF2;
        }
        ViewGroup.LayoutParams layoutParams64 = viewStub3.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams18 = layoutParams64 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams64 : null;
        if (marginLayoutParams18 != null) {
            marginLayoutParams18.rightMargin = i27;
        }
        SnsMethodCalculate.markStartTimeMs("setAddressViewStub", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        eVar.f385682t = viewStub3;
        SnsMethodCalculate.markEndTimeMs("setAddressViewStub", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        linearLayout3.addView(g(context, eVar));
        LinearLayout linearLayout7 = new LinearLayout(linearLayout.getContext());
        linearLayout.addView(linearLayout7);
        linearLayout7.setId(R.id.f39612qh);
        er3.a.i();
        if (linearLayout7.getLayoutParams() == null) {
            er3.a.l();
            linearLayout7.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        } else {
            ViewGroup.LayoutParams layoutParams65 = linearLayout7.getLayoutParams();
            layoutParams65.width = -1;
            linearLayout7.setLayoutParams(layoutParams65);
        }
        er3.a.l();
        if (linearLayout7.getLayoutParams() == null) {
            er3.a.l();
            linearLayout7.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        } else {
            ViewGroup.LayoutParams layoutParams66 = linearLayout7.getLayoutParams();
            layoutParams66.height = -2;
            linearLayout7.setLayoutParams(layoutParams66);
        }
        ViewGroup.LayoutParams layoutParams67 = linearLayout7.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams19 = layoutParams67 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams67 : null;
        if (marginLayoutParams19 != null) {
            marginLayoutParams19.leftMargin = this.f375267n;
        }
        int iF3 = is4.a.f(linearLayout7.getContext(), R.dimen.f36550dv);
        ViewGroup.LayoutParams layoutParams68 = linearLayout7.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams20 = layoutParams68 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams68 : null;
        if (marginLayoutParams20 != null) {
            marginLayoutParams20.topMargin = iF3;
        }
        ViewGroup.LayoutParams layoutParams69 = linearLayout7.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams21 = layoutParams69 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams69 : null;
        if (marginLayoutParams21 != null) {
            marginLayoutParams21.rightMargin = i27;
        }
        SnsMethodCalculate.markStartTimeMs("getBasicPaddingSize", "com.tencent.mm.plugin.sns.ad.improve.base.AdItemLayoutAttribute");
        int iIntValue5 = ((Number) ((n) this.f385660g).getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getBasicPaddingSize", "com.tencent.mm.plugin.sns.ad.improve.base.AdItemLayoutAttribute");
        ViewGroup.LayoutParams layoutParams70 = linearLayout7.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams22 = layoutParams70 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams70 : null;
        if (marginLayoutParams22 != null) {
            marginLayoutParams22.bottomMargin = iIntValue5;
        }
        er3.a.c();
        linearLayout7.setVisibility(8);
        SnsMethodCalculate.markStartTimeMs("setCommentContainer", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        eVar.f385685w = linearLayout7;
        SnsMethodCalculate.markEndTimeMs("setCommentContainer", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        linearLayout.setTag(R.id.qae, eVar);
        SnsMethodCalculate.markEndTimeMs("buildLayout", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider");
        return linearLayout;
    }

    public final View g(Context context, e eVar) throws Resources.NotFoundException {
        int i16;
        int i17;
        SnsMethodCalculate.markStartTimeMs("buildAdBottomBaseInfoView", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider");
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(R.id.afc);
        er3.a.i();
        if (frameLayout.getLayoutParams() == null) {
            er3.a.l();
            frameLayout.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        } else {
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            layoutParams.width = -1;
            frameLayout.setLayoutParams(layoutParams);
        }
        er3.a.l();
        if (frameLayout.getLayoutParams() == null) {
            er3.a.l();
            frameLayout.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        } else {
            ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
            layoutParams2.height = -2;
            frameLayout.setLayoutParams(layoutParams2);
        }
        int iF = f();
        ViewGroup.LayoutParams layoutParams3 = frameLayout.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = iF;
        }
        ViewGroup.LayoutParams layoutParams4 = frameLayout.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.rightMargin = this.f375266m;
        }
        eVar.getClass();
        SnsMethodCalculate.markStartTimeMs("setBottomBaseInfoLayout", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider$TimelineAdItemViewHolder");
        eVar.A = frameLayout;
        SnsMethodCalculate.markEndTimeMs("setBottomBaseInfoLayout", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider$TimelineAdItemViewHolder");
        int iJ = j(R.dimen.f36736j4);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        frameLayout.addView(linearLayout);
        er3.a.l();
        if (linearLayout.getLayoutParams() == null) {
            er3.a.l();
            linearLayout.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        } else {
            ViewGroup.LayoutParams layoutParams5 = linearLayout.getLayoutParams();
            layoutParams5.width = -2;
            linearLayout.setLayoutParams(layoutParams5);
        }
        er3.a.l();
        if (linearLayout.getLayoutParams() == null) {
            er3.a.l();
            linearLayout.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        } else {
            ViewGroup.LayoutParams layoutParams6 = linearLayout.getLayoutParams();
            layoutParams6.height = -2;
            linearLayout.setLayoutParams(layoutParams6);
        }
        int iF2 = er3.a.f();
        ViewGroup.LayoutParams layoutParams7 = linearLayout.getLayoutParams();
        LinearLayout.LayoutParams layoutParams8 = layoutParams7 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams7 : null;
        if (layoutParams8 != null) {
            layoutParams8.gravity = iF2;
        } else {
            ViewGroup.LayoutParams layoutParams9 = linearLayout.getLayoutParams();
            FrameLayout.LayoutParams layoutParams10 = layoutParams9 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams9 : null;
            if (layoutParams10 != null) {
                layoutParams10.gravity = iF2;
            }
        }
        int iA = er3.b.a(40);
        ViewGroup.LayoutParams layoutParams11 = linearLayout.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams11 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams11 : null;
        if (marginLayoutParams3 != null) {
            marginLayoutParams3.rightMargin = iA;
        }
        SnsMethodCalculate.markStartTimeMs("getGravity_bottom", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
        SnsMethodCalculate.markEndTimeMs("getGravity_bottom", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
        linearLayout.setGravity(er3.a.f223284g);
        er3.a.h();
        linearLayout.setOrientation(0);
        SnsMethodCalculate.markStartTimeMs("setTimeContainer", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        SnsMethodCalculate.markEndTimeMs("setTimeContainer", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        PLSysTextView pLSysTextView = new PLSysTextView(linearLayout.getContext());
        linearLayout.addView(pLSysTextView);
        pLSysTextView.setId(R.id.f39628qv);
        er3.a.l();
        if (pLSysTextView.getLayoutParams() == null) {
            er3.a.l();
            pLSysTextView.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        } else {
            ViewGroup.LayoutParams layoutParams12 = pLSysTextView.getLayoutParams();
            layoutParams12.width = -2;
            pLSysTextView.setLayoutParams(layoutParams12);
        }
        er3.a.l();
        if (pLSysTextView.getLayoutParams() == null) {
            er3.a.l();
            pLSysTextView.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        } else {
            ViewGroup.LayoutParams layoutParams13 = pLSysTextView.getLayoutParams();
            layoutParams13.height = -2;
            pLSysTextView.setLayoutParams(layoutParams13);
        }
        pLSysTextView.setSingleLine(true);
        SnsMethodCalculate.markStartTimeMs("getSnsWordColor", "com.tencent.mm.plugin.sns.ad.improve.base.AdItemLayoutAttribute");
        oh5.g gVar = this.f385662i;
        int iIntValue = ((Number) ((n) gVar).getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getSnsWordColor", "com.tencent.mm.plugin.sns.ad.improve.base.AdItemLayoutAttribute");
        pLSysTextView.setTextColor(iIntValue);
        float f16 = iJ;
        pLSysTextView.setTextSize(0, f16);
        SnsMethodCalculate.markStartTimeMs("setPublishTimeText", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        eVar.f385674l = pLSysTextView;
        SnsMethodCalculate.markEndTimeMs("setPublishTimeText", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        PLSysTextView pLSysTextView2 = new PLSysTextView(linearLayout.getContext());
        linearLayout.addView(pLSysTextView2);
        pLSysTextView2.setId(R.id.f39536o9);
        er3.a.l();
        if (pLSysTextView2.getLayoutParams() == null) {
            er3.a.l();
            pLSysTextView2.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        } else {
            ViewGroup.LayoutParams layoutParams14 = pLSysTextView2.getLayoutParams();
            layoutParams14.width = -2;
            pLSysTextView2.setLayoutParams(layoutParams14);
        }
        er3.a.l();
        if (pLSysTextView2.getLayoutParams() == null) {
            er3.a.l();
            pLSysTextView2.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        } else {
            ViewGroup.LayoutParams layoutParams15 = pLSysTextView2.getLayoutParams();
            layoutParams15.height = -2;
            pLSysTextView2.setLayoutParams(layoutParams15);
        }
        int iA2 = er3.b.a(10);
        ViewGroup.LayoutParams layoutParams16 = pLSysTextView2.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams16 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams16 : null;
        if (marginLayoutParams4 != null) {
            marginLayoutParams4.leftMargin = iA2;
        }
        SnsMethodCalculate.markStartTimeMs("getSnsLinkColor", "com.tencent.mm.plugin.sns.ad.improve.base.AdItemLayoutAttribute");
        int iIntValue2 = ((Number) ((n) this.f385661h).getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getSnsLinkColor", "com.tencent.mm.plugin.sns.ad.improve.base.AdItemLayoutAttribute");
        pLSysTextView2.setTextColor(iIntValue2);
        pLSysTextView2.setTextSize(0, f16);
        er3.a.c();
        pLSysTextView2.setVisibility(8);
        SnsMethodCalculate.markStartTimeMs("setSocialchainText", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        eVar.f385675m = pLSysTextView2;
        SnsMethodCalculate.markEndTimeMs("setSocialchainText", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        PLSysTextView pLSysTextView3 = new PLSysTextView(linearLayout.getContext());
        linearLayout.addView(pLSysTextView3);
        pLSysTextView3.setId(R.id.f39588pr);
        er3.a.l();
        if (pLSysTextView3.getLayoutParams() == null) {
            er3.a.l();
            i16 = -2;
            pLSysTextView3.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        } else {
            i16 = -2;
            ViewGroup.LayoutParams layoutParams17 = pLSysTextView3.getLayoutParams();
            layoutParams17.width = -2;
            pLSysTextView3.setLayoutParams(layoutParams17);
        }
        er3.a.l();
        if (pLSysTextView3.getLayoutParams() == null) {
            er3.a.l();
            pLSysTextView3.setLayoutParams(new ViewGroup.MarginLayoutParams(i16, i16));
        } else {
            ViewGroup.LayoutParams layoutParams18 = pLSysTextView3.getLayoutParams();
            layoutParams18.height = i16;
            pLSysTextView3.setLayoutParams(layoutParams18);
        }
        int iA3 = er3.b.a(10);
        ViewGroup.LayoutParams layoutParams19 = pLSysTextView3.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams19 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams19 : null;
        if (marginLayoutParams5 != null) {
            marginLayoutParams5.leftMargin = iA3;
        }
        pLSysTextView3.setEllipsize(er3.a.b());
        pLSysTextView3.setSingleLine(true);
        SnsMethodCalculate.markStartTimeMs("getSnsWordColor", "com.tencent.mm.plugin.sns.ad.improve.base.AdItemLayoutAttribute");
        int iIntValue3 = ((Number) ((n) gVar).getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getSnsWordColor", "com.tencent.mm.plugin.sns.ad.improve.base.AdItemLayoutAttribute");
        pLSysTextView3.setTextColor(iIntValue3);
        pLSysTextView3.setTextSize(0, f16);
        SnsMethodCalculate.markStartTimeMs("setAppNameText", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        eVar.f385676n = pLSysTextView3;
        SnsMethodCalculate.markEndTimeMs("setAppNameText", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        FrameLayout frameLayout2 = new FrameLayout(frameLayout.getContext());
        frameLayout.addView(frameLayout2);
        er3.a.l();
        if (frameLayout2.getLayoutParams() == null) {
            er3.a.l();
            i17 = -2;
            frameLayout2.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        } else {
            i17 = -2;
            ViewGroup.LayoutParams layoutParams20 = frameLayout2.getLayoutParams();
            layoutParams20.width = -2;
            frameLayout2.setLayoutParams(layoutParams20);
        }
        er3.a.l();
        if (frameLayout2.getLayoutParams() == null) {
            er3.a.l();
            frameLayout2.setLayoutParams(new ViewGroup.MarginLayoutParams(i17, i17));
        } else {
            ViewGroup.LayoutParams layoutParams21 = frameLayout2.getLayoutParams();
            layoutParams21.height = i17;
            frameLayout2.setLayoutParams(layoutParams21);
        }
        int iG = er3.a.g() | er3.a.f();
        ViewGroup.LayoutParams layoutParams22 = frameLayout2.getLayoutParams();
        LinearLayout.LayoutParams layoutParams23 = layoutParams22 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams22 : null;
        if (layoutParams23 != null) {
            layoutParams23.gravity = iG;
        } else {
            ViewGroup.LayoutParams layoutParams24 = frameLayout2.getLayoutParams();
            FrameLayout.LayoutParams layoutParams25 = layoutParams24 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams24 : null;
            if (layoutParams25 != null) {
                layoutParams25.gravity = iG;
            }
        }
        SnsMethodCalculate.markStartTimeMs("setCommentLikeContainer", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        SnsMethodCalculate.markEndTimeMs("setCommentLikeContainer", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        ImageView imageView = new ImageView(frameLayout2.getContext());
        frameLayout2.addView(imageView);
        imageView.setId(R.id.f39634r2);
        int iF3 = is4.a.f(imageView.getContext(), R.dimen.f36526d7);
        if (imageView.getLayoutParams() == null) {
            er3.a.l();
            imageView.setLayoutParams(new ViewGroup.MarginLayoutParams(iF3, -2));
        } else {
            ViewGroup.LayoutParams layoutParams26 = imageView.getLayoutParams();
            layoutParams26.width = iF3;
            imageView.setLayoutParams(layoutParams26);
        }
        int iA4 = er3.b.a(20);
        if (imageView.getLayoutParams() == null) {
            er3.a.l();
            imageView.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, iA4));
        } else {
            ViewGroup.LayoutParams layoutParams27 = imageView.getLayoutParams();
            layoutParams27.height = iA4;
            imageView.setLayoutParams(layoutParams27);
        }
        int iF4 = er3.a.f();
        ViewGroup.LayoutParams layoutParams28 = imageView.getLayoutParams();
        LinearLayout.LayoutParams layoutParams29 = layoutParams28 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams28 : null;
        if (layoutParams29 != null) {
            layoutParams29.gravity = iF4;
        } else {
            ViewGroup.LayoutParams layoutParams30 = imageView.getLayoutParams();
            FrameLayout.LayoutParams layoutParams31 = layoutParams30 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams30 : null;
            if (layoutParams31 != null) {
                layoutParams31.gravity = iF4;
            }
        }
        imageView.setBackground(null);
        String string = imageView.getContext().getString(R.string.j9n);
        o.f(string, "getString(...)");
        imageView.setContentDescription(string);
        imageView.setFocusable(false);
        imageView.setImageDrawable(lk.d(context, R.attr.f35242iu));
        SnsMethodCalculate.markStartTimeMs("setCommentLikeIcon", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        eVar.f385684v = imageView;
        SnsMethodCalculate.markEndTimeMs("setCommentLikeIcon", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        SnsMethodCalculate.markEndTimeMs("buildAdBottomBaseInfoView", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider");
        return frameLayout;
    }

    public final int h() {
        SnsMethodCalculate.markStartTimeMs("getAvatarRightMargin", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider");
        int iIntValue = ((Number) this.f375264k.getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getAvatarRightMargin", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider");
        return iIntValue;
    }

    public final int i() {
        SnsMethodCalculate.markStartTimeMs("getAvatarSize", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider");
        int iIntValue = ((Number) this.f375263j.getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getAvatarSize", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider");
        return iIntValue;
    }

    public final int j(int i16) {
        SnsMethodCalculate.markStartTimeMs("getSpecialTextSize", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider");
        int iMin = (int) Math.min(is4.a.f(a3.f181960a, i16) * is4.a.t(a3.f181960a), is4.a.p(a3.f181960a, i16));
        SnsMethodCalculate.markEndTimeMs("getSpecialTextSize", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider");
        return iMin;
    }

    public final void k(int i16, e eVar) {
        View view;
        ViewStub viewStub;
        LinearLayout linearLayout;
        ViewStub viewStub2;
        ViewStub viewStub3;
        View view2;
        SnsMethodCalculate.markStartTimeMs("resetElementsRightSpace", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider");
        if (eVar != null) {
            SnsMethodCalculate.markStartTimeMs("getNickLayout", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider$TimelineAdItemViewHolder");
            view = eVar.f375262z;
            SnsMethodCalculate.markEndTimeMs("getNickLayout", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider$TimelineAdItemViewHolder");
        } else {
            view = null;
        }
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.rightMargin = i16;
            }
        }
        if (eVar != null) {
            SnsMethodCalculate.markStartTimeMs("getContentTextStub", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
            viewStub = eVar.f385666d;
            SnsMethodCalculate.markEndTimeMs("getContentTextStub", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        } else {
            viewStub = null;
        }
        if (viewStub != null) {
            ViewGroup.LayoutParams layoutParams2 = viewStub.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.rightMargin = i16;
            }
        }
        AsyncNormalTextView asyncNormalTextViewF = eVar != null ? eVar.f() : null;
        if (asyncNormalTextViewF != null) {
            ViewGroup.LayoutParams layoutParams3 = asyncNormalTextViewF.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.rightMargin = i16;
            }
        }
        if (eVar != null) {
            SnsMethodCalculate.markStartTimeMs("getSubContentContainer", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
            linearLayout = eVar.f385673k;
            SnsMethodCalculate.markEndTimeMs("getSubContentContainer", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        } else {
            linearLayout = null;
        }
        if (linearLayout != null) {
            ViewGroup.LayoutParams layoutParams4 = linearLayout.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
            if (marginLayoutParams4 != null) {
                marginLayoutParams4.rightMargin = i16;
            }
        }
        if (eVar != null) {
            SnsMethodCalculate.markStartTimeMs("getLinkViewLayoutStub", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
            viewStub2 = eVar.f385677o;
            SnsMethodCalculate.markEndTimeMs("getLinkViewLayoutStub", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        } else {
            viewStub2 = null;
        }
        if (viewStub2 != null) {
            ViewGroup.LayoutParams layoutParams5 = viewStub2.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
            if (marginLayoutParams5 != null) {
                marginLayoutParams5.rightMargin = i16;
            }
        }
        View viewG = eVar != null ? eVar.g() : null;
        if (viewG != null) {
            ViewGroup.LayoutParams layoutParams6 = viewG.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams6 = layoutParams6 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams6 : null;
            if (marginLayoutParams6 != null) {
                marginLayoutParams6.rightMargin = i16;
            }
        }
        if (eVar != null) {
            SnsMethodCalculate.markStartTimeMs("getAddressViewStub", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
            viewStub3 = eVar.f385682t;
            SnsMethodCalculate.markEndTimeMs("getAddressViewStub", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        } else {
            viewStub3 = null;
        }
        if (viewStub3 != null) {
            ViewGroup.LayoutParams layoutParams7 = viewStub3.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams7 = layoutParams7 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams7 : null;
            if (marginLayoutParams7 != null) {
                marginLayoutParams7.rightMargin = i16;
            }
        }
        PLSysTextView pLSysTextViewB = eVar != null ? eVar.b() : null;
        if (pLSysTextViewB != null) {
            ViewGroup.LayoutParams layoutParams8 = pLSysTextViewB.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams8 = layoutParams8 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams8 : null;
            if (marginLayoutParams8 != null) {
                marginLayoutParams8.rightMargin = i16;
            }
        }
        if (eVar != null) {
            SnsMethodCalculate.markStartTimeMs("getBottomBaseInfoLayout", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider$TimelineAdItemViewHolder");
            view2 = eVar.A;
            SnsMethodCalculate.markEndTimeMs("getBottomBaseInfoLayout", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider$TimelineAdItemViewHolder");
        } else {
            view2 = null;
        }
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams9 = view2.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams9 = layoutParams9 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams9 : null;
            if (marginLayoutParams9 != null) {
                marginLayoutParams9.rightMargin = i16;
            }
        }
        SnsMethodCalculate.markEndTimeMs("resetElementsRightSpace", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider");
    }
}
