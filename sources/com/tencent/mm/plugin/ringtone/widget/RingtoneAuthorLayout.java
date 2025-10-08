package com.tencent.mm.plugin.ringtone.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import uc0.a;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u00a2\u0006\u0004\b\"\u0010#R\"\u0010\t\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0011\u001a\u00020\n8\u0016@\u0016X\u0096.\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0019\u001a\u00020\u00128\u0016@\u0016X\u0096.\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001d\u001a\u00020\n8\u0016@\u0016X\u0096.\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010\u00a8\u0006$"}, d2 = {"Lcom/tencent/mm/plugin/ringtone/widget/RingtoneAuthorLayout;", "Landroid/widget/LinearLayout;", "", "d", "Z", "getShowAuthProfession", "()Z", "setShowAuthProfession", "(Z)V", "showAuthProfession", "Landroid/widget/TextView;", "e", "Landroid/widget/TextView;", "getAuthor", "()Landroid/widget/TextView;", "setAuthor", "(Landroid/widget/TextView;)V", "author", "Landroid/widget/ImageView;", "f", "Landroid/widget/ImageView;", "getAuthIcon", "()Landroid/widget/ImageView;", "setAuthIcon", "(Landroid/widget/ImageView;)V", "authIcon", "g", "getAuthProfession", "setAuthProfession", "authProfession", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "ringtone-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class RingtoneAuthorLayout extends LinearLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public boolean showAuthProfession;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public TextView author;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public ImageView authIcon;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public TextView authProfession;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RingtoneAuthorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.showAuthProfession = true;
        LayoutInflater.from(context).inflate(R.layout.cgu, (ViewGroup) this, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f372013a);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        float dimension = typedArrayObtainStyledAttributes.getDimension(2, is4.a.h(context, R.dimen.f36736j4));
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(1);
        if (colorStateList == null) {
            colorStateList = is4.a.e(context, R.color.FG_1);
            o.f(colorStateList, "getColorStateList(...)");
        }
        setShowAuthProfession(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(0);
        setGravity(16);
        View viewFindViewById = findViewById(R.id.m4v);
        o.f(viewFindViewById, "findViewById(...)");
        setAuthor((TextView) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.m4t);
        o.f(viewFindViewById2, "findViewById(...)");
        setAuthIcon((ImageView) viewFindViewById2);
        View viewFindViewById3 = findViewById(R.id.m4u);
        o.f(viewFindViewById3, "findViewById(...)");
        setAuthProfession((TextView) viewFindViewById3);
        getAuthor().setTextSize(0, dimension);
        getAuthor().setTextColor(colorStateList);
        getAuthProfession().setTextSize(0, dimension);
        getAuthProfession().setTextColor(colorStateList);
    }

    public ImageView getAuthIcon() {
        ImageView imageView = this.authIcon;
        if (imageView != null) {
            return imageView;
        }
        o.o("authIcon");
        throw null;
    }

    public TextView getAuthProfession() {
        TextView textView = this.authProfession;
        if (textView != null) {
            return textView;
        }
        o.o("authProfession");
        throw null;
    }

    public TextView getAuthor() {
        TextView textView = this.author;
        if (textView != null) {
            return textView;
        }
        o.o("author");
        throw null;
    }

    public boolean getShowAuthProfession() {
        return this.showAuthProfession;
    }

    public void setAuthIcon(ImageView imageView) {
        o.g(imageView, "<set-?>");
        this.authIcon = imageView;
    }

    public void setAuthProfession(TextView textView) {
        o.g(textView, "<set-?>");
        this.authProfession = textView;
    }

    public void setAuthor(TextView textView) {
        o.g(textView, "<set-?>");
        this.author = textView;
    }

    public void setShowAuthProfession(boolean z16) {
        this.showAuthProfession = z16;
    }
}
