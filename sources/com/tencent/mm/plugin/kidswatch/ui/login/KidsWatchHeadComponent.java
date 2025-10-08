package com.tencent.mm.plugin.kidswatch.ui.login;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import di5.a;
import fz2.b;
import hz2.c;
import hz2.d;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0016\u0010\u0017B\u0019\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\b\u0016\u0010\u0018J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R*\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/mm/plugin/kidswatch/ui/login/KidsWatchHeadComponent;", "Landroid/widget/RelativeLayout;", "", FFmpegMetadataRetriever.METADATA_KEY_TITLE, "Loh5/f0;", "setTitle", "", "resId", "setCloseIconResId", "Lkotlin/Function0;", "d", "Ldi5/a;", "getCloseBtnCallBack", "()Ldi5/a;", "setCloseBtnCallBack", "(Ldi5/a;)V", "closeBtnCallBack", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-kidswatch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class KidsWatchHeadComponent extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public a closeBtnCallBack;

    /* renamed from: e, reason: collision with root package name */
    public final b f134635e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KidsWatchHeadComponent(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bmu, (ViewGroup) this, false);
        addView(viewInflate);
        int i17 = R.id.byt;
        WeImageView weImageView = (WeImageView) q5.b.a(viewInflate, R.id.byt);
        if (weImageView != null) {
            i17 = R.id.gzr;
            WeImageView weImageView2 = (WeImageView) q5.b.a(viewInflate, R.id.gzr);
            if (weImageView2 != null) {
                i17 = R.id.obf;
                TextView textView = (TextView) q5.b.a(viewInflate, R.id.obf);
                if (textView != null) {
                    this.f134635e = new b((LinearLayout) viewInflate, weImageView, weImageView2, textView);
                    setNestedScrollingEnabled(true);
                    textView.setVisibility(4);
                    weImageView2.setVisibility(4);
                    weImageView.setBackground(getContext().getDrawable(R.raw.icons_outlined_close));
                    weImageView.setOnClickListener(new c(this));
                    weImageView2.setOnClickListener(new d(this));
                    return;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i17)));
    }

    public final a getCloseBtnCallBack() {
        return this.closeBtnCallBack;
    }

    public final void setCloseBtnCallBack(a aVar) {
        this.closeBtnCallBack = aVar;
    }

    public final void setCloseIconResId(int i16) {
        this.f134635e.f234304b.setBackground(getContext().getDrawable(i16));
    }

    public final void setTitle(String title) {
        o.g(title, "title");
        b bVar = this.f134635e;
        bVar.f234306d.setText(title);
        bVar.f234306d.setVisibility(0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KidsWatchHeadComponent(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
        o.g(context, "context");
        o.g(attrs, "attrs");
    }
}
