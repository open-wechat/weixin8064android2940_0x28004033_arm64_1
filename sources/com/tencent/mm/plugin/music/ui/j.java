package com.tencent.mm.plugin.music.ui;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import b94.e2;
import b94.k2;
import b94.r2;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.w6;
import java.util.ArrayList;
import java.util.Collections;
import pa0.m4;
import pa0.z2;
import pp2.f5;
import rd5.t0;
import urgen.ur_0025.UR_C8FE;
import vj.k9;
import vj.q8;

/* loaded from: classes9.dex */
public class j extends yp4.b {

    /* renamed from: m */
    public TextView f141927m;

    /* renamed from: n */
    public IListener f141928n;

    /* renamed from: o */
    public View f141929o;

    /* renamed from: p */
    public View f141930p;

    /* renamed from: q */
    public View f141931q;

    /* renamed from: r */
    public boolean f141932r;

    /* renamed from: s */
    public final boolean f141933s;

    /* renamed from: t */
    public String f141934t;

    /* renamed from: u */
    public r2 f141935u;

    public j(Context context) {
        super(context);
        this.f141935u = null;
        this.f141933s = ((z2) ((q8) bv4.n0.c(q8.class))).ma();
        m2.m("MicroMsg.MusicBanner", "initPlayerListener", new Object[0]);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<MusicPlayerEvent> iListener = new IListener<MusicPlayerEvent>(b0Var) { // from class: com.tencent.mm.plugin.music.ui.MusicBanner$3
            {
                this.__eventId = -1155728636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MusicPlayerEvent musicPlayerEvent = (MusicPlayerEvent) iEvent;
                m2.j("MicroMsg.MusicBanner", "musicBanner.onMusicPlayerEvent %s", Integer.valueOf(musicPlayerEvent.f51857g.f213155a));
                int i16 = musicPlayerEvent.f51857g.f213155a;
                if (i16 != 0 && i16 != 1 && i16 != 2 && i16 != 3 && i16 != 4 && i16 != 7) {
                    return false;
                }
                this.f141882d.n();
                return false;
            }
        };
        this.f141928n = iListener;
        iListener.alive();
    }

    @Override // yp4.b
    public void a() {
        if (this.f141935u != null) {
            if (((m4) ((k9) bv4.n0.c(k9.class))).Ma() != null) {
                f84.a aVar = f84.a.f227371a;
                if (aVar.a() != null) {
                    e2 e2VarA = aVar.a();
                    UR_C8FE.UR_A25F(((k2) e2VarA).getCppPointer(), this.f141935u);
                }
            }
            this.f141935u = null;
        }
        this.f141928n.dead();
    }

    @Override // yp4.b
    public int c() {
        return R.layout.c4_;
    }

    @Override // yp4.b
    public int d() {
        return 1;
    }

    @Override // yp4.b
    public void i(View view) {
        m();
        this.f141927m = (TextView) view.findViewById(R.id.jy8);
        this.f141930p = view.findViewById(R.id.jy9);
        this.f141929o = view.findViewById(R.id.af3);
        this.f141931q = view.findViewById(R.id.ryc);
        this.f141927m.setTextSize(0, is4.a.h(a3.f181960a, R.dimen.h2));
        o(this.f141934t);
        view.setOnClickListener(new k(this));
        this.f141931q.setOnClickListener(new l(this));
    }

    @Override // yp4.b
    public boolean j() {
        return n();
    }

    @Override // yp4.b
    public void l(int i16) {
        if (!this.f438414i) {
            if (i16 == 0) {
                m2.e("MicroMsg.MusicBanner", "isViewInitialized() should not be false!", null);
                return;
            }
            return;
        }
        LinearLayout linearLayout = this.f438413h;
        if (linearLayout != null) {
            View viewFindViewById = linearLayout.findViewById(R.id.jy9);
            if (i16 != 0) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i16));
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/music/ui/MusicBanner", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/music/ui/MusicBanner", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            if (!((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(a3.f181960a)) {
                m2.e("MicroMsg.MusicBanner", "isFloatWindowOpAllowed return false", null);
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(i16));
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/music/ui/MusicBanner", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/music/ui/MusicBanner", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            m2.e("MicroMsg.MusicBanner", "isFloatWindowOpAllowed return true", null);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/music/ui/MusicBanner", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/music/ui/MusicBanner", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (iv0.m.c()) {
                final iv0.r rVarB = iv0.m.b();
                if (rVarB == null || !rVarB.N) {
                    m2.j("MicroMsg.MusicBanner", "resume music to float ball can ", null);
                    da3.q0.d(rVarB);
                    return;
                }
                boolean z16 = !((w6) ((f5) bv4.n0.c(f5.class))).Oe();
                m2.j("MicroMsg.MusicBanner", "resume music to float ball can enter: " + z16, null);
                if (z16) {
                    ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.music.ui.j$$a
                        @Override // java.lang.Runnable
                        public final void run() {
                            da3.q0.d(rVarB);
                        }
                    });
                }
            }
        }
    }

    public final void m() {
        if (this.f141933s && this.f141935u == null && ((m4) ((k9) bv4.n0.c(k9.class))).Ma() != null) {
            f84.a aVar = f84.a.f227371a;
            if (aVar.a() != null) {
                this.f141935u = new n(this);
                m2.j("MicroMsg.MusicBanner", "initTingPlayAppListener", null);
                e2 e2VarA = aVar.a();
                UR_C8FE.UR_1D09(((k2) e2VarA).getCppPointer(), this.f141935u);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean n() {
        /*
            Method dump skipped, instructions count: 397
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.music.ui.j.n():boolean");
    }

    public void o(String str) {
        boolean z16 = x8.f182599a;
        this.f141934t = str == null ? "" : str;
        TextView textView = this.f141927m;
        if (textView != null) {
            textView.setText(str);
        }
    }
}
