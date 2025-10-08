package com.tencent.mm.plugin.emoji.sync;

import android.os.Process;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.EmojiSyncTaskEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import dl.q4;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.Vector;
import rd5.t0;

/* loaded from: classes10.dex */
public class k implements m {

    /* renamed from: e, reason: collision with root package name */
    public final e f92263e;

    /* renamed from: j, reason: collision with root package name */
    public j f92268j;

    /* renamed from: k, reason: collision with root package name */
    public int f92269k;

    /* renamed from: n, reason: collision with root package name */
    public final IListener f92272n;

    /* renamed from: o, reason: collision with root package name */
    public final IListener f92273o;

    /* renamed from: a, reason: collision with root package name */
    public boolean f92259a = false;

    /* renamed from: b, reason: collision with root package name */
    public boolean f92260b = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f92261c = false;

    /* renamed from: d, reason: collision with root package name */
    public l f92262d = null;

    /* renamed from: f, reason: collision with root package name */
    public Vector f92264f = new Vector();

    /* renamed from: g, reason: collision with root package name */
    public final List f92265g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final Vector f92266h = new Vector();

    /* renamed from: i, reason: collision with root package name */
    public Set f92267i = new HashSet();

    /* renamed from: l, reason: collision with root package name */
    public final boolean[] f92270l = {false};

    /* renamed from: m, reason: collision with root package name */
    public final Runnable f92271m = new f(this);

    public k(e eVar) {
        this.f92269k = -1;
        final b0 b0Var = b0.f50648d;
        this.f92272n = new BKGLoaderManager$2(this, b0Var);
        this.f92273o = new IListener<EmojiSyncTaskEvent>(b0Var) { // from class: com.tencent.mm.plugin.emoji.sync.BKGLoaderManager$3
            {
                this.__eventId = 1273581380;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                EmojiSyncTaskEvent emojiSyncTaskEvent = (EmojiSyncTaskEvent) iEvent;
                if (!(emojiSyncTaskEvent instanceof EmojiSyncTaskEvent) || x8.K0(emojiSyncTaskEvent.f51450g.f213899b)) {
                    return false;
                }
                q4 q4Var = emojiSyncTaskEvent.f51450g;
                this.f92243d.d(q4Var.f213899b, q4Var.f213898a, q4Var.f213900c);
                return false;
            }
        };
        this.f92263e = eVar;
        Process.myUid();
        this.f92269k = w4.i(a3.f181960a);
    }

