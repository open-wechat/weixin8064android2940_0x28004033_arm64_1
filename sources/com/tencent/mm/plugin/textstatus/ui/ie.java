package com.tencent.mm.plugin.textstatus.ui;

import android.app.Activity;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;

/* loaded from: classes9.dex */
public final class ie extends ea.l {

    /* renamed from: e */
    public final /* synthetic */ qe f164069e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie(ViewPager viewPager, qe qeVar) {
        super(viewPager);
        this.f164069e = qeVar;
    }

    @Override // ea.l, ea.c
    public void j1(ea.i tab) throws Resources.NotFoundException {
        int iB3;
        int iB32;
        kotlin.jvm.internal.o.g(tab, "tab");
        this.f219956d.setCurrentItem(tab.f219939e);
        int i16 = tab.f219939e;
        qe qeVar = this.f164069e;
        if (!qeVar.f164277g) {
            if (i16 == 0) {
                iB3 = qe.B3(qeVar, tab);
                iB32 = qeVar.f164279i;
            } else if (i16 != 1) {
                iB3 = 0;
                iB32 = 0;
            } else {
                iB32 = qe.B3(qeVar, tab);
                iB3 = qeVar.f164280m;
            }
            Activity context = qeVar.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(y44.m.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            y44.m mVar = (y44.m) c1VarA;
            y44.m.B3(mVar, tab.f219939e == 0 ? 2 : 3, iB3, iB32, 0, 8, null);
            mVar.f429764e++;
        }
        qe.C3(qeVar, tab, true);
    }

    @Override // ea.l, ea.c
    public void m2(ea.i iVar) {
        int i16 = iVar != null ? iVar.f219939e : -1;
        qe qeVar = this.f164069e;
        if (i16 == 0) {
            qeVar.f164280m = iVar != null ? qe.B3(qeVar, iVar) : 0;
        } else if (i16 == 1) {
            qeVar.f164279i = iVar != null ? qe.B3(qeVar, iVar) : 0;
        }
        if (iVar != null) {
            qe.C3(qeVar, iVar, false);
        }
        qeVar.G3(iVar != null ? iVar.f219939e : -1);
        if ((iVar != null ? iVar.f219939e : -1) == 1) {
            e54.x.f218689d.t();
        }
        qeVar.I3(iVar != null ? iVar.f219939e : -1);
    }
}
