package ea2;

import android.text.SpannableString;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class o extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final tb2.e f220020e;

    /* renamed from: f, reason: collision with root package name */
    public final da2.c f220021f;

    /* renamed from: g, reason: collision with root package name */
    public final String f220022g;

    public o(tb2.e buContext, da2.c callback) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f220020e = buContext;
        this.f220021f = callback;
        this.f220022g = n();
    }

    @Override // c75.r
    public int e() {
        return R.layout.atb;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x018c  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r27, c75.c r28, int r29, int r30, boolean r31, java.util.List r32) {
        /*
            Method dump skipped, instructions count: 820
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ea2.o.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    public String n() {
        return "MicVisitorLinkUserConvert";
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0107, code lost:
    
        if ((r14 != null && r14.f334440g == 2) != false) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o(android.widget.TextView r12, xd2.p r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ea2.o.o(android.widget.TextView, xd2.p, boolean):void");
    }

    public void p(TextView nicknameTv, SpannableString nickName) {
        kotlin.jvm.internal.o.g(nicknameTv, "nicknameTv");
        kotlin.jvm.internal.o.g(nickName, "nickName");
        nicknameTv.setText(nickName);
    }
}
