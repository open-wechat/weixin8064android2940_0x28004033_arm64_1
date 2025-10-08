package com.tencent.mm.plugin.music.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import kotlin.Metadata;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B\u001b\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\b\u0013\u0010\u0014B#\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0015\u001a\u00020\t\u00a2\u0006\u0004\b\u0013\u0010\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006R\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/mm/plugin/music/ui/FloatBallMusicViewNew;", "Landroid/widget/RelativeLayout;", "Landroid/view/View$OnClickListener;", "clickListener", "Loh5/f0;", "setOnMusicCoverClickListener", "", "coverPath", "setCoverPath", "", "h", "Loh5/g;", "getPadding20", "()I", "padding20", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "com/tencent/mm/plugin/music/ui/d", "plugin-music_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class FloatBallMusicViewNew extends RelativeLayout {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f141856i = 0;

    /* renamed from: d, reason: collision with root package name */
    public ImageView f141857d;

    /* renamed from: e, reason: collision with root package name */
    public View f141858e;

    /* renamed from: f, reason: collision with root package name */
    public String f141859f;

    /* renamed from: g, reason: collision with root package name */
    public View.OnClickListener f141860g;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final oh5.g padding20;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloatBallMusicViewNew(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    private final int getPadding20() {
        return ((Number) ((oh5.n) this.padding20).getValue()).intValue();
    }

    public final void a() {
        m2.e("MicroMsg.FloatBallMusicView", "loadMusicCover failed", null);
        ImageView imageView = this.f141857d;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = this.f141857d;
        if (imageView2 != null) {
            imageView2.setPadding(getPadding20(), getPadding20(), getPadding20(), getPadding20());
        }
        ImageView imageView3 = this.f141857d;
        if (imageView3 != null) {
            imageView3.setImageResource(R.raw.icon_music_filled);
        }
    }

    public final void setCoverPath(String str) {
        if (kotlin.jvm.internal.o.b(this.f141859f, str)) {
            return;
        }
        this.f141859f = str == null ? "" : str;
        if (str == null || str.length() == 0) {
            a();
            return;
        }
        if (!wk5.i0.w(str, "http", false) && !wk5.i0.w(str, "https", false)) {
            String strI = w6.i(str, false);
            if (!w6.k(strI)) {
                m2.e("MicroMsg.FloatBallMusicView", "setCoverPath file not exist %s", strI);
                a();
                return;
            } else {
                str = "file://" + strI;
            }
        }
        wt0.d0.f417016a.m(new f(this, str), str, d.f141914d);
    }

    public final void setOnMusicCoverClickListener(View.OnClickListener onClickListener) {
        this.f141860g = onClickListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatBallMusicViewNew(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f141859f = "";
        this.padding20 = oh5.h.a(new g(this));
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bo6, (ViewGroup) this, true);
        this.f141857d = (ImageView) viewInflate.findViewById(R.id.jyg);
        this.f141858e = viewInflate.findViewById(R.id.jyh);
        ImageView imageView = this.f141857d;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
        View view = this.f141858e;
        if (view != null) {
            view.setOnClickListener(new e(this));
        }
        ImageView imageView2 = this.f141857d;
        if (imageView2 == null) {
            return;
        }
        imageView2.setImportantForAccessibility(2);
    }
}
