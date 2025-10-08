package be1;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import com.tencent.mm.pointers.PInt;

/* loaded from: classes10.dex */
public class a implements h {
    @Override // be1.h
    public SpannableString Q8(Context context, CharSequence charSequence, float f16) {
        if (charSequence == null) {
            return null;
        }
        return new SpannableString(charSequence);
    }

    @Override // be1.h
    public g f2(int i16) {
        return null;
    }

    @Override // be1.h
    public Spannable lg(Context context, Spannable spannable, int i16, PInt pInt, Spannable.Factory factory) {
        return spannable;
    }
}
