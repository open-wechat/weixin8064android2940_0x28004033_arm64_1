package com.tencent.mm.ui.chatting.gallery;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class c0 implements f0 {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f188822a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f188823b;

    /* renamed from: c, reason: collision with root package name */
    public final int f188824c;

    /* renamed from: d, reason: collision with root package name */
    public final int f188825d;

    /* renamed from: e, reason: collision with root package name */
    public final SpannableString f188826e;

    /* renamed from: f, reason: collision with root package name */
    public final SpannableString f188827f;

    public c0(TextView tv5, String hdLengthStr, boolean z16, int i16, int i17) {
        kotlin.jvm.internal.o.g(tv5, "tv");
        kotlin.jvm.internal.o.g(hdLengthStr, "hdLengthStr");
        this.f188822a = tv5;
        this.f188823b = z16;
        this.f188824c = i16;
        this.f188825d = i17;
        this.f188826e = new SpannableString("");
        this.f188827f = new SpannableString("");
        Context context = tv5.getContext();
        int color = context.getColor(R.color.adi);
        String string = context.getString(R.string.f46988bm5);
        String str = string + ' ' + hdLengthStr;
        SpannableString spannableString = new SpannableString(str);
        this.f188826e = spannableString;
        spannableString.setSpan(new ForegroundColorSpan(color), string.length() + 1, str.length(), 33);
        String string2 = context.getString(R.string.nat);
        String str2 = string2 + ' ' + hdLengthStr;
        SpannableString spannableString2 = new SpannableString(str2);
        this.f188827f = spannableString2;
        spannableString2.setSpan(new ForegroundColorSpan(color), string2.length() + 1, str2.length(), 33);
    }

    @Override // com.tencent.mm.ui.chatting.gallery.f0
    public int a() {
        this.f188822a.setText(this.f188827f);
        return getMinWidth();
    }

    @Override // com.tencent.mm.ui.chatting.gallery.f0
    public int getMinWidth() {
        if (this.f188823b) {
            return ((int) this.f188822a.getPaint().measureText(this.f188827f.toString())) + this.f188824c;
        }
        return 0;
    }

    @Override // com.tencent.mm.ui.chatting.gallery.f0
    public int getPriority() {
        return this.f188825d;
    }

    @Override // com.tencent.mm.ui.chatting.gallery.f0
    public int getWidth() {
        if (this.f188823b) {
            return ((int) this.f188822a.getPaint().measureText(this.f188826e.toString())) + this.f188824c;
        }
        return 0;
    }

    @Override // com.tencent.mm.ui.chatting.gallery.f0
    public int reset() {
        this.f188822a.setText(this.f188826e);
        return getWidth();
    }
}
