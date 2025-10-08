package ea2;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import wk5.n0;

/* loaded from: classes3.dex */
public final class p extends o {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(tb2.e buContext, da2.c callback) {
        super(buContext, callback);
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(callback, "callback");
    }

    @Override // ea2.o
    public String n() {
        return "VisitorSearchUserConvert";
    }

    @Override // ea2.o
    public void p(TextView nicknameTv, SpannableString nickName) {
        kotlin.jvm.internal.o.g(nicknameTv, "nicknameTv");
        kotlin.jvm.internal.o.g(nickName, "nickName");
        this.f220021f.getClass();
        if (n0.I(nickName, "", 0, false, 6, null) >= 0) {
            int I = n0.I(nickName, "", 0, false, 6, null);
            int i16 = I + 0;
            if (I < 0 || i16 >= nickName.length() || I > i16) {
                m2.s(this.f220022g, "invalid index beginIndex:" + I + " endIndex:" + i16 + " nickName:" + ((Object) nickName) + " keyword:", null);
            } else {
                nickName.setSpan(new ForegroundColorSpan(nicknameTv.getContext().getResources().getColor(R.color.aaq)), I, i16, 33);
            }
        }
        super.p(nicknameTv, nickName);
    }
}
