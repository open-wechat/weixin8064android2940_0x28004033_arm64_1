package ko1;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanOtherAccountUI;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes10.dex */
public final class m6 implements io1.w {

    /* renamed from: a */
    public final String f292241a;

    /* renamed from: b */
    public final String f292242b;

    /* renamed from: c */
    public long f292243c;

    /* renamed from: d */
    public int f292244d;

    /* renamed from: e */
    public long f292245e;

    /* renamed from: f */
    public final /* synthetic */ CleanOtherAccountUI f292246f;

    /* renamed from: g */
    public final /* synthetic */ boolean f292247g;

    /* renamed from: h */
    public final /* synthetic */ ho1.k0 f292248h;

    /* renamed from: i */
    public final /* synthetic */ long f292249i;

    /* renamed from: j */
    public final /* synthetic */ View f292250j;

    /* renamed from: k */
    public final /* synthetic */ View f292251k;

    /* renamed from: l */
    public final /* synthetic */ View f292252l;

    /* renamed from: m */
    public final /* synthetic */ TextView f292253m;

    /* renamed from: n */
    public final /* synthetic */ TextView f292254n;

    /* renamed from: o */
    public final /* synthetic */ boolean f292255o;

    /* renamed from: p */
    public final /* synthetic */ TextView f292256p;

    /* renamed from: q */
    public final /* synthetic */ TextView f292257q;

    /* renamed from: r */
    public final /* synthetic */ int f292258r;

    /* renamed from: s */
    public final /* synthetic */ TextView f292259s;

    /* renamed from: t */
    public final /* synthetic */ TextView f292260t;

    public m6(CleanOtherAccountUI cleanOtherAccountUI, boolean z16, ho1.k0 k0Var, long j16, View view, View view2, View view3, TextView textView, TextView textView2, boolean z17, TextView textView3, TextView textView4, int i16, TextView textView5, TextView textView6) {
        this.f292246f = cleanOtherAccountUI;
        this.f292247g = z16;
        this.f292248h = k0Var;
        this.f292249i = j16;
        this.f292250j = view;
        this.f292251k = view2;
        this.f292252l = view3;
        this.f292253m = textView;
        this.f292254n = textView2;
        this.f292255o = z17;
        this.f292256p = textView3;
        this.f292257q = textView4;
        this.f292258r = i16;
        this.f292259s = textView5;
        this.f292260t = textView6;
        String string = cleanOtherAccountUI.getString(R.string.ey3);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        this.f292241a = string;
        String string2 = cleanOtherAccountUI.getString(R.string.d4a);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        this.f292242b = string2;
    }

    @Override // io1.w
    public void a(int i16, long j16) throws InterruptedException {
        this.f292244d = i16;
        this.f292243c = j16;
        c(i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02bf  */
    @Override // io1.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(boolean r35, long r36, int r38) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 813
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ko1.m6.b(boolean, long, int):void");
    }

    public final void c(int i16) throws InterruptedException {
        int i17;
        ho1.l0.f(2, this.f292246f.f90398f);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f292245e;
        if (i16 <= 0 || jCurrentTimeMillis <= 0 || (i17 = this.f292258r) <= 0) {
            return;
        }
        int iF = ji5.p.f((i16 * 100) / i17, 0, 100);
        int i18 = (int) (((this.f292258r - i16) / (i16 / jCurrentTimeMillis)) / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL);
        ((rd5.t0) rd5.t0.f344539d).B(new l6(this.f292259s, this, iF, this.f292260t, i18 < 0 ? 0 : i18));
    }
}
