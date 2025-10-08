package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public class RichTextImageView extends LinearLayout {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f156875n = 0;

    /* renamed from: d, reason: collision with root package name */
    public final Activity f156876d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f156877e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f156878f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f156879g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f156880h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f156881i;

    /* renamed from: m, reason: collision with root package name */
    public String f156882m;

    public RichTextImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f156881i = false;
        Activity activity = (Activity) context;
        this.f156876d = activity;
        SnsMethodCalculate.markStartTimeMs("iniViews", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
        View viewInflate = View.inflate(activity, R.layout.ctc, this);
        this.f156878f = (TextView) viewInflate.findViewById(R.id.m4o);
        this.f156877e = (TextView) viewInflate.findViewById(R.id.odj);
        this.f156879g = (TextView) viewInflate.findViewById(R.id.aw5);
        this.f156880h = (ImageView) viewInflate.findViewById(R.id.h9t);
        SnsMethodCalculate.markEndTimeMs("iniViews", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
    }

    public ImageView getImageView() {
        SnsMethodCalculate.markStartTimeMs("getImageView", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
        ImageView imageView = this.f156880h;
        SnsMethodCalculate.markEndTimeMs("getImageView", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
        return imageView;
    }

    public TextView getTitle() {
        SnsMethodCalculate.markStartTimeMs("getTitle", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
        TextView textView = this.f156877e;
        SnsMethodCalculate.markEndTimeMs("getTitle", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
        return textView;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
        super.onLayout(z16, i16, i17, i18, i19);
        if (!this.f156881i) {
            SnsMethodCalculate.markEndTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
            return;
        }
        if (this.f156882m == null) {
            SnsMethodCalculate.markEndTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
            return;
        }
        this.f156878f.getHeight();
        this.f156878f.getLineHeight();
        int height = this.f156878f.getHeight() / this.f156878f.getLineHeight();
        int lineCount = this.f156878f.getLineCount();
        Rect rect = new Rect();
        int i26 = 0;
        int iHeight = 0;
        while (i26 < height) {
            try {
                this.f156878f.getLineBounds(i26, rect);
                iHeight += rect.height();
                if (iHeight > this.f156878f.getHeight()) {
                    break;
                } else {
                    i26++;
                }
            } catch (IndexOutOfBoundsException unused) {
            }
        }
        if (lineCount >= i26 && this.f156881i) {
            if (i26 < 1) {
                i26 = 1;
            }
            int lineVisibleEnd = this.f156878f.getLayout().getLineVisibleEnd(i26 - 1);
            StringBuilder sb6 = new StringBuilder("bottomH:");
            sb6.append(this.f156879g.getHeight());
            sb6.append("length");
            String str = this.f156882m;
            sb6.append(str.substring(lineVisibleEnd, str.length()).length());
            com.tencent.mm.sdk.platformtools.m2.e("test", sb6.toString(), null);
            com.tencent.mm.sdk.platformtools.m2.e("test", "bottomH:" + this.f156879g.getHeight(), null);
            if (this.f156879g.getText().length() > 0) {
                this.f156879g.setVisibility(0);
                this.f156881i = false;
                new com.tencent.mm.sdk.platformtools.q3().post(new f8(this, lineVisibleEnd));
            }
            com.tencent.mm.sdk.platformtools.m2.e("test", "bottom:" + i19 + "   mesH:" + this.f156879g.getMeasuredHeight(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
    }

    public void setImage(int i16) {
        SnsMethodCalculate.markStartTimeMs("setImage", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
        this.f156880h.setImageResource(i16);
        SnsMethodCalculate.markEndTimeMs("setImage", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
    }

    public void setText(String str) {
        SnsMethodCalculate.markStartTimeMs("setText", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
        this.f156881i = true;
        if (str == null) {
            str = "";
        }
        this.f156882m = str;
        this.f156878f.setText(str);
        requestLayout();
        SnsMethodCalculate.markEndTimeMs("setText", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
    }

    public void setTitle(String str) {
        SnsMethodCalculate.markStartTimeMs("setTitle", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
        this.f156877e.setText(str);
        SnsMethodCalculate.markEndTimeMs("setTitle", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
    }

    public void setImage(Bitmap bitmap) {
        SnsMethodCalculate.markStartTimeMs("setImage", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
        this.f156880h.setImageBitmap(bitmap);
        SnsMethodCalculate.markEndTimeMs("setImage", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
    }
}