    public synchronized void a(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                l lVar = (l) it.next();
                Iterator it5 = this.f92265g.iterator();
                boolean z16 = false;
                while (it5.hasNext()) {
                    if (x8.D0(lVar.getKey(), ((l) it5.next()).getKey())) {
                        z16 = true;
                    }
                }
                if (!z16) {
                    ((LinkedList) this.f92265g).addAll(list);
                    m2.j("MicroMsg.BKGLoader.BKGLoaderManager", "addNoWifiTask: %s", lVar.getKey());
                }
            }
        }
    }

    public synchronized void b(List list) {
        if (list != null) {
            if (list.size() > 0) {
                int size = list.size();
                for (int i16 = 0; i16 < size; i16++) {
                    l lVar = (l) list.get(i16);
                    l lVar2 = this.f92262d;
                    if (lVar2 != null && lVar2.equals(lVar)) {
                        Object[] objArr = new Object[1];
                        objArr[0] = lVar == null ? "task is null" : lVar.getKey();
                        m2.j("MicroMsg.BKGLoader.BKGLoaderManager", "[cpan] currentTask equals task is has exist:%s", objArr);
                    } else if (lVar == null || this.f92266h.contains(lVar)) {
                        Object[] objArr2 = new Object[1];
                        objArr2[0] = lVar == null ? "task is null" : lVar.getKey();
                        m2.j("MicroMsg.BKGLoader.BKGLoaderManager", "[cpan] task is has exist:%s", objArr2);
                    } else {
                        this.f92266h.add(lVar);
                    }
                }
            }
        }
    }

    public void c() {
        ((t0) t0.f344539d).B(new g(this));
    }

    public synchronized void d(String str, int i16, boolean z16) {
        m2.j("MicroMsg.BKGLoader.BKGLoaderManager", "[cpan] task is finish. key:%s success:%b", str, Boolean.valueOf(z16));
        if (this.f92262d == null || x8.K0(str)) {
            m2.e("MicroMsg.BKGLoader.BKGLoaderManager", "CurrentTask or key is null. or key is no equal crrentkey ", null);
        } else {
            if (this.f92264f.contains(this.f92262d)) {
                this.f92264f.remove(this.f92262d);
            } else if (((LinkedList) this.f92265g).contains(this.f92262d)) {
                ((LinkedList) this.f92265g).remove(this.f92262d);
            } else if (this.f92266h.contains(this.f92262d)) {
                this.f92266h.remove(this.f92262d);
            }
            if (!z16) {
                m2.j("MicroMsg.BKGLoader.BKGLoaderManager", "retry later.", null);
            } else if (i16 != 2) {
                ((t0) t0.f344539d).B(new h(this, i16));
            }
            if (i16 == 2) {
                ((t0) t0.f344539d).j(this.f92271m, 3000L);
            } else {
                ((t0) t0.f344539d).j(this.f92271m, 1000L);
            }
        }
    }

    public synchronized void e() {
        Vector vector = this.f92264f;
        if (vector != null) {
            vector.clear();
        }
        Vector vector2 = this.f92266h;
        if (vector2 != null) {
            vector2.clear();
        }
        ((LinkedList) this.f92265g).clear();
        this.f92260b = false;
        this.f92261c = false;
    }

    public synchronized void f() {
        m2.j("MicroMsg.BKGLoader.BKGLoaderManager", "tryToStart: %s", Boolean.valueOf(this.f92259a));
        if (w4.y(a3.f181960a) || this.f92259a || !this.f92265g.isEmpty()) {
            Vector vector = this.f92264f;
            if (vector == null || vector.size() <= 0) {
                m2.j("MicroMsg.BKGLoader.BKGLoaderManager", "[cpan] tryToStart no task list .", null);
                Vector vector2 = this.f92264f;
                if (vector2 == null || vector2.size() <= 0) {
                    this.f92260b = false;
                }
                Vector vector3 = this.f92264f;
                if ((vector3 == null || vector3.size() <= 0) && this.f92260b) {
                    this.f92260b = false;
                }
                c();
            } else {
                this.f92260b = true;
                this.f92261c = false;
                l lVar = (l) this.f92264f.remove(0);
                this.f92262d = lVar;
                lVar.b(this);
                ((d) this.f92263e.f92251a).execute(this.f92262d);
                m2.j("MicroMsg.BKGLoader.BKGLoaderManager", "[cpan] tryToStart task is ruing. key:%s upload list size:%d", this.f92262d.getKey(), Integer.valueOf(this.f92264f.size()));
                c();
            }
            if (!this.f92260b) {
                if (this.f92265g.isEmpty()) {
                    Vector vector4 = this.f92266h;
                    if (vector4 == null || vector4.size() <= 0) {
                        this.f92261c = false;
                        this.f92259a = false;
                    } else {
                        this.f92261c = true;
                        l lVar2 = (l) this.f92266h.remove(0);
                        this.f92262d = lVar2;
                        lVar2.b(this);
                        ((d) this.f92263e.f92251a).execute(this.f92262d);
                        m2.j("MicroMsg.BKGLoader.BKGLoaderManager", "[cpan] tryToStart download store emoji task is runing. productID:%s size:%d", this.f92262d.getKey(), Integer.valueOf(this.f92266h.size()));
                    }
                } else {
                    this.f92261c = true;
                    l lVar3 = (l) ((LinkedList) this.f92265g).remove(0);
                    this.f92262d = lVar3;
                    lVar3.b(this);
                    ((d) this.f92263e.f92251a).execute(this.f92262d);
                }
                c();
            }
        } else if (w4.s(a3.f181960a)) {
            m2.j("MicroMsg.BKGLoader.BKGLoaderManager", "[dz tryToStart is 3g or 4g]", null);
            this.f92260b = false;
            this.f92261c = false;
            c();
        } else {
            m2.j("MicroMsg.BKGLoader.BKGLoaderManager", "[dz tryToStart is not wifi, 3g nor 4g]", null);
        }
    }
}
