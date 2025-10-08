package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010B\u001a\u0004\u0018\u00010A\u0012\b\u0010D\u001a\u0004\u0018\u00010C\u00a2\u0006\u0004\bE\u0010FB%\b\u0016\u0012\b\u0010B\u001a\u0004\u0018\u00010A\u0012\b\u0010D\u001a\u0004\u0018\u00010C\u0012\u0006\u0010G\u001a\u00020%\u00a2\u0006\u0004\bE\u0010HR\u0017\u0010\u0007\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\b8\u0006\u00a2\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006\u00a2\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001c\u001a\u00020\u00178\u0006\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00100\u001a\u00020%8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b-\u0010'\u001a\u0004\b.\u0010)\"\u0004\b/\u0010+R\"\u00108\u001a\u0002018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010<\u001a\u00020%8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b9\u0010'\u001a\u0004\b:\u0010)\"\u0004\b;\u0010+R\"\u0010@\u001a\u00020%8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b=\u0010'\u001a\u0004\b>\u0010)\"\u0004\b?\u0010+\u00a8\u0006I"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderJumperView;", "Landroid/widget/RelativeLayout;", "Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "f", "Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "getIconIv", "()Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "iconIv", "Landroid/widget/TextView;", "g", "Landroid/widget/TextView;", "getDescTv", "()Landroid/widget/TextView;", "descTv", "h", "getTipsTv", "tipsTv", "Landroid/widget/ImageView;", "i", "Landroid/widget/ImageView;", "getIconDefaultIv", "()Landroid/widget/ImageView;", "iconDefaultIv", "Landroid/view/View;", "m", "Landroid/view/View;", "getTopDivider", "()Landroid/view/View;", "topDivider", "", "n", "Ljava/lang/String;", "getDefaultTitle", "()Ljava/lang/String;", "setDefaultTitle", "(Ljava/lang/String;)V", "defaultTitle", "", "o", "I", "getDefaultIconId", "()I", "setDefaultIconId", "(I)V", "defaultIconId", "p", "getFilledIconId", "setFilledIconId", "filledIconId", "", "q", "Z", "getFilledTextColor", "()Z", "setFilledTextColor", "(Z)V", "filledTextColor", "r", "getDefaultIconColor", "setDefaultIconColor", "defaultIconColor", "s", "getFilledIconColor", "setFilledIconColor", "filledIconColor", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderJumperView extends RelativeLayout {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f123379t = 0;

    /* renamed from: d, reason: collision with root package name */
    public final int f123380d;

    /* renamed from: e, reason: collision with root package name */
    public final int f123381e;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final WeImageView iconIv;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final TextView descTv;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final TextView tipsTv;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final ImageView iconDefaultIv;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final View topDivider;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public String defaultTitle;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public int defaultIconId;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public int filledIconId;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public boolean filledTextColor;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public int defaultIconColor;

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public int filledIconColor;

    public FinderJumperView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        int color = getContext().getResources().getColor(R.color.FG_0);
        this.f123380d = color;
        int color2 = getContext().getResources().getColor(R.color.f35342m);
        this.f123381e = color2;
        this.defaultTitle = "";
        this.filledTextColor = true;
        this.defaultIconColor = color;
        this.filledIconColor = color2;
        com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.aeu, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.buh);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.iconIv = (WeImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.bul);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.descTv = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.buk);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.tipsTv = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.bui);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.iconDefaultIv = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.f40394kk1);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.topDivider = viewFindViewById5;
        b();
    }

    public static void c(FinderJumperView finderJumperView, String title, boolean z16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        finderJumperView.getClass();
        kotlin.jvm.internal.o.g(title, "title");
        ImageView imageView = finderJumperView.iconDefaultIv;
        WeImageView weImageView = finderJumperView.iconIv;
        if (z16) {
            weImageView.setVisibility(0);
            imageView.setVisibility(8);
            weImageView.setImageResource(finderJumperView.filledIconId);
            weImageView.setIconColor(finderJumperView.filledIconColor);
        } else {
            weImageView.setVisibility(8);
            imageView.setVisibility(0);
        }
        TextView textView = finderJumperView.descTv;
        textView.setText(title);
        if (finderJumperView.filledTextColor) {
            textView.setTextColor(finderJumperView.getContext().getResources().getColor(R.color.f35342m));
        }
    }

    public final void a(String str) {
        boolean z16 = str == null || str.length() == 0;
        TextView textView = this.tipsTv;
        if (z16) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(str);
        }
    }

    public final void b() {
        WeImageView weImageView = this.iconIv;
        weImageView.setVisibility(0);
        this.iconDefaultIv.setVisibility(8);
        weImageView.setImageResource(this.defaultIconId);
        weImageView.setIconColor(this.defaultIconColor);
        String str = this.defaultTitle;
        TextView textView = this.descTv;
        textView.setText(str);
        textView.setTextColor(getContext().getResources().getColor(R.color.a0c));
    }

    public final int getDefaultIconColor() {
        return this.defaultIconColor;
    }

    public final int getDefaultIconId() {
        return this.defaultIconId;
    }

    public final String getDefaultTitle() {
        return this.defaultTitle;
    }

    public final TextView getDescTv() {
        return this.descTv;
    }

    public final int getFilledIconColor() {
        return this.filledIconColor;
    }

    public final int getFilledIconId() {
        return this.filledIconId;
    }

    public final boolean getFilledTextColor() {
        return this.filledTextColor;
    }

    public final ImageView getIconDefaultIv() {
        return this.iconDefaultIv;
    }

    public final WeImageView getIconIv() {
        return this.iconIv;
    }

    public final TextView getTipsTv() {
        return this.tipsTv;
    }

    public final View getTopDivider() {
        return this.topDivider;
    }

    public final void setDefaultIconColor(int i16) {
        this.defaultIconColor = i16;
    }

    public final void setDefaultIconId(int i16) {
        this.defaultIconId = i16;
    }

    public final void setDefaultTitle(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.defaultTitle = str;
    }

    public final void setFilledIconColor(int i16) {
        this.filledIconColor = i16;
    }

    public final void setFilledIconId(int i16) {
        this.filledIconId = i16;
    }

    public final void setFilledTextColor(boolean z16) {
        this.filledTextColor = z16;
    }

    public FinderJumperView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        int color = getContext().getResources().getColor(R.color.FG_0);
        this.f123380d = color;
        int color2 = getContext().getResources().getColor(R.color.f35342m);
        this.f123381e = color2;
        this.defaultTitle = "";
        this.filledTextColor = true;
        this.defaultIconColor = color;
        this.filledIconColor = color2;
        com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.aeu, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.buh);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.iconIv = (WeImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.bul);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.descTv = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.buk);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.tipsTv = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.bui);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.iconDefaultIv = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.f40394kk1);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.topDivider = viewFindViewById5;
        b();
    }
}
