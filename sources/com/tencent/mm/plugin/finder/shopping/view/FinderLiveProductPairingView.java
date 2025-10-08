package com.tencent.mm.plugin.finder.shopping.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/shopping/view/FinderLiveProductPairingView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderLiveProductPairingView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f118850d;

    /* renamed from: e, reason: collision with root package name */
    public final ViewGroup f118851e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f118852f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveProductPairingView(Context context) {
        super(context);
        o.g(context, "context");
        LayoutInflater.from(getContext()).inflate(R.layout.e5n, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.l78);
        o.f(viewFindViewById, "findViewById(...)");
        this.f118850d = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.tb6);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f118851e = (ViewGroup) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.t_b);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f118852f = (TextView) viewFindViewById3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveProductPairingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        LayoutInflater.from(getContext()).inflate(R.layout.e5n, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.l78);
        o.f(viewFindViewById, "findViewById(...)");
        this.f118850d = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.tb6);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f118851e = (ViewGroup) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.t_b);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f118852f = (TextView) viewFindViewById3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveProductPairingView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        LayoutInflater.from(getContext()).inflate(R.layout.e5n, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.l78);
        o.f(viewFindViewById, "findViewById(...)");
        this.f118850d = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.tb6);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f118851e = (ViewGroup) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.t_b);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f118852f = (TextView) viewFindViewById3;
    }
}
