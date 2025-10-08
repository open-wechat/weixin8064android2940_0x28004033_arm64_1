package com.tencent.mm.plugin.profile.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import hl.l2;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import yi.t;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B#\b\u0016\u0012\u0006\u0010*\u001a\u00020)\u0012\b\u0010,\u001a\u0004\u0018\u00010+\u0012\u0006\u0010.\u001a\u00020-\u00a2\u0006\u0004\b/\u00100B\u001b\b\u0016\u0012\u0006\u0010*\u001a\u00020)\u0012\b\u0010,\u001a\u0004\u0018\u00010+\u00a2\u0006\u0004\b/\u00101J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016R.\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR.\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000f8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R.\u0010\u001a\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\t\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\rR.\u0010\"\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u001b8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001b\u0010(\u001a\u00020#8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\u00a8\u00062"}, d2 = {"Lcom/tencent/mm/plugin/profile/ui/widget/SayHiItemView;", "Landroid/widget/LinearLayout;", "Landroid/view/View$OnClickListener;", "l", "Loh5/f0;", "setOnClickListener", "", "value", "d", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", FFmpegMetadataRetriever.METADATA_KEY_TITLE, "", "e", "Ljava/lang/CharSequence;", "getContent", "()Ljava/lang/CharSequence;", "setContent", "(Ljava/lang/CharSequence;)V", "content", "f", "getHint", "setHint", "hint", "Landroid/graphics/drawable/Drawable;", "g", "Landroid/graphics/drawable/Drawable;", "getImageDrawable", "()Landroid/graphics/drawable/Drawable;", "setImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "imageDrawable", "Lhl/l2;", "h", "Loh5/g;", "getUi", "()Lhl/l2;", "ui", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class SayHiItemView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public String title;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public CharSequence content;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public String hint;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public Drawable imageDrawable;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final g ui;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SayHiItemView(Context context, AttributeSet attributeSet, Integer num, Integer num2) {
        super(context, attributeSet, num != null ? num.intValue() : 0, num2 != null ? num2.intValue() : 0);
        o.g(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.f437021g);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.title = typedArrayObtainStyledAttributes.getString(2);
        this.content = typedArrayObtainStyledAttributes.getString(0);
        this.hint = typedArrayObtainStyledAttributes.getString(1);
        this.ui = h.a(new pg3.h(this));
        LayoutInflater.from(context).inflate(R.layout.f45434eb2, this);
        l2 ui6 = getUi();
        if (ui6.f262781f == null) {
            ui6.f262781f = (WeImageView) ui6.f262776a.findViewById(R.id.a4r);
        }
        ui6.f262781f.setImageDrawable(gk.e(context, R.raw.icons_outlined_arrow, a.d(getContext(), R.color.BW_70)));
        a();
    }

    public final void a() {
        l2 ui6 = getUi();
        if (ui6.f262780e == null) {
            ui6.f262780e = (TextView) ui6.f262776a.findViewById(R.id.tt6);
        }
        TextView textView = ui6.f262780e;
        String str = this.title;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        l2 ui7 = getUi();
        if (ui7.f262782g == null) {
            ui7.f262782g = (TextView) ui7.f262776a.findViewById(R.id.tt5);
        }
        TextView textView2 = ui7.f262782g;
        CharSequence charSequence = this.content;
        if (charSequence == null) {
            charSequence = "";
        }
        textView2.setText(charSequence);
        l2 ui8 = getUi();
        if (ui8.f262782g == null) {
            ui8.f262782g = (TextView) ui8.f262776a.findViewById(R.id.tt5);
        }
        TextView textView3 = ui8.f262782g;
        String str2 = this.hint;
        textView3.setHint(str2 != null ? str2 : "");
        if (this.imageDrawable == null) {
            getUi().a().setVisibility(8);
        } else {
            getUi().a().setImageDrawable(this.imageDrawable);
            getUi().a().setVisibility(0);
        }
    }

    public final CharSequence getContent() {
        return this.content;
    }

    public final String getHint() {
        return this.hint;
    }

    public final Drawable getImageDrawable() {
        return this.imageDrawable;
    }

    public final String getTitle() {
        return this.title;
    }

    public final l2 getUi() {
        return (l2) ((n) this.ui).getValue();
    }

    public final void setContent(CharSequence charSequence) {
        this.content = charSequence;
        a();
    }

    public final void setHint(String str) {
        this.hint = str;
        a();
    }

    public final void setImageDrawable(Drawable drawable) {
        this.imageDrawable = drawable;
        a();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        l2 ui6 = getUi();
        if (ui6.f262777b == null) {
            ui6.f262777b = (LinearLayout) ui6.f262776a.findViewById(R.id.sqn);
        }
        ui6.f262777b.setOnClickListener(onClickListener);
    }

    public final void setTitle(String str) {
        this.title = str;
        a();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SayHiItemView(Context context, AttributeSet attributeSet, int i16) {
        this(context, attributeSet, Integer.valueOf(i16), 0);
        o.g(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SayHiItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0);
        o.g(context, "context");
    }
}
