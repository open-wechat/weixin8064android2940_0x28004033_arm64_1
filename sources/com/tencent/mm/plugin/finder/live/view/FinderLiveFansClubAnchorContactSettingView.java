package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveFansClubAnchorContactSettingView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderLiveFansClubAnchorContactSettingView extends FrameLayout {

    /* renamed from: f */
    public static final /* synthetic */ int f109504f = 0;

    /* renamed from: d */
    public MMSwitchBtn f109505d;

    /* renamed from: e */
    public View f109506e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveFansClubAnchorContactSettingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        a(context);
    }

    public final void a(Context context) {
        View viewInflate = View.inflate(context, R.layout.dis, this);
        View viewFindViewById = viewInflate.findViewById(R.id.fcx);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f109506e = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.tm);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = viewInflate.findViewById(R.id.fd3);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        View viewFindViewById4 = viewInflate.findViewById(R.id.fd6);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        View viewFindViewById5 = viewInflate.findViewById(R.id.qp9);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) viewFindViewById5;
        this.f109505d = mMSwitchBtn;
        mMSwitchBtn.setSwitchListener(new d6(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveFansClubAnchorContactSettingView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        a(context);
    }
}
