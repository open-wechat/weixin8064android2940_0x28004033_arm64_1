package com.tencent.mm.player.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/player/ui/MMLivePhotoDefaultPlayerPlayTagView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-livephoto_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class MMLivePhotoDefaultPlayerPlayTagView extends LinearLayout {
    public MMLivePhotoDefaultPlayerPlayTagView(Context context) {
        super(context);
        View viewInflate = ad.b(getContext()).inflate(R.layout.e9l, (ViewGroup) this, true);
        o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
    }

    public MMLivePhotoDefaultPlayerPlayTagView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View viewInflate = ad.b(getContext()).inflate(R.layout.e9l, (ViewGroup) this, true);
        o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
    }

    public MMLivePhotoDefaultPlayerPlayTagView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        View viewInflate = ad.b(getContext()).inflate(R.layout.e9l, (ViewGroup) this, true);
        o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
    }
}
