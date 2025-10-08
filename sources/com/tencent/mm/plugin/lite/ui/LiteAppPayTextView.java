package com.tencent.mm.plugin.lite.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class LiteAppPayTextView extends TextView {

    /* renamed from: f, reason: collision with root package name */
    public static final String f135636f = "MicroMsg." + new StringBuilder("weiVtxeTtellaW").reverse().toString();

    /* renamed from: d, reason: collision with root package name */
    public int f135637d;

    /* renamed from: e, reason: collision with root package name */
    public String f135638e;

    public LiteAppPayTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public void setPrefix(String str) {
        this.f135638e = str;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        String string = charSequence.toString();
        if (string != null && string.length() != 0) {
            StringBuilder sb6 = new StringBuilder(7);
            for (int i16 = 0; i16 < 7; i16++) {
                sb6.append((char) ((6222620280936476253 >> ((6 - i16) * 8)) & 255));
            }
            String string2 = sb6.toString();
            sb6.delete(0, sb6.length());
            string.replaceAll(string2, sb6.toString());
        }
        if (!x8.K0(this.f135638e) && !charSequence.toString().startsWith(this.f135638e)) {
            charSequence = this.f135638e + ((Object) charSequence);
        }
        if (this.f135637d < 0 && !x8.J0(charSequence) && Pattern.compile(".*?[a-zA-Z]+.*?").matcher(charSequence).matches()) {
            com.tencent.mm.sdk.platformtools.m2.j(f135636f, "force use std font", null);
            if (charSequence instanceof String) {
                charSequence = ((String) charSequence).toLowerCase();
            }
        }
        super.setText(charSequence, bufferType);
    }

    public LiteAppPayTextView(Context context, AttributeSet attributeSet, int i16) {
        String str;
        super(context, attributeSet, i16);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, rd.a.f344362a, i16, 0);
        this.f135637d = typedArrayObtainStyledAttributes.getInteger(1, 4);
        this.f135638e = typedArrayObtainStyledAttributes.getString(0);
        typedArrayObtainStyledAttributes.recycle();
        switch (this.f135637d) {
            case 1:
                str = "fonts/WeChatSansSS-Bold.ttf";
                break;
            case 2:
                str = "fonts/WeChatSansSS-Light.ttf";
                break;
            case 3:
                str = "fonts/WeChatSansSS-Regular.ttf";
                break;
            case 4:
                str = "fonts/WeChatSansStd-Medium.ttf";
                break;
            case 5:
                str = "fonts/WeChatSansStd-Bold.ttf";
                break;
            case 6:
                str = "fonts/WeChatSansStd-Light.ttf";
                break;
            case 7:
                str = "fonts/WeChatSansStd-Regular.ttf";
                break;
            default:
                str = "fonts/WeChatSansSS-Medium.ttf";
                break;
        }
        try {
            setTypeface(Typeface.createFromAsset(getContext().getAssets(), str));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(f135636f, "updateWalletTypeface() Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
    }
}
