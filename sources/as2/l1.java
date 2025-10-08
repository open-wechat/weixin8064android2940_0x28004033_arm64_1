package as2;

import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.Vibrator;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.forcenotify.ui.view.StackLayoutManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class l1 extends g implements e10.r {
    public static final n0 I = new n0(null);

    /* renamed from: J */
    public static final oh5.g f8955J = oh5.h.a(m0.f8971d);
    public boolean E;

    /* renamed from: m */
    public StackLayoutManager f8956m;

    /* renamed from: n */
    public RecyclerView f8957n;

    /* renamed from: o */
    public View f8958o;

    /* renamed from: p */
    public View f8959p;

    /* renamed from: y */
    public MediaPlayer f8968y;

    /* renamed from: q */
    public final ArrayList f8960q = new ArrayList();

    /* renamed from: r */
    public final oh5.g f8961r = oh5.h.a(f1.f8930d);

    /* renamed from: s */
    public final oh5.g f8962s = oh5.h.a(g1.f8938d);

    /* renamed from: t */
    public final oh5.g f8963t = oh5.h.a(new q0(this));

    /* renamed from: u */
    public final oh5.g f8964u = oh5.h.a(new s0(this));

    /* renamed from: v */
    public final oh5.g f8965v = oh5.h.a(new k1(this));

    /* renamed from: w */
    public final AudioManager.OnAudioFocusChangeListener f8966w = p0.f8978d;

    /* renamed from: x */
    public final oh5.g f8967x = oh5.h.a(new j1(this));

    /* renamed from: z */
    public final Runnable f8969z = new r0(this);
    public final Runnable A = new d1(this);
    public final Runnable B = new e1(this);
    public final Runnable C = new i1(this);
    public final Runnable D = new a1(this);
    public int G = Integer.MAX_VALUE;
    public final t0 H = new t0(this);
    public final Runnable F = new l0(this);

    public l1(kotlin.jvm.internal.i iVar) {
    }

    public static final void d(l1 l1Var, String str) {
        c2 adapter;
        c2 adapter2;
        int i16;
        if (!((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(l1Var.b())) {
            m2.j("ForceNotify.MsgWindow", "removeMsgItem no permission, return", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = l1Var.f8960q;
        Iterator it = arrayList2.iterator();
        int i17 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            if (kotlin.jvm.internal.o.b(((yr2.c) next).f438946d, str)) {
                arrayList.add(Integer.valueOf(i17));
            }
            i17 = i18;
        }
        m2.j("ForceNotify.MsgWindow", "removeMsgItem id=" + str + " delete size = " + arrayList.size(), null);
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            int iIntValue = ((Number) it5.next()).intValue();
            if (iIntValue < arrayList2.size()) {
                StackLayoutManager stackLayoutManager = l1Var.f8956m;
                if ((stackLayoutManager != null && iIntValue == stackLayoutManager.n()) && (i16 = iIntValue + 1) < arrayList2.size()) {
                    l1Var.p(i16);
                } else {
                    if (iIntValue < 0 || iIntValue >= arrayList2.size()) {
                        return;
                    }
                    Object objRemove = arrayList2.remove(iIntValue);
                    kotlin.jvm.internal.o.f(objRemove, "removeAt(...)");
                    ((yr2.c) objRemove).o();
                    if (l1Var.j()) {
                        m2.j("ForceNotify.MsgWindow", "removeMsgItem id=" + str + " list empty, hide", null);
                        ((rd5.t0) rd5.t0.f344539d).B(new c(l1Var));
                    } else {
                        m2.j("ForceNotify.MsgWindow", "removeMsgItem id=" + str + " remove from recyclerView", null);
                        RecyclerView recyclerView = l1Var.f8957n;
                        if (recyclerView != null && (adapter2 = recyclerView.getAdapter()) != null) {
                            adapter2.notifyItemRemoved(iIntValue);
                        }
                        RecyclerView recyclerView2 = l1Var.f8957n;
                        if (recyclerView2 != null && (adapter = recyclerView2.getAdapter()) != null) {
                            adapter.notifyItemRangeChanged(iIntValue, arrayList2.size() - iIntValue);
                        }
                    }
                }
            }
        }
    }

    public static final void e(l1 l1Var) {
        ((q3) ((oh5.n) l1Var.f8962s).getValue()).removeCallbacks(l1Var.f8969z);
        l1Var.o(true);
        l1Var.E = false;
        l1Var.G = Integer.MAX_VALUE;
    }

    public void f(yr2.c item) {
        kotlin.jvm.internal.o.g(item, "item");
        ((rd5.t0) rd5.t0.f344539d).B(new o0(this, item));
    }

    public final void g(yr2.c cVar, boolean z16) throws IllegalStateException {
        c2 adapter;
        c2 adapter2;
        c2 adapter3;
        if (!((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(b())) {
            m2.j("ForceNotify.MsgWindow", "addMsgItem no permission, return", null);
            return;
        }
        ArrayList arrayList = this.f8960q;
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else if (kotlin.jvm.internal.o.b(((yr2.c) it.next()).f438946d, cVar.f438946d)) {
                break;
            } else {
                i16++;
            }
        }
        m2.j("ForceNotify.MsgWindow", "addMsgItem called, id=" + cVar.f438946d, null);
        String str = cVar.f438946d;
        if (i16 == -1) {
            arrayList.add(0, cVar);
            RecyclerView recyclerView = this.f8957n;
            if (recyclerView != null && (adapter3 = recyclerView.getAdapter()) != null) {
                adapter3.notifyItemInserted(0);
            }
            p(0);
            if (cVar.e() || cVar.f()) {
                q(cVar.e(), cVar.f());
            }
            if (z16) {
                cVar.g();
            }
            m2.j("ForceNotify.MsgWindow", "addMsgItem add new item, id=" + str, null);
            return;
        }
        if (i16 < 0 || i16 >= arrayList.size()) {
            return;
        }
        arrayList.remove(i16);
        arrayList.add(0, cVar);
        RecyclerView recyclerView2 = this.f8957n;
        if (recyclerView2 != null && (adapter2 = recyclerView2.getAdapter()) != null) {
            adapter2.notifyItemRemoved(i16);
        }
        RecyclerView recyclerView3 = this.f8957n;
        if (recyclerView3 != null && (adapter = recyclerView3.getAdapter()) != null) {
            adapter.notifyItemInserted(0);
        }
        p(0);
        if (cVar.e() || cVar.f()) {
            q(cVar.e(), cVar.f());
        }
        if (z16) {
            cVar.p();
        }
        m2.j("ForceNotify.MsgWindow", "addMsgItem update item, id=" + str, null);
    }

    public final q3 h() {
        return (q3) ((oh5.n) this.f8961r).getValue();
    }

    public final PowerManager.WakeLock i() {
        return (PowerManager.WakeLock) ((oh5.n) this.f8965v).getValue();
    }

    public boolean j() {
        ArrayList arrayList = this.f8960q;
        if (arrayList.size() <= 1) {
            yr2.c cVar = (yr2.c) ph5.n0.i0(arrayList);
            if ((cVar != null ? cVar.h() : -1) == -1) {
                return true;
            }
        }
        return false;
    }

    public void k(Runnable runnable, long j16, Object obj) {
        if (runnable != null) {
            if (obj == null) {
                h().postDelayed(runnable, j16);
            } else {
                h().postAtTime(runnable, obj, SystemClock.uptimeMillis() + j16);
            }
        }
    }

    public void l(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        ((rd5.t0) rd5.t0.f344539d).B(new b1(this, id6));
    }

    public void m(Runnable runnable) {
        if (runnable != null) {
            h().removeCallbacks(runnable);
        }
    }

    public void n(Object token) {
        kotlin.jvm.internal.o.g(token, "token");
        h().removeCallbacksAndMessages(token);
    }

    public final void o(boolean z16) {
        View view = this.f8959p;
        if (view == null) {
            return;
        }
        int i16 = z16 ? 8 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/forcenotify/ui/MsgWindow", "setEnableTouch", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/forcenotify/ui/MsgWindow", "setEnableTouch", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x000b  */
    @Override // android.view.View.OnKeyListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onKey(android.view.View r1, int r2, android.view.KeyEvent r3) throws java.lang.IllegalStateException {
        /*
            r0 = this;
            r1 = 0
            if (r3 == 0) goto Lb
            int r2 = r3.getAction()
            r3 = 1
            if (r2 != r3) goto Lb
            goto Lc
        Lb:
            r3 = r1
        Lc:
            if (r3 == 0) goto L11
            r0.s()
        L11:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: as2.l1.onKey(android.view.View, int, android.view.KeyEvent):boolean");
    }

    public void p(int i16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 1, 0.0f, 0.0f, 0);
        RecyclerView recyclerView = this.f8957n;
        if (recyclerView != null) {
            recyclerView.onTouchEvent(motionEventObtain);
        }
        o(false);
        ((q3) ((oh5.n) this.f8962s).getValue()).postDelayed(this.f8969z, 1000L);
        this.E = true;
        this.G = i16;
        RecyclerView recyclerView2 = this.f8957n;
        if (recyclerView2 != null) {
            recyclerView2.post(new c1(this, i16));
        }
    }

    public final void q(boolean z16, boolean z17) throws IllegalStateException {
        s();
        boolean z18 = com.tencent.mm.app.x.INSTANCE.f51246n;
        ((AudioManager) ((oh5.n) this.f8963t).getValue()).requestAudioFocus(this.f8966w, 3, 2);
        if (z16) {
            e10.r.a(this, this.D, 1000L, null, 4, null);
            e10.r.a(this, this.A, 7000L, null, 4, null);
        }
        if (z17) {
            e10.r.a(this, this.C, 1000L, null, 4, null);
            e10.r.a(this, this.B, 7000L, null, 4, null);
        }
        if (z16 || z17) {
            e10.r.a(this, this.F, 100L, null, 4, null);
        }
        if (i().isHeld()) {
            PowerManager.WakeLock wakeLockI = i();
            ie0.a.c(wakeLockI, "com/tencent/mm/plugin/forcenotify/ui/MsgWindow", "startSoundAndVibrate", "(ZZ)V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
            wakeLockI.release();
            ie0.a.f(wakeLockI, "com/tencent/mm/plugin/forcenotify/ui/MsgWindow", "startSoundAndVibrate", "(ZZ)V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
        }
        PowerManager.WakeLock wakeLockI2 = i();
        je0.a aVar = new je0.a();
        ThreadLocal threadLocal = je0.c.f279565a;
        aVar.c(120000L);
        ie0.a.d(wakeLockI2, aVar.b(), "com/tencent/mm/plugin/forcenotify/ui/MsgWindow", "startSoundAndVibrate", "(ZZ)V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "(J)V");
        je0.c.f279565a.set(aVar);
        long jLongValue = ((Long) aVar.a(0)).longValue();
        je0.c.a();
        wakeLockI2.acquire(jLongValue);
        ie0.a.f(wakeLockI2, "com/tencent/mm/plugin/forcenotify/ui/MsgWindow", "startSoundAndVibrate", "(ZZ)V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "(J)V");
    }

    public final void r() throws IllegalStateException {
        try {
            m(this.F);
            MediaPlayer mediaPlayer = this.f8968y;
            if (mediaPlayer != null) {
                mediaPlayer.stop();
            }
            MediaPlayer mediaPlayer2 = this.f8968y;
            if (mediaPlayer2 != null) {
                mediaPlayer2.release();
            }
            if (i().isHeld()) {
                PowerManager.WakeLock wakeLockI = i();
                ie0.a.c(wakeLockI, "com/tencent/mm/plugin/forcenotify/ui/MsgWindow", "stopSound", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                wakeLockI.release();
                ie0.a.f(wakeLockI, "com/tencent/mm/plugin/forcenotify/ui/MsgWindow", "stopSound", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
            }
            ((AudioManager) ((oh5.n) this.f8963t).getValue()).abandonAudioFocus(this.f8966w);
        } catch (Exception e16) {
            m2.n("ForceNotify.MsgWindow", e16, "", new Object[0]);
        }
    }

    public final void s() throws IllegalStateException {
        m(this.A);
        m(this.D);
        m(this.B);
        m(this.C);
        r();
        t();
    }

    public final void t() {
        try {
            m(this.F);
            ((Vibrator) ((oh5.n) this.f8967x).getValue()).cancel();
            if (i().isHeld()) {
                PowerManager.WakeLock wakeLockI = i();
                ie0.a.c(wakeLockI, "com/tencent/mm/plugin/forcenotify/ui/MsgWindow", "stopVibrate", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                wakeLockI.release();
                ie0.a.f(wakeLockI, "com/tencent/mm/plugin/forcenotify/ui/MsgWindow", "stopVibrate", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
            }
        } catch (Exception e16) {
            m2.n("ForceNotify.MsgWindow", e16, "", new Object[0]);
        }
    }
}
