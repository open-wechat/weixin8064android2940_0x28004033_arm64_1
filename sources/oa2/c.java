package oa2;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import wa2.m0;
import wa2.o0;

/* loaded from: classes3.dex */
public final class c extends b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service);
        o.g(context, "context");
        o.g(pluginAbility, "pluginAbility");
        o.g(service, "service");
    }

    @Override // b75.c
    public void f() {
        super.f();
        this.f317503d.I();
    }

    @Override // oa2.b, b75.c
    public void g(int i16, View view) {
        int i17;
        o.g(view, "view");
        super.g(i16, view);
        if (view instanceof cb2.i) {
            cb2.i iVar = (cb2.i) view;
            l92.a aVarB = b(i16);
            boolean z16 = this.f317507h;
            int iWidth = this.f317506g.width();
            int i18 = 2;
            LinkedList<l92.a> linkedList = this.f317505f;
            if (iWidth <= 0 || this.f317506g.height() <= 0) {
                i17 = 0;
            } else {
                for (l92.a aVar : linkedList) {
                    if (aVar.f296807b.f296837g == 2) {
                        int iWidth2 = this.f317506g.width();
                        l92.h hVar = aVar.f296807b;
                        float f16 = iWidth2;
                        float f17 = hVar.f13002a * f16;
                        float f18 = hVar.f13004c * f16;
                        float f19 = (f16 - f17) - f18;
                        m2.j("MicFocusRatioAdapter", "getRightOffestSize margin: " + f19 + " windowWidth:" + f18 + " left: " + f17, null);
                        i17 = (int) (f18 + f19);
                        break;
                    }
                }
                i17 = 0;
            }
            ArrayList arrayList = new ArrayList();
            if (this.f317506g.width() > 0 && this.f317506g.height() > 0) {
                int iWidth3 = this.f317506g.width();
                int iHeight = this.f317506g.height();
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    l92.h hVar2 = ((l92.a) it.next()).f296807b;
                    if (hVar2.f296837g == i18) {
                        float f26 = iWidth3;
                        float f27 = hVar2.f13002a * f26;
                        float f28 = iHeight;
                        float f29 = hVar2.f13003b * f28;
                        arrayList.add(new RectF(f27, f29, (hVar2.f13004c * f26) + f27, (hVar2.f13005d * f28) + f29));
                        i18 = 2;
                    }
                }
            }
            iVar.setBindMicData(aVarB);
            iVar.f21751t = z16;
            iVar.f21752u = i17;
            iVar.setBindLinkMicUser(aVarB.f296806a);
            iVar.f21753v = arrayList;
            boolean z17 = aVarB.f296807b.f296837g == 1;
            iVar.f21754w = z17;
            iVar.U(z17);
        }
    }

    @Override // oa2.b
    public View h(l92.a data, int i16) {
        o.g(data, "data");
        o0 o0Var = this.f317503d;
        m0 m0Var = this.f317502c;
        Context context = this.f317501b;
        return i16 != 1 ? i16 != 2 ? (i16 == 3 || i16 == 7) ? new cb2.f(context, m0Var, o0Var) : new View(context) : new cb2.l(context, m0Var, o0Var) : new cb2.h(context, m0Var, o0Var);
    }

    @Override // oa2.b
    public String l() {
        return "MicFocusRatioAdapter";
    }
}
