package com.tencent.mm.ui;

import com.tencent.mm.autogen.events.SearchSysMsgNotifyEvent;
import com.tencent.mm.autogen.events.UnreadChangeEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes9.dex */
public class yd implements ht4.x0 {

    /* renamed from: d */
    public MMFragmentActivity f199277d;

    /* renamed from: e */
    public e8 f199278e;

    /* renamed from: f */
    public pp2.e9 f199279f;

    /* renamed from: g */
    public v1 f199280g;

    /* renamed from: i */
    public boolean f199282i;

    /* renamed from: n */
    public final IListener f199284n;

    /* renamed from: o */
    public final IListener f199285o;

    /* renamed from: p */
    public re f199286p;

    /* renamed from: q */
    public final x20.j f199287q;

    /* renamed from: r */
    public final ht4.x0 f199288r;

    /* renamed from: s */
    public final tt.y f199289s;

    /* renamed from: t */
    public final IListener f199290t;

    /* renamed from: u */
    public final pp2.d9 f199291u;

    /* renamed from: h */
    public boolean f199281h = false;

    /* renamed from: m */
    public final Runnable f199283m = new je(this);

    public yd() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f199284n = new MainTabUnreadMgr$2(this, b0Var);
        this.f199285o = new IListener<SearchSysMsgNotifyEvent>(b0Var) { // from class: com.tencent.mm.ui.MainTabUnreadMgr$3
            {
                this.__eventId = 1507664325;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                yd ydVar = this.f185369d;
                ydVar.f199282i = true;
                Runnable runnable = ydVar.f199283m;
                com.tencent.mm.sdk.platformtools.x3.l(runnable);
                com.tencent.mm.sdk.platformtools.x3.h(runnable);
                return false;
            }
        };
        this.f199287q = new pe(this);
        this.f199288r = new qe(this);
        this.f199289s = new tt.y() { // from class: com.tencent.mm.ui.yd$$a
            @Override // tt.y
            public final void a(tt.d0 d0Var) {
                final yd ydVar = this.f199292a;
                ydVar.getClass();
                if (d0Var == null || d0Var.f366882c != tt.f0.f366890g) {
                    return;
                }
                ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.ui.yd$$c
                    @Override // java.lang.Runnable
                    public final void run() {
                        ydVar.b();
                    }
                });
            }
        };
        this.f199290t = new IListener<UnreadChangeEvent>(b0Var) { // from class: com.tencent.mm.ui.MainTabUnreadMgr$10
            {
                this.__eventId = 1649005931;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ((UnreadChangeEvent) iEvent).getClass();
                yd ydVar = this.f185367d;
                ydVar.getClass();
                ol.j.f320412g.a(new ne(ydVar));
                return false;
            }
        };
        this.f199291u = new ie(this);
    }

    public void a(int i16) {
        v1 v1Var = this.f199280g;
        if (v1Var != null) {
            v1Var.setTo(i16);
        }
        pp2.e9 e9Var = this.f199279f;
        if (e9Var != null) {
            ((com.tencent.mm.plugin.finder.extension.reddot.f) e9Var).f99683b = i16;
        }
        if (i16 == 3) {
            v1 v1Var2 = this.f199280g;
            ((g63.i) ((d50.k) bv4.n0.c(d50.k.class))).aa(2, v1Var2 != null && v1Var2.getSettingsPoint());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02df A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:279:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            Method dump skipped, instructions count: 1229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.yd.b():void");
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        if (obj != null && (obj instanceof String) && y0Var == nt0.n8.b().s() && com.tencent.mm.storage.d3.E3((String) obj)) {
            ol.j.f320412g.a(new ne(this));
        }
    }
}
