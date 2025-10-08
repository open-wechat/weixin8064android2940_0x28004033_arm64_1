package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class PreviewContactView extends LinearLayout {

    /* renamed from: d */
    public final Context f156836d;

    /* renamed from: e */
    public TableLayout f156837e;

    /* renamed from: f */
    public List f156838f;

    /* renamed from: g */
    public final Map f156839g;

    /* renamed from: h */
    public final Map f156840h;

    /* renamed from: i */
    public int f156841i;

    /* renamed from: m */
    public boolean f156842m;

    public PreviewContactView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f156838f = new ArrayList();
        this.f156839g = new HashMap();
        this.f156840h = new HashMap();
        this.f156841i = 5;
        this.f156842m = false;
        this.f156836d = context;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.PreviewContactView");
        this.f156837e = (TableLayout) LayoutInflater.from(context).inflate(R.layout.ct8, (ViewGroup) this, true).findViewById(R.id.cgi);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.PreviewContactView");
    }

    private TextView getEllipsizeTV() {
        SnsMethodCalculate.markStartTimeMs("getEllipsizeTV", "com.tencent.mm.plugin.sns.ui.PreviewContactView");
        TextView textView = new TextView(this.f156836d);
        TextView textView2 = (TextView) getRootView().findViewById(R.id.a5m);
        if (textView2 != null) {
            textView.setTextSize(0, textView2.getTextSize());
        }
        textView.setText("...");
        textView.setTextColor(getResources().getColor(R.color.su));
        SnsMethodCalculate.markEndTimeMs("getEllipsizeTV", "com.tencent.mm.plugin.sns.ui.PreviewContactView");
        return textView;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.PreviewContactView");
        super.onLayout(z16, i16, i17, i18, i19);
        if (!this.f156842m) {
            setList(this.f156838f);
            this.f156842m = true;
        }
        SnsMethodCalculate.markEndTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.PreviewContactView");
    }

    public void setImageClick(x7 x7Var) {
        SnsMethodCalculate.markStartTimeMs("setImageClick", "com.tencent.mm.plugin.sns.ui.PreviewContactView");
        SnsMethodCalculate.markEndTimeMs("setImageClick", "com.tencent.mm.plugin.sns.ui.PreviewContactView");
    }

    public void setLineNum(int i16) {
        SnsMethodCalculate.markStartTimeMs("setLineNum", "com.tencent.mm.plugin.sns.ui.PreviewContactView");
        this.f156841i = i16;
        setList(this.f156838f);
        SnsMethodCalculate.markEndTimeMs("setLineNum", "com.tencent.mm.plugin.sns.ui.PreviewContactView");
    }

    public void setList(List<String> list) {
        int i16;
        int width;
        List<String> list2 = list;
        SnsMethodCalculate.markStartTimeMs("setList", "com.tencent.mm.plugin.sns.ui.PreviewContactView");
        if (list2 == null) {
            SnsMethodCalculate.markEndTimeMs("setList", "com.tencent.mm.plugin.sns.ui.PreviewContactView");
            return;
        }
        this.f156838f = list2;
        if (this.f156837e.getChildCount() > 0) {
            this.f156837e.removeAllViews();
        }
        if (list.size() == 0) {
            SnsMethodCalculate.markEndTimeMs("setList", "com.tencent.mm.plugin.sns.ui.PreviewContactView");
            return;
        }
        int size = list.size();
        int i17 = 0;
        int i18 = 0;
        int i19 = -1;
        while (i17 < size) {
            SnsMethodCalculate.markStartTimeMs("getRow", "com.tencent.mm.plugin.sns.ui.PreviewContactView");
            HashMap map = (HashMap) this.f156840h;
            TableRow tableRow = (TableRow) map.get(Integer.valueOf(i18));
            Context context = this.f156836d;
            if (tableRow == null) {
                tableRow = new TableRow(context);
                map.put(Integer.valueOf(i18), tableRow);
            }
            SnsMethodCalculate.markEndTimeMs("getRow", "com.tencent.mm.plugin.sns.ui.PreviewContactView");
            tableRow.removeAllViews();
            int i26 = 0;
            while (i26 < this.f156841i && i17 < size) {
                SnsMethodCalculate.markStartTimeMs("getIV", "com.tencent.mm.plugin.sns.ui.PreviewContactView");
                HashMap map2 = (HashMap) this.f156839g;
                View viewInflate = (View) map2.get(Integer.valueOf(i17));
                if (viewInflate == null) {
                    viewInflate = View.inflate(context, R.layout.ct7, null);
                    map2.put(Integer.valueOf(i17), viewInflate);
                }
                SnsMethodCalculate.markEndTimeMs("getIV", "com.tencent.mm.plugin.sns.ui.PreviewContactView");
                String str = list2.get(i17);
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.hjz);
                imageView.setBackgroundDrawable(null);
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(imageView, str);
                viewInflate.setTag(0);
                viewInflate.setClickable(false);
                if (i19 == -1) {
                    SnsMethodCalculate.markStartTimeMs("calcTableRowCount", "com.tencent.mm.plugin.sns.ui.PreviewContactView");
                    if (viewInflate.getWidth() == 0) {
                        SnsMethodCalculate.markEndTimeMs("calcTableRowCount", "com.tencent.mm.plugin.sns.ui.PreviewContactView");
                        i16 = size;
                        width = -1;
                    } else {
                        this.f156842m = true;
                        TextView ellipsizeTV = getEllipsizeTV();
                        SnsMethodCalculate.markStartTimeMs("endTextWidth", "com.tencent.mm.plugin.sns.ui.PreviewContactView");
                        Rect rect = new Rect();
                        i16 = size;
                        ellipsizeTV.getPaint().getTextBounds("...", 0, 3, rect);
                        int iWidth = rect.width();
                        SnsMethodCalculate.markEndTimeMs("endTextWidth", "com.tencent.mm.plugin.sns.ui.PreviewContactView");
                        width = getWidth() / viewInflate.getWidth();
                        if (width != 5 && (getWidth() - (viewInflate.getWidth() * width)) - iWidth < 0) {
                            width--;
                        }
                        SnsMethodCalculate.markEndTimeMs("calcTableRowCount", "com.tencent.mm.plugin.sns.ui.PreviewContactView");
                    }
                    i19 = width;
                } else {
                    i16 = size;
                }
                if (i26 == i19) {
                    tableRow.addView(getEllipsizeTV());
                    i17 = i16;
                } else {
                    tableRow.addView(viewInflate);
                }
                i26++;
                i17++;
                list2 = list;
                size = i16;
            }
            this.f156837e.addView(tableRow);
            i18++;
            list2 = list;
            size = size;
        }
        SnsMethodCalculate.markEndTimeMs("setList", "com.tencent.mm.plugin.sns.ui.PreviewContactView");
    }
}
