package lz1;

import android.content.Context;
import android.content.res.Resources;
import android.os.CountDownTimer;
import android.os.Looper;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.facedetect.FaceProNative;
import com.tencent.mm.plugin.facedetect.model.FaceCharacteristicsResult;
import com.tencent.mm.plugin.facedetect.model.y;
import com.tencent.mm.plugin.facedetect.views.FaceNumberItemView;
import com.tencent.mm.plugin.facedetect.views.FaceNumberView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Database;

/* loaded from: classes13.dex */
public class w implements i {

    /* renamed from: a, reason: collision with root package name */
    public final String f301515a;

    /* renamed from: b, reason: collision with root package name */
    public final int f301516b;

    /* renamed from: c, reason: collision with root package name */
    public final f f301517c;

    /* renamed from: d, reason: collision with root package name */
    public String[] f301518d;

    /* renamed from: n, reason: collision with root package name */
    public final Animation f301528n;

    /* renamed from: o, reason: collision with root package name */
    public final Animation f301529o;

    /* renamed from: p, reason: collision with root package name */
    public final AnimationSet f301530p;

    /* renamed from: q, reason: collision with root package name */
    public final Animation f301531q;

    /* renamed from: y, reason: collision with root package name */
    public View f301539y;

    /* renamed from: e, reason: collision with root package name */
    public int f301519e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f301520f = 0;

    /* renamed from: g, reason: collision with root package name */
    public View f301521g = null;

    /* renamed from: h, reason: collision with root package name */
    public FaceNumberView f301522h = null;

    /* renamed from: i, reason: collision with root package name */
    public boolean f301523i = false;

    /* renamed from: j, reason: collision with root package name */
    public long f301524j = -1;

    /* renamed from: k, reason: collision with root package name */
    public boolean f301525k = false;

    /* renamed from: l, reason: collision with root package name */
    public boolean f301526l = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f301527m = false;

    /* renamed from: r, reason: collision with root package name */
    public final Object f301532r = new Object();

    /* renamed from: s, reason: collision with root package name */
    public boolean f301533s = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f301534t = false;

    /* renamed from: u, reason: collision with root package name */
    public g f301535u = null;

    /* renamed from: v, reason: collision with root package name */
    public final q3 f301536v = new m(this, Looper.getMainLooper());

    /* renamed from: w, reason: collision with root package name */
    public final CountDownTimer f301537w = new n(this, Database.DictDefaultMatchValue, 1000);

    /* renamed from: x, reason: collision with root package name */
    public final Runnable f301538x = new o(this);

