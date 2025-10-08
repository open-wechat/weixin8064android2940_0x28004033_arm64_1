package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR*\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R*\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveFoldTextView;", "Lcom/tencent/mm/ui/widget/MMNeat7extView;", "", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Z", "isFolding", "()Z", "setFolding", "(Z)V", "Lkotlin/Function0;", "Loh5/f0;", ExifInterface.LONGITUDE_WEST, "Ldi5/a;", "getUnFoldListener", "()Ldi5/a;", "setUnFoldListener", "(Ldi5/a;)V", "unFoldListener", "p0", "getFoldListener", "setFoldListener", "foldListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveFoldTextView extends MMNeat7extView {

    /* renamed from: q1, reason: collision with root package name */
    public static final String f109530q1 = " " + com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.egq);

    /* renamed from: r1, reason: collision with root package name */
    public static final String f109531r1 = " " + com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dfc);

    /* renamed from: V, reason: from kotlin metadata */
    public boolean isFolding;

    /* renamed from: W, reason: from kotlin metadata */
    public di5.a unFoldListener;

    /* renamed from: l1, reason: collision with root package name */
    public int f109532l1;

    /* renamed from: p0, reason: collision with root package name and from kotlin metadata */
    public di5.a foldListener;

    /* renamed from: p1, reason: collision with root package name */
    public boolean f109534p1;

    /* renamed from: x0, reason: collision with root package name */
    public com.tencent.mm.pluginsdk.ui.span.d0 f109535x0;

    /* renamed from: y0, reason: collision with root package name */
    public com.tencent.mm.pluginsdk.ui.span.d0 f109536y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveFoldTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.isFolding = true;
        this.f109535x0 = new com.tencent.mm.pluginsdk.ui.span.d0();
        this.f109536y0 = new com.tencent.mm.pluginsdk.ui.span.d0();
        this.f109532l1 = 5;
    }

    public final di5.a getFoldListener() {
        return this.foldListener;
    }

    public final di5.a getUnFoldListener() {
        return this.unFoldListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(java.lang.CharSequence r17, int r18, int r19, boolean r20, di5.l r21, boolean r22, boolean r23) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 431
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.FinderLiveFoldTextView.o(java.lang.CharSequence, int, int, boolean, di5.l, boolean, boolean):void");
    }

    public final void setFoldListener(di5.a aVar) {
        this.foldListener = aVar;
    }

    public final void setFolding(boolean z16) {
        this.isFolding = z16;
    }

    public final void setUnFoldListener(di5.a aVar) {
        this.unFoldListener = aVar;
    }
}
