package com.tencent.mm.plugin.sns.ui.widget;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class SnsCardAdTagListView extends LinearLayout {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f161004i = 0;

    /* renamed from: d, reason: collision with root package name */
    public final List f161005d;

    /* renamed from: e, reason: collision with root package name */
    public int f161006e;

    /* renamed from: f, reason: collision with root package name */
    public Activity f161007f;

    /* renamed from: g, reason: collision with root package name */
    public Context f161008g;

    /* renamed from: h, reason: collision with root package name */
    public volatile String f161009h;

    public SnsCardAdTagListView(Context context) {
        super(context);
        this.f161005d = new ArrayList();
    }

    public void a(List list) throws Resources.NotFoundException {
        String str;
        int iA;
        int iA2;
        View viewInflate;
        SnsMethodCalculate.markStartTimeMs("addTag", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView");
        if (list != null) {
            int i16 = 0;
            while (i16 < list.size()) {
                boolean z16 = i16 != 0;
                com.tencent.mm.plugin.sns.storage.k kVar = (com.tencent.mm.plugin.sns.storage.k) list.get(i16);
                SnsMethodCalculate.markStartTimeMs("addTag", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView");
                if (kVar == null) {
                    SnsMethodCalculate.markEndTimeMs("addTag", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView");
                } else {
                    String str2 = kVar.f156303a;
                    int color = getContext().getResources().getColor(R.color.FG_1);
                    int color2 = getContext().getResources().getColor(R.color.a5d);
                    if (oj.C()) {
                        str = kVar.f156305c;
                        iA = bv3.c0.a(kVar.f156309g, color);
                        iA2 = bv3.c0.a(kVar.f156307e, color2);
                    } else {
                        str = kVar.f156304b;
                        iA = bv3.c0.a(kVar.f156308f, color);
                        iA2 = bv3.c0.a(kVar.f156306d, color2);
                    }
                    if (x8.K0(str2)) {
                        SnsMethodCalculate.markEndTimeMs("addTag", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView");
                    } else {
                        Context context = this.f161008g;
                        if (context != null) {
                            viewInflate = ad.b(context).inflate(R.layout.f44052ci, (ViewGroup) null);
                        } else {
                            Activity activity = this.f161007f;
                            viewInflate = activity != null ? activity.getLayoutInflater().inflate(R.layout.f44052ci, (ViewGroup) null) : null;
                        }
                        if (viewInflate == null) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCardTagListView", "error in tagview inflate", null);
                            SnsMethodCalculate.markEndTimeMs("addTag", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView");
                        } else {
                            viewInflate.getBackground().setColorFilter(iA2, PorterDuff.Mode.SRC);
                            TextView textView = (TextView) viewInflate.findViewById(R.id.b7l);
                            WeImageView weImageView = (WeImageView) viewInflate.findViewById(R.id.b7j);
                            weImageView.setVisibility(8);
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                            if (z16) {
                                layoutParams.leftMargin = this.f161006e;
                            }
                            textView.setText(str2);
                            textView.setTextColor(iA);
                            if (!x8.K0(str)) {
                                SnsMethodCalculate.markStartTimeMs("loadTagIcon", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView");
                                if (!TextUtils.equals((String) weImageView.getTag(R.id.n1z), str)) {
                                    weImageView.setImageDrawable(null);
                                    SnsMethodCalculate.markStartTimeMs("loadImage", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagUtils");
                                    if (TextUtils.isEmpty(str)) {
                                        SnsMethodCalculate.markEndTimeMs("loadImage", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagUtils");
                                    } else {
                                        weImageView.hashCode();
                                        weImageView.setTag(R.id.n1z, str);
                                        mx3.t0.a(str, false, 41, 0, new f1(weImageView, str, textView));
                                        SnsMethodCalculate.markEndTimeMs("loadImage", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagUtils");
                                    }
                                }
                                SnsMethodCalculate.markEndTimeMs("loadTagIcon", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView");
                            }
                            addView(viewInflate, layoutParams);
                            ((ArrayList) this.f161005d).add(viewInflate);
                            SnsMethodCalculate.markEndTimeMs("addTag", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView");
                        }
                    }
                }
                i16++;
            }
        }
        SnsMethodCalculate.markEndTimeMs("addTag", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView");
    }

    public String getOriginSnsId() {
        SnsMethodCalculate.markStartTimeMs("getOriginSnsId", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView");
        String str = this.f161009h;
        SnsMethodCalculate.markEndTimeMs("getOriginSnsId", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView");
        return str;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        List list;
        SnsMethodCalculate.markStartTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView");
        super.onMeasure(i16, i17);
        int i18 = 0;
        int measuredWidth = 0;
        while (true) {
            list = this.f161005d;
            if (i18 >= ((ArrayList) list).size()) {
                break;
            }
            if (i18 > 0) {
                measuredWidth += this.f161006e;
            }
            if (measuredWidth >= getMeasuredWidth()) {
                i18--;
                break;
            }
            measuredWidth += ((View) ((ArrayList) list).get(i18)).getMeasuredWidth();
            if (measuredWidth >= getMeasuredWidth()) {
                break;
            } else {
                i18++;
            }
        }
        if (i18 >= 0 && i18 < ((ArrayList) list).size()) {
            View view = (View) ((ArrayList) list).get(i18);
            TextView textView = (TextView) view.findViewById(R.id.b7l);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            getViewTreeObserver().addOnPreDrawListener(new e1(this, textView, view));
            while (true) {
                i18++;
                if (i18 >= ((ArrayList) list).size()) {
                    break;
                }
                removeView((View) ((ArrayList) list).get(i18));
                ((ArrayList) list).remove(i18);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView");
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        SnsMethodCalculate.markStartTimeMs("removeAllViews", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView");
        super.removeAllViews();
        ((ArrayList) this.f161005d).clear();
        SnsMethodCalculate.markEndTimeMs("removeAllViews", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView");
    }

    public void setActivityContext(Activity activity) {
        SnsMethodCalculate.markStartTimeMs("setActivityContext", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView");
        this.f161007f = activity;
        SnsMethodCalculate.markEndTimeMs("setActivityContext", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView");
    }

    public void setContext(Context context) {
        SnsMethodCalculate.markStartTimeMs("setContext", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView");
        this.f161008g = context;
        SnsMethodCalculate.markEndTimeMs("setContext", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView");
    }

    public void setOriginSnsId(String str) {
        SnsMethodCalculate.markStartTimeMs("setOriginSnsId", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView");
        this.f161009h = str;
        SnsMethodCalculate.markEndTimeMs("setOriginSnsId", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView");
    }

    public void setTagSpace(int i16) {
        SnsMethodCalculate.markStartTimeMs("setTagSpace", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView");
        this.f161006e = i16;
        SnsMethodCalculate.markEndTimeMs("setTagSpace", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView");
    }

    public SnsCardAdTagListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f161005d = new ArrayList();
    }

    public SnsCardAdTagListView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f161005d = new ArrayList();
    }
}
