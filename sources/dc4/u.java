package dc4;

import com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorPlatformVideoPluginLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.timelineedit.TimelineEditor;
import com.tencent.tav.codec.DefaultMediaFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public final class u extends ki3.a {

    /* renamed from: f, reason: collision with root package name */
    public final kv4.b f210086f;

    /* renamed from: g, reason: collision with root package name */
    public TimelineEditor f210087g;

    /* renamed from: h, reason: collision with root package name */
    public l65.w f210088h;

    /* renamed from: i, reason: collision with root package name */
    public final int f210089i;

    /* renamed from: m, reason: collision with root package name */
    public final int f210090m;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f210091n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(ui3.z status, kv4.b config) {
        super(status, null);
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(config, "config");
        this.f210086f = config;
        this.f210087g = new TimelineEditor();
        this.f210089i = 44100;
        this.f210090m = 1;
        this.f210091n = new ArrayList();
    }

    public final void A(l65.w wVar) {
        this.f210088h = wVar;
        if (wVar != null) {
            wVar.f296264k = new m65.b(new pr4.b(this.f210089i, this.f210090m));
        }
        l65.w wVar2 = this.f210088h;
        if (wVar2 == null) {
            return;
        }
        wVar2.f296271r = new DefaultMediaFactory(null, new cb4.e(false, false, 3, null));
    }

    public final l65.w B(boolean z16) {
        ArrayList arrayList;
        kv4.b bVar = this.f210086f;
        lv4.d0 d0Var = (lv4.d0) bVar.a();
        d0Var.f300900p = !z16;
        d0Var.onChanged();
        TimelineEditor timelineEditor = this.f210087g;
        timelineEditor.getClass();
        l65.w wVar = this.f210088h;
        if (wVar != null && (arrayList = wVar.f296265l) != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                l65.j jVar = (l65.j) it.next();
                if (jVar.f296187b != 3) {
                    jVar.f(z16 ? 0.0f : 1.0f);
                }
            }
        }
        return this.f210088h;
    }

    public final void C() {
        ArrayList arrayList;
        for (q qVar : this.f210091n) {
            l65.w wVar = this.f210088h;
            TimelineEditorPlatformVideoPluginLayout timelineEditorPlatformVideoPluginLayout = (TimelineEditorPlatformVideoPluginLayout) qVar;
            if (wVar != null) {
                timelineEditorPlatformVideoPluginLayout.getClass();
                ArrayList arrayList2 = wVar.f296265l;
                if (arrayList2 != null) {
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        l65.j jVar = (l65.j) it.next();
                        ArrayList<mj3.d> arrayList3 = (ArrayList) timelineEditorPlatformVideoPluginLayout.f166030x.get(jVar.f296186a);
                        if (arrayList3 != null) {
                            for (mj3.d dVar : arrayList3) {
                                long j16 = jVar.f296189d;
                                long j17 = jVar.f296190e;
                                dVar.f305625a.c(j16);
                                dVar.f305626b.c(j17);
                            }
                        }
                    }
                }
            }
            ub4.r rVar = (ub4.r) timelineEditorPlatformVideoPluginLayout.j(ub4.r.class);
            if (rVar != null) {
                List list = rVar.f371968r;
                ((ArrayList) list.get(0)).clear();
                if (wVar != null && (arrayList = wVar.f296265l) != null) {
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        l65.j jVar2 = (l65.j) it5.next();
                        mj3.a aVar = new mj3.a(jVar2.f296186a, jVar2.f296191f, jVar2.f296192g, jVar2.f296193h);
                        ((ArrayList) list.get(0)).add(aVar);
                        m2.j("MicroMsg.EditorCaptionPlugin", "update script:" + aVar, null);
                    }
                }
                if (rVar.f371972v) {
                    rVar.E(0);
                    rVar.G(0);
                }
            }
        }
    }

    public final l65.w D(List list) {
        ArrayList arrayList;
        oh5.o oVar;
        Object next;
        l65.j jVar;
        ArrayList arrayList2;
        Object next2;
        if (list != null) {
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                oh5.o oVar2 = (oh5.o) it.next();
                String str = (String) oVar2.f319915d;
                long jLongValue = ((Number) oVar2.f319916e).longValue();
                long jLongValue2 = ((Number) oVar2.f319917f).longValue();
                l65.w wVar = this.f210088h;
                if (wVar == null || (arrayList2 = wVar.f296265l) == null) {
                    jVar = null;
                } else {
                    Iterator it5 = arrayList2.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it5.next();
                        if (kotlin.jvm.internal.o.b(str, ((l65.j) next2).f296186a)) {
                            break;
                        }
                    }
                    jVar = (l65.j) next2;
                }
                oh5.f0 f0Var = oh5.f0.f319900a;
                if (jVar == null) {
                    kv4.f fVarO = this.f210087g.o(str, 2);
                    if (fVarO != null) {
                        fVarO.f(new kv4.e(jLongValue, jLongValue2));
                        fVarO.g(new kv4.e(0L, ((lv4.m0) fVarO.a()).f300988n));
                        lv4.m0 m0Var = (lv4.m0) fVarO.a();
                        m0Var.f300992r = 3.0f;
                        m0Var.onChanged();
                        A(this.f210087g.l(fVarO));
                    } else {
                        f0Var = null;
                    }
                } else {
                    jVar.c(jLongValue);
                    jVar.b(jLongValue2);
                    A(this.f210087g.u(kv4.a.c(jVar)));
                }
                arrayList3.add(f0Var);
            }
        }
        l65.w wVar2 = this.f210088h;
        if (wVar2 != null && (arrayList = wVar2.f296265l) != null) {
            Iterator it6 = arrayList.iterator();
            while (it6.hasNext()) {
                l65.j jVar2 = (l65.j) it6.next();
                if (jVar2.f296187b == 3) {
                    String str2 = jVar2.f296186a;
                    if (wk5.n0.A(str2, "tts", false, 2, null)) {
                        if (list != null) {
                            Iterator it7 = list.iterator();
                            while (true) {
                                if (!it7.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it7.next();
                                if (kotlin.jvm.internal.o.b(((oh5.o) next).f319915d, str2)) {
                                    break;
                                }
                            }
                            oVar = (oh5.o) next;
                        } else {
                            oVar = null;
                        }
                        if (oVar == null) {
                            TimelineEditor timelineEditor = this.f210087g;
                            kv4.f fVarC = kv4.a.c(jVar2);
                            timelineEditor.getClass();
                            A((l65.w) timelineEditor.s(new jv4.k(timelineEditor, fVarC), new jv4.l(timelineEditor)));
                        }
                    }
                }
            }
        }
        return this.f210088h;
    }

    @Override // ki3.r2
    public void reset() {
        this.f210087g = new TimelineEditor();
    }

    public final l65.w z() {
        TimelineEditor timelineEditor = this.f210087g;
        timelineEditor.getClass();
        l65.w wVar = (l65.w) timelineEditor.s(new jv4.g(timelineEditor), new jv4.h(timelineEditor));
        if (wVar != null) {
            wVar.f296271r = new DefaultMediaFactory(null, new cb4.e(false, false, 3, null));
        }
        if (wVar != null) {
            wVar.f296264k = new m65.b(new pr4.b(this.f210089i, this.f210090m));
        }
        return wVar;
    }
}
