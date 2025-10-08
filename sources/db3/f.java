package db3;

import android.content.Context;
import android.os.SystemClock;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.uniComments.h2;
import com.tencent.mm.plugin.finder.uniComments.q3;
import com.tencent.mm.plugin.mv.ui.uic.MusicMvMainUIC;
import com.tencent.mm.plugin.mv.ui.uic.MusicMvSongInfoUIC;
import com.tencent.mm.plugin.mv.ui.uic.e1;
import com.tencent.mm.plugin.mv.ui.uic.n0;
import com.tencent.mm.plugin.mv.ui.uic.q7;
import com.tencent.mm.plugin.mv.ui.view.z3;
import com.tencent.mm.plugin.thumbplayer.view.MultiMediaEffectVideoLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import g32.i4;
import java.util.ArrayList;
import pn2.f0;
import wq4.es2;
import wq4.fs2;
import wq4.vh4;
import xa3.j0;

/* loaded from: classes9.dex */
public final class f extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: d */
    public final s0 f209782d;

    /* renamed from: e */
    public final e f209783e;

    /* renamed from: f */
    public final /* synthetic */ b0 f209784f;

    public f(b0 b0Var, s0 holder, e item, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        this.f209784f = b0Var;
        this.f209782d = holder;
        this.f209783e = item;
    }

    public final WeImageView a(s0 s0Var, ViewGroup viewGroup) {
        WeImageView weImageView = new WeImageView(s0Var.f20431e);
        weImageView.setVisibility(4);
        Context context = s0Var.f20431e;
        int dimension = (int) context.getResources().getDimension(R.dimen.dh);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimension, dimension);
        layoutParams.gravity = 17;
        weImageView.setLayoutParams(layoutParams);
        weImageView.setImageResource(R.raw.finder_full_like);
        weImageView.setIconColor(context.getResources().getColor(R.color.Red_90));
        viewGroup.addView(weImageView);
        return weImageView;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
    public boolean onContextClick(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/convert/MvItemConvert$ItemGestureListener", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnContextClick = super.onContextClick(motionEvent);
        ie0.a.i(zOnContextClick, this, "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert$ItemGestureListener", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
        return zOnContextClick;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent e16) {
        b0 b0Var;
        s0 s0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/convert/MvItemConvert$ItemGestureListener", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        m2.j("MicroMsg.Mv.MvItemConvert", "onDoubleTap", null);
        xa3.t tVar = xa3.u.A;
        e eVar = this.f209783e;
        boolean zE = tVar.e(eVar.f209781d);
        f0 f0Var = f0.f329013a;
        b0 b0Var2 = this.f209784f;
        s0 s0Var2 = this.f209782d;
        if (zE) {
            ViewGroup viewGroup = (ViewGroup) s0Var2.itemView.findViewById(R.id.ghl);
            kotlin.jvm.internal.o.d(viewGroup);
            b0Var = b0Var2;
            s0Var = s0Var2;
            f0.n(f0Var, a(s0Var2, viewGroup), 1.4f, e16, true, viewGroup.getY(), 0L, 32, null);
            if (!eVar.f209781d.f421977n) {
                b0.n(b0Var, s0Var, eVar, 2);
                b0Var.s(s0Var, eVar);
            }
        } else {
            b0Var = b0Var2;
            s0Var = s0Var2;
        }
        if (b0Var.f209772h) {
            ViewGroup viewGroup2 = (ViewGroup) s0Var.itemView.findViewById(R.id.ghl);
            kotlin.jvm.internal.o.d(viewGroup2);
            f0.n(f0Var, a(s0Var, viewGroup2), 1.4f, e16, true, viewGroup2.getY(), 0L, 32, null);
            AppCompatActivity activity = b0Var.f209769e;
            kotlin.jvm.internal.o.g(activity, "activity");
            c1 c1VarA = d05.z.f207384a.a(activity).a(n0.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            n0 n0Var = (n0) c1VarA;
            b0Var.getClass();
            WeImageView weImageView = (WeImageView) s0Var.itemView.findViewById(R.id.h6l);
            boolean z16 = !n0Var.D;
            if (z16) {
                n0Var.D = z16;
                h2 h2Var = q3.F;
                if (z16) {
                    weImageView.setImageResource(R.raw.icons_filled_like);
                    weImageView.setIconColor(s0Var.itemView.getResources().getColor(R.color.ac));
                    h2Var.a(n0Var.f142495i, 1L, 1L);
                } else {
                    weImageView.setImageResource(R.raw.icons_filled_like);
                    weImageView.setIconColor(s0Var.itemView.getResources().getColor(R.color.an));
                    h2Var.a(n0Var.f142495i, 2L, 1L);
                }
                TextView textView = (TextView) s0Var.itemView.findViewById(R.id.i1i);
                if (z16) {
                    int i16 = n0Var.C + 1;
                    n0Var.C = i16;
                    textView.setText(b0Var.o(i16));
                } else {
                    int i17 = n0Var.C;
                    if (i17 <= 1 || z16) {
                        textView.setText(s0Var.itemView.getResources().getString(R.string.h3y));
                    } else {
                        int i18 = i17 - 1;
                        n0Var.C = i18;
                        textView.setText(b0Var.o(i18));
                    }
                }
                bm2.f fVar = new bm2.f(new em2.b(n0Var.A, n0Var.B));
                int i19 = z16 ? 1 : 2;
                com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                es2 es2Var = new es2();
                em2.b bVar = fVar.f16995m;
                es2Var.f398459f = bVar.f222080a;
                es2Var.f398460g = bVar.f222081b;
                es2Var.f398466p = null;
                es2Var.f398457d = i4.f235504a.a(6989);
                es2Var.f398458e = System.currentTimeMillis();
                es2Var.f398463m = i19;
                lVar.f66574a = es2Var;
                lVar.f66575b = new fs2();
                lVar.f66576c = "/cgi-bin/micromsg-bin/finderunilike";
                lVar.f66577d = 6989;
                fVar.k(lVar.a());
                fVar.j();
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert$ItemGestureListener", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/convert/MvItemConvert$ItemGestureListener", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        super.onLongPress(e16);
        b0 b0Var = this.f209784f;
        AppCompatActivity activity = b0Var.f209769e;
        kotlin.jvm.internal.o.g(activity, "activity");
        z3 z3Var = ((e1) d05.z.f207384a.a(activity).a(e1.class)).f142294g;
        if (z3Var.isShowing()) {
            z3Var.dismiss();
        }
        e eVar = this.f209783e;
        xa3.u musicMv = eVar.f209781d;
        kotlin.jvm.internal.o.g(musicMv, "musicMv");
        int i16 = musicMv.f421979p;
        boolean z16 = true;
        if (i16 != 1 && i16 != 4) {
            z16 = false;
        }
        if (z16) {
            s0 s0Var = this.f209782d;
            s0Var.itemView.performHapticFeedback(0, 2);
            AppCompatActivity activity2 = b0Var.f209769e;
            kotlin.jvm.internal.o.g(activity2, "activity");
            ((q7) d05.z.f207384a.a(activity2).a(q7.class)).B3(s0Var, eVar.f209781d, 3);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert$ItemGestureListener", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        m2.j("MicroMsg.Mv.MvItemConvert", "onSingleTapConfirmed", null);
        b0 b0Var = this.f209784f;
        AppCompatActivity activity = b0Var.f209769e;
        kotlin.jvm.internal.o.g(activity, "activity");
        boolean z16 = ((n0) d05.z.f207384a.a(activity).a(n0.class)).f142503t;
        s0 s0Var = this.f209782d;
        if (z16) {
            AppCompatActivity activity2 = b0Var.f209769e;
            kotlin.jvm.internal.o.g(activity2, "activity");
            ((n0) d05.z.f207384a.a(activity2).a(n0.class)).f142503t = false;
            e eVar = this.f209783e;
            b0Var.r(s0Var, eVar);
            b0Var.p(s0Var, eVar);
        } else {
            AppCompatActivity activity3 = b0Var.f209769e;
            kotlin.jvm.internal.o.g(activity3, "activity");
            d05.z zVar = d05.z.f207384a;
            c1 c1VarA = zVar.a(activity3).a(n0.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            n0 n0Var = (n0) c1VarA;
            c1 c1VarA2 = zVar.a(activity3).a(MusicMvSongInfoUIC.class);
            kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
            MusicMvSongInfoUIC musicMvSongInfoUIC = (MusicMvSongInfoUIC) c1VarA2;
            boolean zI = ca3.t.g().a().i();
            j0 j0Var = j0.f421921a;
            if (zI) {
                m2.j("MicroMsg.Mv.MvItemConvert", "onSingleTap, stop music", null);
                iv0.m.f();
                j0Var.k(activity3, n0Var.f142495i, 2);
                vh4 vh4Var = (vh4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(activity3, 7, vh4.class);
                if (vh4Var != null) {
                    vh4Var.f412534q = SystemClock.elapsedRealtime();
                }
                vh4 vh4Var2 = (vh4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(activity3, 7, vh4.class);
                Integer numValueOf = vh4Var2 != null ? Integer.valueOf(vh4Var2.f412536s + 1) : null;
                vh4 vh4Var3 = (vh4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(activity3, 7, vh4.class);
                if (vh4Var3 != null) {
                    vh4Var3.f412536s = numValueOf.intValue();
                }
                musicMvSongInfoUIC.I3();
                musicMvSongInfoUIC.J3();
                musicMvSongInfoUIC.C3();
                KeyEvent.Callback callbackFindViewById = s0Var.itemView.findViewById(R.id.k0o);
                d74.c cVar = callbackFindViewById instanceof d74.c ? (d74.c) callbackFindViewById : null;
                if (cVar != null) {
                    ((MultiMediaEffectVideoLayout) cVar).a();
                }
            } else {
                if (ca3.t.g().a().g()) {
                    ((MusicMvMainUIC) zVar.a(activity3).a(MusicMvMainUIC.class)).Q3(s0Var.getAdapterPosition());
                    ca3.t.g().a().resume();
                } else {
                    ca3.t.g().d(iv0.m.b());
                }
                musicMvSongInfoUIC.D3();
                musicMvSongInfoUIC.E3();
                musicMvSongInfoUIC.G3();
                KeyEvent.Callback callbackFindViewById2 = s0Var.itemView.findViewById(R.id.k0o);
                d74.c cVar2 = callbackFindViewById2 instanceof d74.c ? (d74.c) callbackFindViewById2 : null;
                if (cVar2 != null) {
                    ((MultiMediaEffectVideoLayout) cVar2).c();
                }
                j0Var.k(activity3, n0Var.f142495i, 1);
                vh4 vh4Var4 = (vh4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(activity3, 7, vh4.class);
                if (vh4Var4 != null) {
                    long j16 = vh4Var4.f412534q;
                    if (j16 > 0) {
                        long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
                        m2.j("MicroMsg.Mv.MvItemConvert", "accumulate pauseTime:" + jElapsedRealtime, null);
                        vh4Var4.f412533p = vh4Var4.f412533p + jElapsedRealtime;
                        vh4Var4.f412534q = -1L;
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/convert/MvItemConvert$ItemGestureListener", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        ie0.a.i(false, this, "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert$ItemGestureListener", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return false;
    }
}