    /* JADX WARN: Removed duplicated region for block: B:15:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public w(java.lang.String r12) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lz1.w.<init>(java.lang.String):void");
    }

    public static void j(w wVar) {
        wVar.f301520f = 0;
        synchronized (wVar.f301532r) {
            wVar.f301526l = false;
        }
        wVar.p();
        wVar.f301527m = true;
        if (wVar.f301519e == 0) {
            m2.j("MicroMsg.NumberFaceMotion", "hy: triggered start record", null);
            f fVar = wVar.f301517c;
            s sVar = new s(wVar);
            fVar.getClass();
            m2.j("MicroMsg.FaceVoiceRecordLogic", "start record", null);
            ot4.d.c(new d(fVar, sVar, null), "FaceVoice_record", 10);
            FaceProNative faceProNative = y.INSTANCE.f94508d.f94510i.f94509a;
            if (faceProNative == null) {
                m2.e("MicroMsg.FaceDetectNativeManager", "hy: startRecord not init", null);
            } else {
                faceProNative.engineStartRecord();
            }
        }
        x3.i(new t(wVar), 2000L);
    }

    public static void k(w wVar) {
        long j16 = wVar.f301524j;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        m2.j("MicroMsg.NumberFaceMotion", "hy: delta after request", null);
        if (jElapsedRealtime < 0) {
            m2.s("MicroMsg.NumberFaceMotion", "hy: too fast. regard as fake", null);
        } else if (jElapsedRealtime >= 1000) {
            wVar.f301537w.start();
        } else {
            m2.s("MicroMsg.NumberFaceMotion", "hy: too fast. wait until normal", null);
            x3.i(new u(wVar), 1000 - jElapsedRealtime);
        }
    }

    @Override // lz1.i
    public h a() {
        return new h(90004, "user cancelled in processing");
    }

    @Override // lz1.i
    public void b(String str) {
        ((TextView) this.f301539y.findViewById(R.id.h0f)).setText(str);
    }

    @Override // lz1.i
    public boolean c(FaceCharacteristicsResult faceCharacteristicsResult) {
        this.f301525k = true;
        return this.f301534t;
    }

    @Override // lz1.i
    public g d() {
        return this.f301535u;
    }

    @Override // lz1.i
    public void e(Context context, ViewGroup viewGroup, ViewGroup viewGroup2) throws Resources.NotFoundException {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.aad, viewGroup2);
        this.f301521g = viewInflate;
        this.f301522h = (FaceNumberView) viewInflate.findViewById(R.id.don);
        this.f301539y = LayoutInflater.from(context).inflate(R.layout.aab, viewGroup);
        n(this.f301518d.length, -1);
        TextView textViewM = m();
        Animation animation = this.f301528n;
        textViewM.startAnimation(animation);
        FaceNumberView faceNumberView = this.f301522h;
        if (faceNumberView != null) {
            faceNumberView.setVisibility(0);
            this.f301522h.startAnimation(animation);
            this.f301519e = 0;
            o(false);
            this.f301520f = -1;
            p();
            boolean z16 = x8.f182599a;
            SystemClock.elapsedRealtime();
            this.f301524j = SystemClock.elapsedRealtime();
            this.f301533s = false;
        }
    }

    @Override // lz1.i
    public boolean f(int i16, CharSequence charSequence) {
        this.f301525k = true;
        return this.f301534t;
    }

    @Override // lz1.i
    public boolean g(FaceCharacteristicsResult faceCharacteristicsResult) {
        this.f301525k = false;
        return this.f301534t;
    }

    @Override // lz1.i
    public void h() {
        FaceNumberItemView[] faceNumberItemViewArr;
        this.f301533s = true;
        this.f301534t = false;
        f fVar = this.f301517c;
        fVar.c();
        m2.j("MicroMsg.FaceVoiceRecordLogic", "hy: recycling voice.", null);
        fVar.f301476a = null;
        fVar.b();
        if (oz1.s.e().f323253h && oz1.s.e().h()) {
            wk.c cVarF = oz1.s.e().f();
            synchronized (fVar.f301482g) {
                fVar.f301482g.remove(cVarF);
            }
            if (this.f301523i) {
                oz1.s.e().l(null);
            } else {
                oz1.s.e().d();
            }
        }
        this.f301537w.cancel();
        this.f301536v.removeCallbacksAndMessages(null);
        FaceNumberView faceNumberView = this.f301522h;
        if (faceNumberView != null && (faceNumberItemViewArr = faceNumberView.f94609g) != null && faceNumberItemViewArr.length > 0) {
            int i16 = 0;
            while (true) {
                FaceNumberItemView[] faceNumberItemViewArr2 = faceNumberView.f94609g;
                if (i16 >= faceNumberItemViewArr2.length) {
                    break;
                }
                faceNumberItemViewArr2[i16].f94599d.e();
                i16++;
            }
        }
        if (this.f301521g != null) {
            this.f301523i = false;
            this.f301521g = null;
            this.f301522h = null;
        }
    }

    @Override // lz1.i
    public boolean i() {
        return this.f301523i;
    }

    public final String l(int i16) {
        if (i16 == 1) {
            return a3.f181960a.getString(R.string.c7a);
        }
        if (i16 == 2) {
            return a3.f181960a.getString(R.string.c7b);
        }
        if (i16 == 3) {
            return a3.f181960a.getString(R.string.c7d);
        }
        if (i16 == 4) {
            return a3.f181960a.getString(R.string.c7e);
        }
        m2.e("MicroMsg.NumberFaceMotion", "hy: unknown length!!", null);
        return "";
    }

    public TextView m() {
        View view = this.f301521g;
        if (view != null) {
            return (TextView) view.findViewById(R.id.h0f);
        }
        return null;
    }

    public final void n(int i16, int i17) {
        String string;
        m2.j("MicroMsg.NumberFaceMotion", "groupIndex: %d, itemDataLength: %d", Integer.valueOf(i17), Integer.valueOf(i16));
        if (m() != null) {
            if (i16 == 1) {
                m().setText(a3.f181960a.getString(R.string.c7h));
                return;
            }
            TextView textViewM = m();
            if (i17 == -1) {
                Context context = a3.f181960a;
                Object[] objArr = new Object[1];
                objArr[0] = i16 != 2 ? l(i16) : context.getString(R.string.c7c);
                string = context.getString(R.string.c7g, objArr);
            } else {
                string = a3.f181960a.getString(R.string.c7f, l(this.f301519e + 1));
            }
            textViewM.setText(string);
            if (i17 >= 1) {
                m2.j("MicroMsg.NumberFaceMotion", "start %d group number", Integer.valueOf(i17 + 1));
                FaceProNative faceProNative = y.INSTANCE.f94508d.f94510i.f94509a;
                if (faceProNative == null) {
                    m2.e("MicroMsg.FaceDetectNativeManager", "hy: startRecord not init", null);
                } else {
                    faceProNative.engineGroupChange();
                }
            }
        }
    }

    public final void o(boolean z16) throws Resources.NotFoundException {
        if (this.f301522h != null) {
            n(this.f301518d.length, this.f301519e);
            this.f301522h.setNumberLengthAndInflate(this.f301518d[this.f301519e].length());
            this.f301527m = false;
            if (!z16) {
                x3.i(new r(this), 500L);
                return;
            }
            q qVar = new q(this);
            Animation animation = this.f301528n;
            animation.setAnimationListener(qVar);
            View view = this.f301521g;
            if (view != null) {
                view.startAnimation(animation);
            }
        }
    }

    public final void p() {
        FaceNumberView faceNumberView = this.f301522h;
        if (faceNumberView != null) {
            int i16 = this.f301519e;
            if (i16 >= 0) {
                faceNumberView.a(this.f301518d[i16].substring(0, this.f301520f + 1));
            } else {
                faceNumberView.a(null);
            }
        }
    }
}
