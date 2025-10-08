package f73;

import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.monitor.FinderStreamMonitorView;
import com.tencent.mm.vfs.w6;
import java.util.Iterator;
import sf2.d3;
import sf2.j5;
import xm2.ha;

/* loaded from: classes13.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h42.a f226429d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderStreamMonitorView f226430e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(h42.a aVar, FinderStreamMonitorView finderStreamMonitorView) {
        super(0);
        this.f226429d = aVar;
        this.f226430e = finderStreamMonitorView;
    }

    @Override // di5.a
    public Object invoke() {
        g42.f fVar = (g42.f) this.f226429d;
        int i16 = fVar.f236016d;
        Object obj = null;
        FinderStreamMonitorView finderStreamMonitorView = this.f226430e;
        if (i16 == 1) {
            DataBuffer dataBuffer = finderStreamMonitorView.f140662h;
            if (dataBuffer == null) {
                kotlin.jvm.internal.o.o("data");
                throw null;
            }
            Iterator<T> it = dataBuffer.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((j5) next).getItemId() == fVar.f236022j) {
                    obj = next;
                    break;
                }
            }
            j5 j5Var = (j5) obj;
            if (j5Var != null) {
                String string = FinderStreamMonitorView.c(finderStreamMonitorView, j5Var).getString(9);
                FinderStreamMonitorView.a(finderStreamMonitorView, string != null ? string : "").f226516j = r.f226535r;
                FinderStreamMonitorView.f(finderStreamMonitorView);
            }
            FinderStreamMonitorView.f(finderStreamMonitorView);
        } else if (i16 == 6) {
            DataBuffer dataBuffer2 = finderStreamMonitorView.f140662h;
            if (dataBuffer2 == null) {
                kotlin.jvm.internal.o.o("data");
                throw null;
            }
            Iterator<T> it5 = dataBuffer2.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                Object next2 = it5.next();
                if (((j5) next2).getItemId() == fVar.f236022j) {
                    obj = next2;
                    break;
                }
            }
            j5 j5Var2 = (j5) obj;
            if (j5Var2 != null) {
                String string2 = FinderStreamMonitorView.c(finderStreamMonitorView, j5Var2).getString(9);
                FinderStreamMonitorView.a(finderStreamMonitorView, string2 != null ? string2 : "").f226516j = r.f226537t;
                FinderStreamMonitorView.f(finderStreamMonitorView);
            }
        } else if (i16 == 11) {
            DataBuffer dataBuffer3 = finderStreamMonitorView.f140662h;
            if (dataBuffer3 == null) {
                kotlin.jvm.internal.o.o("data");
                throw null;
            }
            Iterator<T> it6 = dataBuffer3.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    break;
                }
                Object next3 = it6.next();
                if (((j5) next3).getItemId() == fVar.f236022j) {
                    obj = next3;
                    break;
                }
            }
            j5 j5Var3 = (j5) obj;
            if (j5Var3 != null) {
                String string3 = FinderStreamMonitorView.c(finderStreamMonitorView, j5Var3).getString(9);
                FinderStreamMonitorView.a(finderStreamMonitorView, string3 != null ? string3 : "").f226516j = r.f226536s;
                FinderStreamMonitorView.f(finderStreamMonitorView);
            }
        } else if (i16 == 19) {
            DataBuffer dataBuffer4 = finderStreamMonitorView.f140662h;
            if (dataBuffer4 == null) {
                kotlin.jvm.internal.o.o("data");
                throw null;
            }
            Iterator<T> it7 = dataBuffer4.iterator();
            while (true) {
                if (!it7.hasNext()) {
                    break;
                }
                Object next4 = it7.next();
                if (((j5) next4).getItemId() == fVar.f236022j) {
                    obj = next4;
                    break;
                }
            }
            j5 j5Var4 = (j5) obj;
            if (j5Var4 != null) {
                String string4 = FinderStreamMonitorView.c(finderStreamMonitorView, j5Var4).getString(9);
                q qVarA = FinderStreamMonitorView.a(finderStreamMonitorView, string4 != null ? string4 : "");
                aq2.a aVar = fVar.f236035w;
                qVarA.f226514h = aVar != null ? aVar.f8727d : 0L;
                FinderStreamMonitorView.f(finderStreamMonitorView);
            }
        } else if (i16 == 3) {
            DataBuffer dataBuffer5 = finderStreamMonitorView.f140662h;
            if (dataBuffer5 == null) {
                kotlin.jvm.internal.o.o("data");
                throw null;
            }
            Iterator<T> it8 = dataBuffer5.iterator();
            while (true) {
                if (!it8.hasNext()) {
                    break;
                }
                Object next5 = it8.next();
                if (((j5) next5).getItemId() == fVar.f236022j) {
                    obj = next5;
                    break;
                }
            }
            j5 j5Var5 = (j5) obj;
            if (j5Var5 != null) {
                String string5 = FinderStreamMonitorView.c(finderStreamMonitorView, j5Var5).getString(9);
                if (string5 == null) {
                    string5 = "";
                }
                FinderStreamMonitorView.a(finderStreamMonitorView, string5).f226517k = fVar.f236020h;
                String string6 = FinderStreamMonitorView.c(finderStreamMonitorView, j5Var5).getString(9);
                FinderStreamMonitorView.a(finderStreamMonitorView, string6 != null ? string6 : "").f226518l = fVar.f236021i;
                FinderStreamMonitorView.f(finderStreamMonitorView);
            }
        } else if (i16 == 4) {
            DataBuffer dataBuffer6 = finderStreamMonitorView.f140662h;
            if (dataBuffer6 == null) {
                kotlin.jvm.internal.o.o("data");
                throw null;
            }
            Iterator<T> it9 = dataBuffer6.iterator();
            while (true) {
                if (!it9.hasNext()) {
                    break;
                }
                Object next6 = it9.next();
                if (((j5) next6).getItemId() == fVar.f236022j) {
                    obj = next6;
                    break;
                }
            }
            j5 j5Var6 = (j5) obj;
            if (j5Var6 != null) {
                String string7 = FinderStreamMonitorView.c(finderStreamMonitorView, j5Var6).getString(9);
                q qVarA2 = FinderStreamMonitorView.a(finderStreamMonitorView, string7 != null ? string7 : "");
                qVarA2.f226516j = r.f226534q;
                ha haVar = fVar.f236017e;
                if (haVar != null) {
                    d3 d3VarC = dl2.w.c(dl2.w.f214876a, haVar.f424937c, false, false, false, 14, null);
                    boolean zJ0 = d3VarC.J0();
                    boolean zK = w6.k(haVar.f424936b);
                    if (zJ0 && zK && qVarA2.f226515i == r.f226525e) {
                        qVarA2.f226515i = r.f226530m;
                    }
                    String field_mediaId = d3VarC.field_mediaId;
                    kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
                    qVarA2.f226521o = field_mediaId;
                }
                FinderStreamMonitorView.f(finderStreamMonitorView);
            }
        } else if (i16 == 22) {
            DataBuffer dataBuffer7 = finderStreamMonitorView.f140662h;
            if (dataBuffer7 == null) {
                kotlin.jvm.internal.o.o("data");
                throw null;
            }
            Iterator<T> it10 = dataBuffer7.iterator();
            while (true) {
                if (!it10.hasNext()) {
                    break;
                }
                Object next7 = it10.next();
                if (((j5) next7).getItemId() == fVar.f236022j) {
                    obj = next7;
                    break;
                }
            }
            j5 j5Var7 = (j5) obj;
            if (j5Var7 != null) {
                String string8 = FinderStreamMonitorView.c(finderStreamMonitorView, j5Var7).getString(9);
                q qVarA3 = FinderStreamMonitorView.a(finderStreamMonitorView, string8 != null ? string8 : "");
                qVarA3.f226516j = r.f226532o;
                ha haVar2 = fVar.f236017e;
                if (haVar2 != null) {
                    d3 d3VarC2 = dl2.w.c(dl2.w.f214876a, haVar2.f424937c, false, false, false, 14, null);
                    boolean zJ02 = d3VarC2.J0();
                    boolean zK2 = w6.k(haVar2.f424936b);
                    if (zJ02 && zK2 && qVarA3.f226515i == r.f226525e) {
                        qVarA3.f226515i = r.f226530m;
                    }
                    String field_mediaId2 = d3VarC2.field_mediaId;
                    kotlin.jvm.internal.o.f(field_mediaId2, "field_mediaId");
                    qVarA3.f226521o = field_mediaId2;
                }
                FinderStreamMonitorView.f(finderStreamMonitorView);
            }
        } else if (i16 == 23) {
            DataBuffer dataBuffer8 = finderStreamMonitorView.f140662h;
            if (dataBuffer8 == null) {
                kotlin.jvm.internal.o.o("data");
                throw null;
            }
            Iterator<T> it11 = dataBuffer8.iterator();
            while (true) {
                if (!it11.hasNext()) {
                    break;
                }
                Object next8 = it11.next();
                if (((j5) next8).getItemId() == fVar.f236022j) {
                    obj = next8;
                    break;
                }
            }
            j5 j5Var8 = (j5) obj;
            if (j5Var8 != null) {
                String string9 = FinderStreamMonitorView.c(finderStreamMonitorView, j5Var8).getString(9);
                FinderStreamMonitorView.a(finderStreamMonitorView, string9 != null ? string9 : "").f226516j = r.f226533p;
                FinderStreamMonitorView.f(finderStreamMonitorView);
            }
        }
        return oh5.f0.f319900a;
    }
}
