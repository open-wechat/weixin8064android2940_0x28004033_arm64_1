package wr3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.ui.SnsTextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pw;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import mx3.t0;
import nr3.s3;
import nr3.u4;
import qu3.i0;
import vr3.r;

/* loaded from: classes4.dex */
public final class n extends e {

    /* renamed from: b */
    public final Context f416817b;

    /* renamed from: c */
    public final vr3.n f416818c;

    /* renamed from: d */
    public final r f416819d;

    /* renamed from: e */
    public final vr3.p f416820e;

    /* renamed from: f */
    public final String f416821f;

    /* renamed from: g */
    public final int f416822g;

    /* renamed from: h */
    public final int f416823h;

    /* renamed from: i */
    public final int f416824i;

    public n(Context mContext, vr3.n mViewHolder, r mDataProvider, vr3.p mActionProvider) {
        kotlin.jvm.internal.o.g(mContext, "mContext");
        kotlin.jvm.internal.o.g(mViewHolder, "mViewHolder");
        kotlin.jvm.internal.o.g(mDataProvider, "mDataProvider");
        kotlin.jvm.internal.o.g(mActionProvider, "mActionProvider");
        this.f416817b = mContext;
        this.f416818c = mViewHolder;
        this.f416819d = mDataProvider;
        this.f416820e = mActionProvider;
        this.f416821f = "AdItemElement.LinkViewElement";
        this.f416822g = 1;
        this.f416823h = 2;
        this.f416824i = 3;
    }

