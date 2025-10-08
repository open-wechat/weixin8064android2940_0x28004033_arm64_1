package com.tencent.mm.plugin.ting.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import f94.k;
import f94.l;
import f94.m;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import qa0.t;
import s74.m0;
import wq4.b96;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\u0004\b\u001a\u0010\u001bB#\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0006\u0010\u001c\u001a\u00020\u0002\u00a2\u0006\u0004\b\u001a\u0010\u001dJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u001b\u0010\n\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001b\u0010\r\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014\u00a8\u0006\u001e"}, d2 = {"Lcom/tencent/mm/plugin/ting/widget/TingChatRoomView;", "Landroid/widget/RelativeLayout;", "", "color", "Loh5/f0;", "setContainerBackgroundColor", "d", "Loh5/g;", "getCornerRadius", "()I", "cornerRadius", "e", "getCoverSize", "coverSize", "", "q", "Ljava/lang/String;", "getCategoryId", "()Ljava/lang/String;", "setCategoryId", "(Ljava/lang/String;)V", "categoryId", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ting-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class TingChatRoomView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final g cornerRadius;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g coverSize;

    /* renamed from: f, reason: collision with root package name */
    public View f164896f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f164897g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f164898h;

    /* renamed from: i, reason: collision with root package name */
    public FrameLayout f164899i;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f164900m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f164901n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f164902o;

    /* renamed from: p, reason: collision with root package name */
    public ImageView f164903p;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public String categoryId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TingChatRoomView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getCornerRadius() {
        return ((Number) ((n) this.cornerRadius).getValue()).intValue();
    }

    private final int getCoverSize() {
        return ((Number) ((n) this.coverSize).getValue()).intValue();
    }

    public final void b(k liveState) {
        o.g(liveState, "liveState");
        int iOrdinal = liveState.ordinal();
        if (iOrdinal == 0) {
            FrameLayout frameLayout = this.f164899i;
            if (frameLayout != null) {
                frameLayout.setVisibility(4);
                return;
            } else {
                o.o("mTingChatRoomLiveContainer");
                throw null;
            }
        }
        if (iOrdinal == 1) {
            FrameLayout frameLayout2 = this.f164899i;
            if (frameLayout2 == null) {
                o.o("mTingChatRoomLiveContainer");
                throw null;
            }
            frameLayout2.setVisibility(0);
            TextView textView = this.f164898h;
            if (textView == null) {
                o.o("mTingChatRoomLiveText");
                throw null;
            }
            textView.setText(getResources().getString(R.string.oa_));
            FrameLayout frameLayout3 = this.f164899i;
            if (frameLayout3 == null) {
                o.o("mTingChatRoomLiveContainer");
                throw null;
            }
            Drawable background = frameLayout3.getBackground();
            o.e(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            GradientDrawable gradientDrawable = (GradientDrawable) background;
            gradientDrawable.setColor(-1725618907);
            if (this.f164899i != null) {
                gradientDrawable.setCornerRadius(r2.getHeight() / 2.0f);
                return;
            } else {
                o.o("mTingChatRoomLiveContainer");
                throw null;
            }
        }
        if (iOrdinal != 2) {
            return;
        }
        FrameLayout frameLayout4 = this.f164899i;
        if (frameLayout4 == null) {
            o.o("mTingChatRoomLiveContainer");
            throw null;
        }
        frameLayout4.setVisibility(0);
        TextView textView2 = this.f164898h;
        if (textView2 == null) {
            o.o("mTingChatRoomLiveText");
            throw null;
        }
        textView2.setText(getResources().getString(R.string.oaa));
        FrameLayout frameLayout5 = this.f164899i;
        if (frameLayout5 == null) {
            o.o("mTingChatRoomLiveContainer");
            throw null;
        }
        Drawable background2 = frameLayout5.getBackground();
        o.e(background2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        GradientDrawable gradientDrawable2 = (GradientDrawable) background2;
        gradientDrawable2.setColor(getContext().getResources().getColor(R.color.f35373ac));
        if (this.f164899i != null) {
            gradientDrawable2.setCornerRadius(r2.getHeight() / 2.0f);
        } else {
            o.o("mTingChatRoomLiveContainer");
            throw null;
        }
    }

    public final void c(b96 tingCategoryViewData) {
        o.g(tingCategoryViewData, "tingCategoryViewData");
        TextView textView = this.f164901n;
        if (textView == null) {
            o.o("mTingChatRoomTitle");
            throw null;
        }
        textView.setText(tingCategoryViewData.f395379d);
        if (tingCategoryViewData.f395381f != null) {
            t tVar = (t) n0.c(t.class);
            String tingCategoryCoverUrl = tingCategoryViewData.f395381f;
            o.f(tingCategoryCoverUrl, "tingCategoryCoverUrl");
            ImageView imageView = this.f164900m;
            if (imageView == null) {
                o.o("mTingChatRoomHeadImage");
                throw null;
            }
            ((m0) tVar).Ia(tingCategoryCoverUrl, imageView, null);
        }
        LinkedList covers = tingCategoryViewData.f395386n;
        o.f(covers, "covers");
        String str = (String) ph5.n0.X(covers);
        if (str == null) {
            ImageView imageView2 = this.f164903p;
            if (imageView2 != null) {
                imageView2.setImageDrawable(null);
                return;
            } else {
                o.o("mTingChatCoverImage");
                throw null;
            }
        }
        t tVar2 = (t) n0.c(t.class);
        ImageView imageView3 = this.f164903p;
        if (imageView3 != null) {
            ((m0) tVar2).Ia(str, imageView3, null);
        } else {
            o.o("mTingChatCoverImage");
            throw null;
        }
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final void setCategoryId(String str) {
        o.g(str, "<set-?>");
        this.categoryId = str;
    }

    public final void setContainerBackgroundColor(int i16) {
        View view = this.f164896f;
        if (view != null) {
            view.setBackgroundColor(i16);
        } else {
            o.o("mTingChatRoomContainer");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TingChatRoomView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.cornerRadius = h.a(new l(this));
        this.coverSize = h.a(new m(this));
        this.categoryId = "";
        k kVar = k.f227549d;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.ecs, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R.id.u0v);
        o.f(viewFindViewById, "findViewById(...)");
        this.f164896f = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.u0u);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f164897g = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.u0z);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f164898h = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.u0x);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f164900m = (ImageView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.f43494u11);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f164901n = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.f43493u10);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f164902o = (TextView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R.id.u0w);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f164903p = (ImageView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R.id.u0y);
        o.f(viewFindViewById8, "findViewById(...)");
        this.f164899i = (FrameLayout) viewFindViewById8;
        ImageView imageView = this.f164897g;
        if (imageView == null) {
            o.o("mTingChatRoomBackGround");
            throw null;
        }
        imageView.setImageResource(R.drawable.f38926d45);
        TextView textView = this.f164902o;
        if (textView == null) {
            o.o("mTingChatRoomSubtitle");
            throw null;
        }
        textView.setText(R.string.oa9);
        setClipToOutline(true);
        setOutlineProvider(new f94.n(this));
    }
}
