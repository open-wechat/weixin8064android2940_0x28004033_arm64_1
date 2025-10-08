package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager;

import android.content.Context;
import android.util.AttributeSet;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes4.dex */
public class AdlandingDummyViewPager extends DummyViewPager {
    public static final /* synthetic */ int A1 = 0;

    /* renamed from: z1, reason: collision with root package name */
    public final Set f156005z1;

    public AdlandingDummyViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        r rVar = new r(this, null);
        this.f156005z1 = new HashSet();
        setOnPageChangeListener(rVar);
    }
}