    @Override // wr3.e
    public String a() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
        return "LinkViewElement";
    }

    @Override // wr3.e
    public void b() {
        SnsMethodCalculate.markStartTimeMs("setupListener", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
        View viewG = this.f416818c.g();
        if (viewG != null) {
            ur3.a aVar = (ur3.a) this.f416820e;
            aVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getLinkViewClickListener", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseActionProvider");
            com.tencent.mm.plugin.sns.ui.listener.i iVar = aVar.f375254a.f160248f;
            View.OnClickListener onClickListener = iVar != null ? iVar.f159814v : null;
            SnsMethodCalculate.markEndTimeMs("getLinkViewClickListener", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseActionProvider");
            viewG.setOnClickListener(onClickListener);
        }
        SnsMethodCalculate.markEndTimeMs("setupListener", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
    }

    @Override // wr3.e
    public void d() {
        SnsMethodCalculate.markStartTimeMs("updateAlways", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
        ADXml aDXmlB = ((ur3.b) this.f416819d).b();
        if (aDXmlB == null) {
            SnsMethodCalculate.markEndTimeMs("updateAlways", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
            return;
        }
        vr3.n nVar = this.f416818c;
        nVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getLinkViewPreIcon", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        ImageView imageView = nVar.f385679q;
        SnsMethodCalculate.markEndTimeMs("getLinkViewPreIcon", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        if (imageView == null) {
            SnsMethodCalculate.markEndTimeMs("updateAlways", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("getLinkViewText", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        SnsTextView snsTextView = nVar.f385680r;
        SnsMethodCalculate.markEndTimeMs("getLinkViewText", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        if (snsTextView == null) {
            SnsMethodCalculate.markEndTimeMs("updateAlways", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
            return;
        }
        imageView.setColorFilter(imageView.getContext().getResources().getColor(R.color.a5), PorterDuff.Mode.SRC_IN);
        if (g(aDXmlB)) {
            SnsMethodCalculate.markStartTimeMs("updateDownloadLinkStatus", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strF = f(this.f416817b, aDXmlB);
            CharSequence text = snsTextView.getText();
            String string = text != null ? text.toString() : null;
            if (string == null || string.length() == 0) {
                snsTextView.setText(strF);
            }
            AdClickActionInfo adClickActionInfo = aDXmlB.adActionLinkClickInfo;
            new pw(snsTextView, imageView, adClickActionInfo.B, adClickActionInfo.A, strF).execute(new Void[0]);
            m2.j(this.f416821f, "updateLinkViewDownloadStatus, cost=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
            SnsMethodCalculate.markEndTimeMs("updateDownloadLinkStatus", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
        }
        SnsMethodCalculate.markEndTimeMs("updateAlways", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
    }

    @Override // wr3.e
    public void e() throws Resources.NotFoundException {
        String str;
        ADInfo aDInfo;
        Context context;
        int i16;
        int i17;
        int i18;
        ViewStub viewStub;
        SnsMethodCalculate.markStartTimeMs("updateOnAdChanged", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
        ur3.b bVar = (ur3.b) this.f416819d;
        ADXml aDXmlB = bVar.b();
        if (aDXmlB == null) {
            SnsMethodCalculate.markEndTimeMs("updateOnAdChanged", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
            return;
        }
        ADInfo aDInfoA = bVar.a();
        if (aDInfoA == null) {
            SnsMethodCalculate.markEndTimeMs("updateOnAdChanged", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
            return;
        }
        int i19 = aDXmlB.adActionLinkHidden;
        vr3.n nVar = this.f416818c;
        if (i19 != 1) {
            SnsMethodCalculate.markStartTimeMs("checkInflateView", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
            nVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getLinkViewLayoutStub", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
            ViewStub viewStub2 = nVar.f385677o;
            SnsMethodCalculate.markEndTimeMs("getLinkViewLayoutStub", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
            View viewG = nVar.g();
            Context context2 = this.f416817b;
            if (viewG != null || viewStub2 == null) {
                str = "updateOnAdChanged";
                aDInfo = aDInfoA;
                context = context2;
            } else {
                SnsMethodCalculate.markStartTimeMs("buildLinkViewLayout", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider$Companion");
                kotlin.jvm.internal.o.g(context2, "context");
                int iA = er3.b.a(16);
                LinearLayout linearLayout = new LinearLayout(context2);
                linearLayout.setId(R.id.k2);
                er3.a.l();
                str = "updateOnAdChanged";
                if (linearLayout.getLayoutParams() == null) {
                    er3.a.l();
                    linearLayout.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
                } else {
                    ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                    layoutParams.width = -2;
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
                int iF = is4.a.f(linearLayout.getContext(), R.dimen.i_);
                ViewGroup.LayoutParams layoutParams3 = linearLayout.getLayoutParams();
                aDInfo = aDInfoA;
                context = context2;
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.topMargin = iF;
                }
                int iF2 = is4.a.f(linearLayout.getContext(), R.dimen.j3);
                ViewGroup.LayoutParams layoutParams4 = linearLayout.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.bottomMargin = iF2;
                }
                linearLayout.setBackgroundResource(R.drawable.b1h);
                linearLayout.setGravity(er3.a.f());
                er3.a.h();
                linearLayout.setOrientation(0);
                ImageView imageView = new ImageView(linearLayout.getContext());
                linearLayout.addView(imageView);
                imageView.setId(R.id.k3);
                if (imageView.getLayoutParams() == null) {
                    er3.a.l();
                    i16 = -2;
                    imageView.setLayoutParams(new ViewGroup.MarginLayoutParams(iA, -2));
                } else {
                    i16 = -2;
                    ViewGroup.LayoutParams layoutParams5 = imageView.getLayoutParams();
                    layoutParams5.width = iA;
                    imageView.setLayoutParams(layoutParams5);
                }
                if (imageView.getLayoutParams() == null) {
                    er3.a.l();
                    imageView.setLayoutParams(new ViewGroup.MarginLayoutParams(i16, iA));
                } else {
                    ViewGroup.LayoutParams layoutParams6 = imageView.getLayoutParams();
                    layoutParams6.height = iA;
                    imageView.setLayoutParams(layoutParams6);
                }
                SnsMethodCalculate.markStartTimeMs("setLinkViewPreIcon", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
                nVar.f385679q = imageView;
                SnsMethodCalculate.markEndTimeMs("setLinkViewPreIcon", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
                SnsTextView snsTextView = new SnsTextView(linearLayout.getContext());
                linearLayout.addView(snsTextView);
                snsTextView.setId(R.id.k4);
                er3.a.l();
                if (snsTextView.getLayoutParams() == null) {
                    er3.a.l();
                    i17 = -2;
                    snsTextView.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
                } else {
                    i17 = -2;
                    ViewGroup.LayoutParams layoutParams7 = snsTextView.getLayoutParams();
                    layoutParams7.width = -2;
                    snsTextView.setLayoutParams(layoutParams7);
                }
                er3.a.l();
                if (snsTextView.getLayoutParams() == null) {
                    er3.a.l();
                    snsTextView.setLayoutParams(new ViewGroup.MarginLayoutParams(i17, i17));
                } else {
                    ViewGroup.LayoutParams layoutParams8 = snsTextView.getLayoutParams();
                    layoutParams8.height = i17;
                    snsTextView.setLayoutParams(layoutParams8);
                }
                int iA2 = er3.b.a(4);
                ViewGroup.LayoutParams layoutParams9 = snsTextView.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams9 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams9 : null;
                if (marginLayoutParams3 != null) {
                    marginLayoutParams3.leftMargin = iA2;
                }
                snsTextView.setSingleLine(true);
                snsTextView.setIncludeFontPadding(false);
                snsTextView.setTextColor(is4.a.d(snsTextView.getContext(), R.color.a62));
                snsTextView.setTextSize(0, is4.a.p(a3.f181960a, R.dimen.a_i));
                SnsMethodCalculate.markStartTimeMs("setLinkViewText", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
                nVar.f385680r = snsTextView;
                SnsMethodCalculate.markEndTimeMs("setLinkViewText", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
                ImageView imageView2 = new ImageView(linearLayout.getContext());
                linearLayout.addView(imageView2);
                imageView2.setId(R.id.k1);
                if (imageView2.getLayoutParams() == null) {
                    er3.a.l();
                    i18 = -2;
                    imageView2.setLayoutParams(new ViewGroup.MarginLayoutParams(iA, -2));
                } else {
                    i18 = -2;
                    ViewGroup.LayoutParams layoutParams10 = imageView2.getLayoutParams();
                    layoutParams10.width = iA;
                    imageView2.setLayoutParams(layoutParams10);
                }
                if (imageView2.getLayoutParams() == null) {
                    er3.a.l();
                    imageView2.setLayoutParams(new ViewGroup.MarginLayoutParams(i18, iA));
                } else {
                    ViewGroup.LayoutParams layoutParams11 = imageView2.getLayoutParams();
                    layoutParams11.height = iA;
                    imageView2.setLayoutParams(layoutParams11);
                }
                int iA3 = er3.b.a(4);
                ViewGroup.LayoutParams layoutParams12 = imageView2.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams12 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams12 : null;
                if (marginLayoutParams4 != null) {
                    marginLayoutParams4.leftMargin = iA3;
                }
                SnsMethodCalculate.markStartTimeMs("getFitCenter", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
                SnsMethodCalculate.markEndTimeMs("getFitCenter", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
                imageView2.setScaleType(er3.a.f223279b);
                er3.a.c();
                imageView2.setVisibility(8);
                SnsMethodCalculate.markStartTimeMs("setLinkViewAfterIcon", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
                nVar.f385681s = imageView2;
                SnsMethodCalculate.markEndTimeMs("setLinkViewAfterIcon", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
                SnsMethodCalculate.markEndTimeMs("buildLinkViewLayout", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdBaseLayoutProvider$Companion");
                try {
                    ViewParent parent = viewStub2.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    int iIndexOfChild = viewGroup != null ? viewGroup.indexOfChild(viewStub2) : -1;
                    if (iIndexOfChild >= 0) {
                        if (viewGroup != null) {
                            viewGroup.removeViewInLayout(viewStub2);
                        }
                        ViewGroup.LayoutParams layoutParams13 = viewStub2.getLayoutParams();
                        if (layoutParams13 != null) {
                            if (viewGroup != null) {
                                viewGroup.addView(linearLayout, iIndexOfChild, layoutParams13);
                            }
                        } else if (viewGroup != null) {
                            viewGroup.addView(linearLayout, iIndexOfChild);
                        }
                    }
                    viewStub = null;
                } catch (Exception e16) {
                    viewStub = null;
                    m2.e("DSLComponents", "inflateWithView exp=" + e16, null);
                }
                SnsMethodCalculate.markStartTimeMs("setLinkViewLayout", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
                nVar.f385678p = linearLayout;
                SnsMethodCalculate.markEndTimeMs("setLinkViewLayout", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
                SnsMethodCalculate.markStartTimeMs("setLinkViewLayoutStub", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
                nVar.f385677o = viewStub;
                SnsMethodCalculate.markEndTimeMs("setLinkViewLayoutStub", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
            }
            SnsMethodCalculate.markEndTimeMs("checkInflateView", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
            View viewG2 = nVar.g();
            if (viewG2 != null) {
                viewG2.setTag(Long.valueOf(bVar.d()));
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewG2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/improve/base/elements/LinkViewElement", "updateOnAdChanged", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewG2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewG2, "com/tencent/mm/plugin/sns/ad/improve/base/elements/LinkViewElement", "updateOnAdChanged", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            SnsMethodCalculate.markStartTimeMs("getLinkViewPreIcon", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
            ImageView imageView3 = nVar.f385679q;
            SnsMethodCalculate.markEndTimeMs("getLinkViewPreIcon", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
            SnsMethodCalculate.markStartTimeMs("getLinkViewAfterIcon", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
            ImageView imageView4 = nVar.f385681s;
            SnsMethodCalculate.markEndTimeMs("getLinkViewAfterIcon", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
            SnsMethodCalculate.markStartTimeMs("getLinkViewText", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
            SnsTextView snsTextView2 = nVar.f385680r;
            SnsMethodCalculate.markEndTimeMs("getLinkViewText", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
            SnsMethodCalculate.markStartTimeMs("updateLinkText", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
            if (!g(aDXmlB)) {
                String strF = f(context, aDXmlB);
                if (snsTextView2 != null) {
                    snsTextView2.setText(strF);
                }
            }
            SnsMethodCalculate.markEndTimeMs("updateLinkText", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
            SnsMethodCalculate.markStartTimeMs("updateLinkIcon", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
            if (imageView4 != null) {
                imageView4.setTag("");
                if (imageView4.getVisibility() == 0) {
                    imageView4.setVisibility(4);
                }
            }
            if (imageView3 != null) {
                imageView3.setColorFilter(imageView3.getContext().getResources().getColor(R.color.a5), PorterDuff.Mode.SRC_IN);
            }
            if (aDInfo.isWeapp()) {
                h(imageView3, 0);
                if (aDXmlB.isNormalAd()) {
                    ADInfo aDInfo2 = aDInfo;
                    String str2 = aDInfo2.actionExtWeApp.f156217a;
                    if (imageView4 != null) {
                        s3.c(str2, imageView4, aDInfo2);
                    }
                }
            } else {
                boolean zH = u4.h(aDXmlB, aDInfo);
                int i26 = this.f416822g;
                if (zH) {
                    h(imageView3, i26);
                } else {
                    AdClickActionInfo adClickActionInfo = aDXmlB.adActionLinkClickInfo;
                    int i27 = this.f416823h;
                    if (adClickActionInfo == null) {
                        h(imageView3, i27);
                    } else if (u4.k(aDXmlB) || u4.i(aDXmlB.adActionLinkClickInfo) || u4.j(aDXmlB.adActionLinkClickInfo)) {
                        h(imageView3, i26);
                    } else if (aDXmlB.adActionLinkClickInfo.d()) {
                        h(imageView3, 0);
                    } else if (!aDXmlB.adActionLinkClickInfo.a()) {
                        if (i0.a(aDXmlB.adActionLinkClickInfo)) {
                            h(imageView3, this.f416824i);
                        } else {
                            h(imageView3, i27);
                        }
                    }
                }
            }
            String str3 = aDXmlB.adActionLinkIcon;
            String str4 = str3 == null ? "" : str3;
            if (!(str4.length() == 0)) {
                if (imageView3 != null) {
                    imageView3.setTag(str4);
                }
                t0.b("adId", str4, false, 41, 0, new m(imageView3, this));
            }
            SnsMethodCalculate.markEndTimeMs("updateLinkIcon", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
        } else {
            str = "updateOnAdChanged";
            View viewG3 = nVar.g();
            if (viewG3 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewG3, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/improve/base/elements/LinkViewElement", "updateOnAdChanged", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewG3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewG3, "com/tencent/mm/plugin/sns/ad/improve/base/elements/LinkViewElement", "updateOnAdChanged", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
    }

    public final String f(Context context, ADXml aDXml) {
        SnsMethodCalculate.markStartTimeMs("getLinkTextString", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
        if (aDXml == null) {
            String string = context.getString(R.string.j8v);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            SnsMethodCalculate.markEndTimeMs("getLinkTextString", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
            return string;
        }
        String strF = k2.f(a3.f181960a);
        String string2 = kotlin.jvm.internal.o.b("zh_CN", strF) ? aDXml.adActionLinkTitle_cn : (kotlin.jvm.internal.o.b("zh_TW", strF) || kotlin.jvm.internal.o.b("zh_HK", strF)) ? aDXml.adActionLinkTitle_tw : aDXml.adActionLinkTitle_en;
        if (string2 == null || string2.length() == 0) {
            string2 = aDXml.adActionLinkName;
        }
        if (string2 == null || string2.length() == 0) {
            string2 = context.getString(R.string.j8v);
        }
        kotlin.jvm.internal.o.d(string2);
        SnsMethodCalculate.markEndTimeMs("getLinkTextString", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
        return string2;
    }

    public final boolean g(ADXml aDXml) {
        SnsMethodCalculate.markStartTimeMs("isDownloadLink", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
        boolean z16 = ((aDXml != null ? aDXml.adActionLinkClickInfo : null) == null || aDXml.adCheckDownloadAppInfo == null || !aDXml.adActionLinkClickInfo.a()) ? false : true;
        SnsMethodCalculate.markEndTimeMs("isDownloadLink", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
        return z16;
    }

    public final void h(ImageView imageView, int i16) {
        SnsMethodCalculate.markStartTimeMs("setLinkPreIcon", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
        if (imageView != null) {
            if (i16 == 0) {
                imageView.setImageResource(R.raw.album_ad_link_tag_weapp_mini_program);
            } else if (i16 == this.f416822g) {
                imageView.setImageResource(R.raw.album_ad_finder_link);
            } else if (i16 == this.f416823h) {
                imageView.setImageResource(R.raw.album_advertise_link_icon);
            } else if (i16 == this.f416824i) {
                imageView.setImageResource(R.raw.sns_ad_tag_mini_shop_icon);
            }
        }
        SnsMethodCalculate.markEndTimeMs("setLinkPreIcon", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
    }
}
