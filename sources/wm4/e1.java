package wm4;

import com.tencent.mm.xeffect.WeEffectRender;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public final class e1 implements t0 {

    /* renamed from: a */
    public boolean f393745a;

    /* renamed from: b */
    public lc0.y f393746b;

    /* renamed from: c */
    public long f393747c;

    /* renamed from: d */
    public final List f393748d = new ArrayList();

    /* renamed from: e */
    public final ArrayList f393749e = new ArrayList();

    @Override // wm4.e2
    public void a(lc0.y yVar) {
        StringBuilder sb6 = new StringBuilder("attach WeVision=");
        if (qa5.i.f334114a == 0) {
            qa5.i.f334114a = 2014100;
        }
        sb6.append(qa5.i.f334114a);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLiveElementEffect", sb6.toString(), null);
        if (this.f393745a && yVar != null && ((k4) yVar).f393821f != this.f393747c) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLiveElementEffect", "Cannot attach twice!", null);
            return;
        }
        lc0.y yVar2 = this.f393746b;
        if (yVar2 != null) {
            ((k4) yVar2).v(this);
        }
        this.f393746b = yVar;
        if (yVar != null) {
            ((k4) yVar).f(this);
        }
        if (yVar == null) {
            c(ph5.p0.f327427d);
            this.f393747c = 0L;
            this.f393745a = false;
        } else {
            long j16 = ((k4) yVar).f393821f;
            this.f393747c = j16;
            if (j16 == 0) {
                return;
            }
            this.f393745a = true;
        }
    }

    @Override // wm4.e2
    public int b() {
        return 0;
    }

    public final void c(List list) {
        List list2 = this.f393748d;
        ((ArrayList) list2).clear();
        ((ArrayList) list2).addAll(list);
        if (!this.f393745a) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLiveElementEffect", "This effect is not attached!", null);
        }
        if (this.f393745a) {
            ArrayList arrayList = this.f393749e;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                WeEffectRender.nRemoveResource(this.f393747c, ((Number) ((oh5.o) it.next()).f319915d).longValue());
            }
            arrayList.clear();
            Iterator it5 = list.iterator();
            while (it5.hasNext()) {
                oh5.l lVar = (oh5.l) it5.next();
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLiveElementEffect", "#changeInner path=" + ((String) lVar.f319908e), null);
                long j16 = this.f393747c;
                Object obj = lVar.f319908e;
                long[] jArrNAddEffectMaterialsFolder = WeEffectRender.nAddEffectMaterialsFolder(j16, (String) obj);
                if (jArrNAddEffectMaterialsFolder != null) {
                    for (long j17 : jArrNAddEffectMaterialsFolder) {
                        arrayList.add(new oh5.o(Long.valueOf(j17), lVar.f319907d, obj));
                    }
                }
            }
        }
    }
}
