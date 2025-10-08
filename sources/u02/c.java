package u02;

import android.content.Context;
import android.os.Looper;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import fs2.w;
import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public class c extends js2.g {
    public static final String A = a3.f181960a.getString(R.string.fgj);
    public static final Pattern B = Pattern.compile("['\r\n' | '\n']+");
    public static final q3 C = new q3(Looper.getMainLooper());

    /* renamed from: q */
    public w f368770q;

    /* renamed from: r */
    public boolean f368771r;

    /* renamed from: s */
    public CharSequence f368772s;

    /* renamed from: t */
    public CharSequence f368773t;

    /* renamed from: u */
    public CharSequence f368774u;

    /* renamed from: v */
    public String f368775v;

    /* renamed from: w */
    public String f368776w;

    /* renamed from: x */
    public int f368777x;

    /* renamed from: y */
    public final b f368778y;

    /* renamed from: z */
    public final a f368779z;

    public c(int i16) {
        super(6, i16);
        this.f368778y = new b(this);
        this.f368779z = new a(this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:361:0x02e2. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:264:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x0430  */
    /* JADX WARN: Type inference failed for: r4v63, types: [java.lang.CharSequence] */
    @Override // js2.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.content.Context r19, js2.e r20, java.lang.Object... r21) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1160
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u02.c.a(android.content.Context, js2.e, java.lang.Object[]):void");
    }

    @Override // js2.g
    public int h() {
        return this.f368770q.f233158r;
    }

    @Override // js2.g
    public js2.f i() {
        return this.f368778y;
    }

    public final String m(Context context, d3 d3Var) {
        String strF0 = d3Var.F0();
        if (x8.K0(strF0)) {
            strF0 = d3Var.S0();
        }
        return x8.K0(strF0) ? context.getString(R.string.ffp) : strF0;
    }

    public final String n(d3 d3Var, boolean z16) {
        String strS0 = (!z16 || x8.K0(d3Var.F0())) ? d3Var.S0() : d3Var.F0();
        return x8.K0(strS0) ? d3Var.h1() : strS0;
    }
}
