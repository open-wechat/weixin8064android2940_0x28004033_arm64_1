package com.tencent.mm.plugin.scanner.box;

import an3.p;
import an3.q;
import an3.v0;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\r\u0010\u000eB#\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u00a2\u0006\u0004\b\r\u0010\u0010J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/plugin/scanner/box/ScanOCRDialogBackgroundOpView;", "Landroid/widget/RelativeLayout;", "Lan3/q;", "", "getVieHeight", "Lan3/p;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "setOpListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-scan_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public final class ScanOCRDialogBackgroundOpView extends RelativeLayout implements q {

    /* renamed from: d */
    public p f149379d;

    /* renamed from: e */
    public ImageView f149380e;

    /* renamed from: f */
    public int f149381f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScanOCRDialogBackgroundOpView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // an3.q
    /* renamed from: getVieHeight, reason: from getter */
    public int getF149381f() {
        return this.f149381f;
    }

    @Override // an3.q
    public void setOpListener(p pVar) {
        this.f149379d = pVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanOCRDialogBackgroundOpView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        o.g(context, "context");
        ImageView imageView = (ImageView) LayoutInflater.from(context).inflate(R.layout.bow, (ViewGroup) this, true).findViewById(R.id.ptf);
        this.f149380e = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new v0(this));
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.cn);
        x8.q(this.f149380e, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        this.f149381f = a.b(context, 28);
    }
}
