package com.tencent.mm.plugin.location.ui.impl;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import com.tencent.tencentmap.mapsdk.map.TencentMap;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003\u0017\u0018\u0019B\u001d\b\u0007\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0010\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/mm/plugin/location/ui/impl/CustomIndoorPicker;", "Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "", "visibility", "Loh5/f0;", "setVisibility", "j2", "I", "getClickTimes", "()I", "setClickTimes", "(I)V", "clickTimes", "k2", "getShowTimes", "setShowTimes", "showTimes", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "com/tencent/mm/plugin/location/ui/impl/g", "com/tencent/mm/plugin/location/ui/impl/h", "com/tencent/mm/plugin/location/ui/impl/i", "plugin-map_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class CustomIndoorPicker extends WxRecyclerView {

    /* renamed from: c2, reason: collision with root package name */
    public TencentMap f136023c2;

    /* renamed from: d2, reason: collision with root package name */
    public String f136024d2;

    /* renamed from: e2, reason: collision with root package name */
    public String f136025e2;

    /* renamed from: f2, reason: collision with root package name */
    public int f136026f2;

    /* renamed from: g2, reason: collision with root package name */
    public String f136027g2;

    /* renamed from: h2, reason: collision with root package name */
    public String f136028h2;

    /* renamed from: i2, reason: collision with root package name */
    public float f136029i2;

    /* renamed from: j2, reason: collision with root package name and from kotlin metadata */
    public int clickTimes;

    /* renamed from: k2, reason: collision with root package name and from kotlin metadata */
    public int showTimes;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomIndoorPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        setLayoutManager(new LinearLayoutManager(context, 1, false));
    }

    public final void f1(TencentMap tencentMap, g gVar) {
        kotlin.jvm.internal.o.g(tencentMap, "tencentMap");
        this.f136023c2 = tencentMap;
        tencentMap.setOnIndoorStateChangeListener(new m(this, tencentMap, gVar));
        tencentMap.setOnScaleViewChangedListener(new n(this));
    }

    public final void g1(String str, String str2) {
        TencentMap tencentMap;
        this.f136024d2 = str;
        this.f136025e2 = str2;
        if (this.f136026f2 == 1 && kotlin.jvm.internal.o.b(this.f136027g2, str) && (tencentMap = this.f136023c2) != null) {
            tencentMap.setIndoorFloor(this.f136024d2, this.f136025e2);
        }
    }

    public final int getClickTimes() {
        return this.clickTimes;
    }

    public final int getShowTimes() {
        return this.showTimes;
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, View.MeasureSpec.makeMeasureSpec(is4.a.b(getContext(), 200), Integer.MIN_VALUE));
    }

    public final void setClickTimes(int i16) {
        this.clickTimes = i16;
    }

    public final void setShowTimes(int i16) {
        this.showTimes = i16;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        if (i16 == 0) {
            this.showTimes++;
        }
    }
}
