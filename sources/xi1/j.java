package xi1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import com.google.protobuf.y6;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.wechat.mm.biz.m3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f424004a = new j();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f424005b = oh5.h.a(i.f424003d);

    public final String a() {
        return j1.b().j() + "_BizFusionSummaryContent";
    }

    public final r4 b() {
        return (r4) ((oh5.n) f424005b).getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01f7  */
    /* JADX WARN: Type inference failed for: r11v22, types: [java.lang.CharSequence[]] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r3v48, types: [java.lang.CharSequence[]] */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.lang.CharSequence[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.CharSequence c(int r23, android.content.Context r24, com.tencent.mm.storage.p3 r25) {
        /*
            Method dump skipped, instructions count: 970
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xi1.j.c(int, android.content.Context, com.tencent.mm.storage.p3):java.lang.CharSequence");
    }

    public final SpannableString d(int i16, Context context) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        Drawable drawable = context.getResources().getDrawable(R.drawable.bxr);
        kotlin.jvm.internal.o.f(drawable, "getDrawable(...)");
        drawable.setBounds(0, 0, i16, i16);
        y45.n nVar = new y45.n(drawable, 1);
        SpannableString spannableString = new SpannableString("@");
        spannableString.setSpan(nVar, 0, 1, 33);
        return spannableString;
    }

    public final boolean e() {
        byte[] bArrJ = b().j(a());
        if (bArrJ == null) {
            return false;
        }
        if (bArrJ.length == 0) {
            return false;
        }
        try {
            new m3().parseFrom(bArrJ);
            return true;
        } catch (y6 unused) {
            return false;
        }
    }

    public final void f(m3 m3Var) {
        if (m3Var == null) {
            m2.j("MicroMsg.BizDigestUtil", "updateFusionDigest fusionSummary is null", null);
            return;
        }
        byte[] byteArray = m3Var.toByteArray();
        kotlin.jvm.internal.o.d(byteArray);
        if (byteArray.length == 0) {
            m2.s("MicroMsg.BizDigestUtil", "updateFusionDigest with empty fusionSummary", null);
            return;
        }
        m2.j("MicroMsg.BizDigestUtil", "updateFusionDigest ret: " + b().D(a(), byteArray), null);
    }
}
