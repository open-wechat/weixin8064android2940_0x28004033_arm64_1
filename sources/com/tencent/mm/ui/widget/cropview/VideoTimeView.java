package com.tencent.mm.ui.widget.cropview;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import j55.e0;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0016\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\b\u0010\u0010\u0011B%\b\u0016\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0010\u0010\u0013R*\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00038\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/ui/widget/cropview/VideoTimeView;", "Landroid/widget/TextView;", "Lj55/e0;", "", "value", "d", "I", "getDuration", "()I", "setDuration", "(I)V", "duration", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class VideoTimeView extends TextView implements e0 {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public int duration;

    public VideoTimeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        new q3(Looper.getMainLooper());
        setTextSize(0, getContext().getResources().getDimension(R.dimen.f36443b3));
        setTextColor(getContext().getResources().getColor(R.color.f35393an));
        setBackgroundResource(R.drawable.f38167rg);
        int dimension = (int) getContext().getResources().getDimension(R.dimen.f36550dv);
        int dimension2 = (int) getContext().getResources().getDimension(R.dimen.f36462bl);
        setPadding(dimension, dimension2, dimension, dimension2);
    }

    public final String a(int i16) {
        if (i16 < 10) {
            return "0" + i16;
        }
        return i16 + "";
    }

    public final int getDuration() {
        return this.duration;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public final void setDuration(int i16) {
        this.duration = i16;
        setText(a(i16 / 60) + ':' + a(i16 % 60));
        StringBuilder sb6 = new StringBuilder("[setDuration] value=");
        sb6.append(i16);
        m2.j("MicroMsg.VideoTimeView", sb6.toString(), null);
    }

    public VideoTimeView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        new q3(Looper.getMainLooper());
        setTextSize(0, getContext().getResources().getDimension(R.dimen.f36443b3));
        setTextColor(getContext().getResources().getColor(R.color.f35393an));
        setBackgroundResource(R.drawable.f38167rg);
        int dimension = (int) getContext().getResources().getDimension(R.dimen.f36550dv);
        int dimension2 = (int) getContext().getResources().getDimension(R.dimen.f36462bl);
        setPadding(dimension, dimension2, dimension, dimension2);
    }
}
