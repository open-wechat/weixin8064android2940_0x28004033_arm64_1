package com.tencent.mm.plugin.radar.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TableLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/radar/ui/RadarSpecialTableLayout;", "Landroid/widget/TableLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-radar_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RadarSpecialTableLayout extends TableLayout {

    /* renamed from: d, reason: collision with root package name */
    public boolean f145789d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadarSpecialTableLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
    }

    @Override // android.widget.TableLayout, android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        int i26;
        int i27;
        boolean z17;
        if (this.f145789d || i17 >= 0) {
            i26 = i17;
            i27 = i19;
            z17 = false;
        } else {
            int i28 = i19 - i17;
            z17 = true;
            i27 = i28;
            i26 = 0;
        }
        this.f145789d = false;
        if (z17) {
            layout(i16, i26, i18, i27);
        } else {
            super.onLayout(z16, i16, i26, i18, i27);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadarSpecialTableLayout(Context context) {
        super(context);
        o.g(context, "context");
    }
}
