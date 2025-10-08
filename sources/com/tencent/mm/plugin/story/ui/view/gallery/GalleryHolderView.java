package com.tencent.mm.plugin.story.ui.view.gallery;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.gk;
import is4.a;
import j24.g;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rg0.j1;
import s14.f;
import y45.n;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0012\u0010\u0013B\u001b\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b\u0012\u0010\u0015J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/mm/plugin/story/ui/view/gallery/GalleryHolderView;", "Landroid/widget/RelativeLayout;", "", "visibility", "Loh5/f0;", "setVisibility", "h", "I", "getInitMargin", "()I", "setInitMargin", "(I)V", "initMargin", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "attr", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-story_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class GalleryHolderView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public final LinearLayout f162150d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f162151e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f162152f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f162153g;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int initMargin;

    /* renamed from: i, reason: collision with root package name */
    public float f162155i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GalleryHolderView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        o.g(context, "context");
        View.inflate(context, R.layout.cwm, this);
        View viewFindViewById = findViewById(R.id.nnx);
        o.f(viewFindViewById, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        this.f162150d = linearLayout;
        View viewFindViewById2 = findViewById(R.id.nnw);
        o.f(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = findViewById(R.id.nnz);
        o.f(viewFindViewById3, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById3;
        this.f162151e = imageView;
        View viewFindViewById4 = findViewById(R.id.f43353no1);
        o.f(viewFindViewById4, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById4;
        this.f162152f = textView;
        linearLayout.setVisibility(4);
        Drawable drawable = context.getResources().getDrawable(R.raw.icons_filled_camera);
        gk.f(drawable, context.getResources().getColor(R.color.a7x));
        ((ImageView) viewFindViewById2).setImageDrawable(drawable);
        linearLayout.setOnClickListener(g.f276311d);
        setBackgroundColor(context.getResources().getColor(R.color.a7r));
        Object objM = j1.u().d().m(y2.USERINFO_STORY_FIRST_PULL_DOWN_BOOLEAN_SYNC, Boolean.TRUE);
        o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) objM).booleanValue();
        this.f162153g = zBooleanValue;
        if (zBooleanValue) {
            textView.setTextColor(getResources().getColor(R.color.a7f));
            String string = getResources().getString(R.string.jmv);
            o.f(string, "getString(...)");
            int color = getResources().getColor(R.color.a7f);
            Context context2 = a3.f181960a;
            Drawable drawableE = gk.e(context2, R.raw.story_downward_arrow, color);
            drawableE.setBounds(0, 0, a.b(context2, 14), a.b(context2, 20));
            n nVar = new n(drawableE, 1);
            SpannableString spannableString = new SpannableString("#" + ((Object) string));
            spannableString.setSpan(nVar, 0, 1, 17);
            textView.setText(spannableString);
        } else {
            textView.setTextColor(getResources().getColor(R.color.a7s));
            textView.setText(getResources().getString(R.string.jmu));
        }
        if (f.f351463b.f()) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
        }
        this.f162155i = 1.0f;
    }

    public final int getInitMargin() {
        return this.initMargin;
    }

    public final void setInitMargin(int i16) {
        this.initMargin = i16;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        if (i16 == 0) {
            boolean zF = f.f351463b.f();
            ImageView imageView = this.f162151e;
            if (zF) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GalleryHolderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
