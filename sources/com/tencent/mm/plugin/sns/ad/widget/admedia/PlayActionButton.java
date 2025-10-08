package com.tencent.mm.plugin.sns.ad.widget.admedia;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import hv3.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001fB\u001b\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u00a2\u0006\u0004\b\u001b\u0010\u001cB#\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u0006\u0010\u001d\u001a\u00020\b\u00a2\u0006\u0004\b\u001b\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R*\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0016\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00118F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015\u00a8\u0006 "}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/widget/admedia/PlayActionButton;", "Landroid/widget/RelativeLayout;", "Landroid/view/View;", "d", "Landroid/view/View;", "getActionImg", "()Landroid/view/View;", "actionImg", "", "value", "g", "I", "getState", "()I", "setState", "(I)V", "state", "", "getShowLoading", "()Z", "setShowLoading", "(Z)V", "showLoading", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "hv3/a", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class PlayActionButton extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final View actionImg;

    /* renamed from: e, reason: collision with root package name */
    public a f153530e;

    /* renamed from: f, reason: collision with root package name */
    public int f153531f;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public int state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayActionButton(Context context) {
        super(context);
        o.g(context, "context");
        this.actionImg = new View(getContext());
        this.f153531f = -1;
    }

    public final View getActionImg() {
        SnsMethodCalculate.markStartTimeMs("getActionImg", "com.tencent.mm.plugin.sns.ad.widget.admedia.PlayActionButton");
        SnsMethodCalculate.markEndTimeMs("getActionImg", "com.tencent.mm.plugin.sns.ad.widget.admedia.PlayActionButton");
        return this.actionImg;
    }

    public final boolean getShowLoading() {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("getShowLoading", "com.tencent.mm.plugin.sns.ad.widget.admedia.PlayActionButton");
        a aVar = this.f153530e;
        if (aVar != null) {
            SnsMethodCalculate.markStartTimeMs("isLoading", "com.tencent.mm.plugin.sns.ad.widget.admedia.PlayActionButton$AnimCircleView");
            z16 = aVar.f265336g;
            SnsMethodCalculate.markEndTimeMs("isLoading", "com.tencent.mm.plugin.sns.ad.widget.admedia.PlayActionButton$AnimCircleView");
        } else {
            z16 = false;
        }
        SnsMethodCalculate.markEndTimeMs("getShowLoading", "com.tencent.mm.plugin.sns.ad.widget.admedia.PlayActionButton");
        return z16;
    }

    public final int getState() {
        SnsMethodCalculate.markStartTimeMs("getState", "com.tencent.mm.plugin.sns.ad.widget.admedia.PlayActionButton");
        int i16 = this.state;
        SnsMethodCalculate.markEndTimeMs("getState", "com.tencent.mm.plugin.sns.ad.widget.admedia.PlayActionButton");
        return i16;
    }

    public final void setShowLoading(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setShowLoading", "com.tencent.mm.plugin.sns.ad.widget.admedia.PlayActionButton");
        a aVar = this.f153530e;
        if (aVar != null) {
            aVar.setLoading(z16);
        }
        SnsMethodCalculate.markEndTimeMs("setShowLoading", "com.tencent.mm.plugin.sns.ad.widget.admedia.PlayActionButton");
    }

    public final void setState(int i16) {
        SnsMethodCalculate.markStartTimeMs("setState", "com.tencent.mm.plugin.sns.ad.widget.admedia.PlayActionButton");
        this.state = i16;
        View view = this.actionImg;
        if (i16 == 1) {
            Drawable drawable = getContext().getDrawable(R.drawable.bux);
            if (drawable == null) {
                SnsMethodCalculate.markEndTimeMs("setState", "com.tencent.mm.plugin.sns.ad.widget.admedia.PlayActionButton");
                return;
            } else {
                drawable.setTint(this.f153531f);
                view.setBackground(drawable);
            }
        } else {
            Drawable drawable2 = getContext().getDrawable(R.drawable.buy);
            if (drawable2 == null) {
                SnsMethodCalculate.markEndTimeMs("setState", "com.tencent.mm.plugin.sns.ad.widget.admedia.PlayActionButton");
                return;
            } else {
                drawable2.setTint(this.f153531f);
                view.setBackground(drawable2);
            }
        }
        SnsMethodCalculate.markEndTimeMs("setState", "com.tencent.mm.plugin.sns.ad.widget.admedia.PlayActionButton");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayActionButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.actionImg = new View(getContext());
        this.f153531f = -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayActionButton(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.actionImg = new View(getContext());
        this.f153531f = -1;
    }
}
