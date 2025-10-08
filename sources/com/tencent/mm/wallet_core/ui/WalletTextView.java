package com.tencent.mm.wallet_core.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.WeakHashMap;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class WalletTextView extends TextView {

    /* renamed from: g */
    public static final String f200739g = "MicroMsg." + new StringBuilder("weiVtxeTtellaW").reverse().toString();

    /* renamed from: d */
    public Object f200740d;

    /* renamed from: e */
    public int f200741e;

    /* renamed from: f */
    public String f200742f;

    public WalletTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public CharSequence a() {
        return super.getText();
    }

    public void b() {
        setPrefix(com.tencent.mm.wallet_core.model.c2.b());
    }

    @Override // android.widget.TextView
    @Deprecated
    public CharSequence getText() {
        y95.b bVar;
        boolean z16;
        synchronized (y95.b.class) {
            bVar = y95.a.f433341a;
        }
        bVar.getClass();
        if (xc3.r.INSTANCE.uf(this)) {
            WeakHashMap weakHashMap = bVar.f433342a;
            if (!weakHashMap.containsKey(this)) {
                weakHashMap.put(this, Boolean.TRUE);
                ql3.f.INSTANCE.idkeyStat(715L, 0L, 1L, false);
                if (y95.c.a() || eo.m.d()) {
                    StringBuilder sb6 = new StringBuilder(8);
                    try {
                        sb6.append(ke3.b.a("\u0086\u008a\u008e\u0083\u0087\u0085\u00bc\u00ac\u00af\u00b1\u00ab\u0087\u00a9\u00bb\u0084\u00b1\u00bb\u00b7\u00b5\u00bc\u00b4\u008d\u00b0\u00ab\u00a4\u0091\u00bd\u00ad\u00b9\u00a5\u00b9\u00b0\u009a\u00a4\u00a6\u00ae\u00af\u00a7\u00b1"));
                    } catch (Throwable unused) {
                    }
                    String string = sb6.toString();
                    sb6.delete(0, sb6.length());
                    sb6.append(((y95.c.class.hashCode() >>> 31) | 1) ^ 1);
                    if (!sb6.toString().equals(y95.c.b(string, sb6.toString()))) {
                        yo3.l.INSTANCE.me(Integer.MIN_VALUE);
                    }
                }
            }
            z16 = false;
        } else {
            z16 = true;
        }
        if (z16) {
            return super.getText();
        }
        m2.n(f200739g, new Throwable(), "check point 0.", new Object[0]);
        if (!y95.c.a() && !eo.m.d()) {
            return super.getText();
        }
        StringBuilder sb7 = new StringBuilder(8);
        try {
            sb7.append(ke3.b.a("\u00bb\u00b5\u00b3\u00b8\u00b2\u00b2\u0089\u00a7\u00a2\u00be\u00a6\u008c\u00bc\u00ac\u0091\u00ad\u00a4\u00a6\u00a9\u00a0\u009b\u00a3\u00a3\u00b3\u00a3\u00a9\u00a7\u00b1"));
        } catch (Throwable unused2) {
        }
        String string2 = sb7.toString();
        sb7.delete(0, sb7.length());
        sb7.append(((y95.c.class.hashCode() >>> 31) | 1) ^ 1);
        return (CharSequence) (sb7.toString().equals(y95.c.b(string2, sb7.toString())) ^ true ? this.f200740d : super.getText());
    }

    public void setPrefix(String str) {
        this.f200742f = str;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        String strReplaceAll;
        String string = charSequence.toString();
        if (string == null || string.length() == 0) {
            strReplaceAll = "";
        } else {
            StringBuilder sb6 = new StringBuilder(7);
            for (int i16 = 0; i16 < 7; i16++) {
                sb6.append((char) ((6222620280936476253 >> ((6 - i16) * 8)) & 255));
            }
            String string2 = sb6.toString();
            sb6.delete(0, sb6.length());
            strReplaceAll = string.replaceAll(string2, sb6.toString());
        }
        this.f200740d = strReplaceAll;
        if (!x8.K0(this.f200742f) && !charSequence.toString().startsWith(this.f200742f)) {
            charSequence = this.f200742f + ((Object) charSequence);
        }
        if (this.f200741e < 4 && !x8.J0(charSequence) && Pattern.compile(".*?[a-zA-Z]+.*?").matcher(charSequence).matches()) {
            m2.j(f200739g, "force use std font", null);
            if (charSequence instanceof String) {
                charSequence = ((String) charSequence).toLowerCase();
            }
        }
        super.setText(charSequence, bufferType);
    }

    public void setTypeface(int i16) {
        this.f200741e = i16;
        try {
            setTypeface(Typeface.createFromAsset(getContext().getAssets(), r1.G(i16)));
        } catch (Exception e16) {
            m2.e(f200739g, "setTypeface() Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
    }

    public WalletTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f200740d = "";
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.tencent.mm.plugin.wxpay.j.f178372k, i16, 0);
        this.f200741e = typedArrayObtainStyledAttributes.getInteger(1, 4);
        this.f200742f = typedArrayObtainStyledAttributes.getString(0);
        typedArrayObtainStyledAttributes.recycle();
        try {
            setTypeface(Typeface.createFromAsset(getContext().getAssets(), r1.G(this.f200741e)));
        } catch (Exception e16) {
            m2.e(f200739g, "updateWalletTypeface() Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
    }
}
