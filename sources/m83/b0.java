package m83;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.plugin.voip.video.render.VoIPRenderTextureView;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public final class b0 implements com.tencent.mm.plugin.multitalk.model.a0 {

    /* renamed from: d */
    public final Context f303370d;

    /* renamed from: e */
    public final b f303371e;

    /* renamed from: f */
    public View f303372f;

    /* renamed from: g */
    public z f303373g;

    /* renamed from: h */
    public final a0 f303374h;

    /* renamed from: i */
    public ViewGroup f303375i;

    /* renamed from: m */
    public int f303376m;

    public b0(Context context, b statusManager) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(statusManager, "statusManager");
        this.f303370d = context;
        this.f303371e = statusManager;
        this.f303374h = new a0(this, statusManager);
        this.f303376m = -1;
    }

    @Override // com.tencent.mm.plugin.multitalk.model.a0
    public void a(String userName, Bitmap bm6, int i16, int i17) {
        z zVar;
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(bm6, "bm");
        z zVar2 = this.f303373g;
        if ((zVar2 != null ? zVar2.f303555g : null) != null) {
            if (kotlin.jvm.internal.o.b(userName, zVar2 != null ? zVar2.f303555g : null)) {
                if ((e3.sa().o().c(userName) == 100 || e3.sa().o().c(userName) == 104) && (zVar = this.f303373g) != null) {
                    synchronized (zVar) {
                        if (zVar.f303551c == null) {
                            m2.e("MicroMsg.ScreenProjectAvatarCellLayout", "drawVideo view is null", null);
                            return;
                        }
                        if (zVar.f303562n) {
                            m2.e("MicroMsg.ScreenProjectAvatarCellLayout", "renderVideoBitmap img false cause isDoingAnimationChange", null);
                            return;
                        }
                        if (zVar.c(userName, bm6, i16, i17, 1)) {
                            return;
                        }
                        ImageView imageView = zVar.f303552d;
                        if (imageView != null) {
                            imageView.setVisibility(8);
                        }
                        VoIPRenderTextureView voIPRenderTextureView = zVar.f303551c;
                        if (voIPRenderTextureView != null) {
                            voIPRenderTextureView.setVisibility(0);
                        }
                        zVar.e(bm6, i16, i17, 1);
                        ((rd5.t0) rd5.t0.f344539d).B(new w(zVar, userName));
                    }
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.multitalk.model.a0
    public void b() {
    }

    public final void c(boolean z16) {
        z zVar;
        Integer numValueOf;
        z zVar2;
        Integer numValueOf2;
        if (!z16) {
            z zVar3 = this.f303373g;
            if (((zVar3 == null || (numValueOf = Integer.valueOf(zVar3.f303549a.getVisibility())) == null || numValueOf.intValue() != 4) ? false : true) || (zVar = this.f303373g) == null) {
                return;
            }
            zVar.f303553e = 0;
            RelativeLayout relativeLayout = zVar.f303549a;
            relativeLayout.setAlpha(1.0f);
            relativeLayout.setVisibility(0);
            relativeLayout.clearAnimation();
            relativeLayout.animate().alpha(0.0f).setDuration(300L).setListener(new x(zVar)).start();
            return;
        }
        z zVar4 = this.f303373g;
        if (((zVar4 == null || (numValueOf2 = Integer.valueOf(zVar4.f303549a.getVisibility())) == null || numValueOf2.intValue() != 0) ? false : true) || (zVar2 = this.f303373g) == null) {
            return;
        }
        zVar2.f();
        zVar2.a(zVar2.f303550b.f());
        RelativeLayout relativeLayout2 = zVar2.f303549a;
        relativeLayout2.setAlpha(0.0f);
        relativeLayout2.setVisibility(0);
        relativeLayout2.clearAnimation();
        relativeLayout2.animate().alpha(1.0f).setDuration(300L).setListener(new y(zVar2)).start();
    }

    public final String d() {
        String str;
        z zVar = this.f303373g;
        return (zVar == null || (str = zVar.f303555g) == null) ? "" : str;
    }

    public final void e(ViewGroup rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.f303375i = rootView;
        View viewInflate = View.inflate(this.f303370d, R.layout.c3j, rootView);
        this.f303372f = viewInflate;
        RelativeLayout relativeLayout = viewInflate != null ? (RelativeLayout) viewInflate.findViewById(R.id.a9w) : null;
        kotlin.jvm.internal.o.e(relativeLayout, "null cannot be cast to non-null type android.widget.RelativeLayout");
        this.f303373g = new z(relativeLayout, this.f303371e);
    }

    public final boolean f(ArrayList speakers) {
        String strD;
        kotlin.jvm.internal.o.g(speakers, "speakers");
        a0 a0Var = this.f303374h;
        a0Var.getClass();
        b0 b0Var = a0Var.f303364d;
        z zVar = b0Var.f303373g;
        Long lValueOf = null;
        Long l16 = zVar != null ? zVar.f303557i : null;
        if (l16 == null) {
            strD = (String) speakers.get(ji5.p.i(ji5.p.l(0, speakers.size()), hi5.e.f262034d));
        } else {
            long jLongValue = l16.longValue();
            boolean z16 = x8.f182599a;
            strD = (SystemClock.elapsedRealtime() - jLongValue < 3000 || speakers.contains(b0Var.d())) ? b0Var.d() : (String) speakers.get(ji5.p.i(ji5.p.l(0, speakers.size()), hi5.e.f262034d));
        }
        z zVar2 = b0Var.f303373g;
        if (zVar2 != null) {
            if (strD != null) {
                boolean z17 = x8.f182599a;
                lValueOf = Long.valueOf(SystemClock.elapsedRealtime());
            }
            zVar2.f303557i = lValueOf;
            zVar2.f303555g = strD;
        }
        b0Var.c(true);
        return true;
    }

    public final void g() {
        a0 a0Var = this.f303374h;
        h1 h1Var = a0Var.f303366f;
        if (h1Var != null) {
            e4 e4Var = h1Var.f303439b;
            if (e4Var != null) {
                e4Var.removeCallbacksAndMessages(null);
            }
            e4 e4Var2 = h1Var.f303439b;
            if (e4Var2 != null) {
                e4Var2.d();
            }
            e4 e4Var3 = h1Var.f303439b;
            if (e4Var3 != null) {
                e4Var3.quitSafely();
            }
        }
        e3.sa().q().h(a0Var);
    }

    @Override // com.tencent.mm.plugin.multitalk.model.a0
    /* renamed from: getAvatarIv */
    public ImageView getF141532g() {
        return null;
    }

    @Override // com.tencent.mm.plugin.multitalk.model.a0
    /* renamed from: getUsername */
    public String getF141535m() {
        String str;
        z zVar = this.f303373g;
        return (zVar == null || (str = zVar.f303555g) == null) ? "" : str;
    }

    public final void h(String userName) {
        z zVar;
        kotlin.jvm.internal.o.g(userName, "userName");
        z zVar2 = this.f303373g;
        boolean z16 = false;
        if (zVar2 != null && zVar2.f303553e == 1) {
            z16 = true;
        }
        if ((z16 && e3.sa().f141364q.contains(userName)) || (zVar = this.f303373g) == null) {
            return;
        }
        zVar.d(userName);
    }

    public final void i(boolean z16) {
        z zVar;
        Integer numValueOf;
        z zVar2 = this.f303373g;
        if (((zVar2 == null || (numValueOf = Integer.valueOf(zVar2.f303549a.getVisibility())) == null || numValueOf.intValue() != 0) ? false : true) && (!wk5.n0.K(d())) && (zVar = this.f303373g) != null) {
            zVar.a(zVar.f303550b.f());
            View view = zVar.f303560l;
            if (view == null) {
                return;
            }
            int i16 = z16 ? 0 : 4;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectAvatarCellLayout", "doShowOrHideSpeakerVoice", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectAvatarCellLayout", "doShowOrHideSpeakerVoice", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
