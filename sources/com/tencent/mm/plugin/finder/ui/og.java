package com.tencent.mm.plugin.finder.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import wq4.kt2;
import wq4.ns0;
import wq4.ta2;
import wq4.ua2;

/* loaded from: classes9.dex */
public final class og implements pp2.xa {

    /* renamed from: d */
    public final /* synthetic */ FinderSettingProtectUI f121889d;

    public og(FinderSettingProtectUI finderSettingProtectUI) {
        this.f121889d = finderSettingProtectUI;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        ta2 req = (ta2) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        FinderSettingProtectUI finderSettingProtectUI = this.f121889d;
        qp2.f fVar = finderSettingProtectUI.f121104q;
        if (fVar != null) {
            fVar.b();
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderSettingProtectUI", "modUserProtectCallback, ret " + ret.getInteger(1) + " switch " + req.getInteger(29), null);
        if (ret.getInteger(1) != 0) {
            AppCompatActivity context = finderSettingProtectUI.getContext();
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = finderSettingProtectUI.getContext().getString(R.string.f9b);
            b4Var.c();
            return;
        }
        if (req.getInteger(29) == 1) {
            AppCompatActivity context2 = finderSettingProtectUI.getContext();
            int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var2 = new com.tencent.mm.ui.widget.dialog.b4(context2);
            b4Var2.f198353c = finderSettingProtectUI.getContext().getString(R.string.ikb);
            b4Var2.b(R.raw.toast_ok);
            b4Var2.c();
            com.tencent.mm.protobuf.g byteString = ret.getByteString(3);
            if (byteString != null) {
                ua2 ua2Var = new ua2();
                ua2Var.fromProtobuf(byteString.g());
                k12.b bVar = k12.b.f285577e;
                q12.c cVar = new q12.c(finderSettingProtectUI.f121105r);
                cVar.D0().set(52, (kt2) ua2Var.getCustom(1));
                bVar.P2(cVar, q12.j.f332234p);
                rj.l lVar = com.tencent.mm.plugin.finder.profile.uic.n2.f117144s;
                AppCompatActivity context3 = finderSettingProtectUI.getContext();
                kotlin.jvm.internal.o.f(context3, "getContext(...)");
                com.tencent.mm.plugin.finder.profile.uic.j2 j2Var = (com.tencent.mm.plugin.finder.profile.uic.j2) lVar.get(np2.c.e(context3));
                if (j2Var != null) {
                    j2Var.D = (kt2) ua2Var.getCustom(1);
                }
            }
        } else if (req.getInteger(29) == 2) {
            AppCompatActivity context4 = finderSettingProtectUI.getContext();
            int i18 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var3 = new com.tencent.mm.ui.widget.dialog.b4(context4);
            b4Var3.f198353c = finderSettingProtectUI.getContext().getString(R.string.ij5);
            b4Var3.b(R.raw.toast_ok);
            b4Var3.c();
            k12.b bVar2 = k12.b.f285577e;
            q12.c cVar2 = new q12.c(finderSettingProtectUI.f121105r);
            cVar2.D0().set(52, null);
            bVar2.P2(cVar2, q12.j.f332234p);
            rj.l lVar2 = com.tencent.mm.plugin.finder.profile.uic.n2.f117144s;
            AppCompatActivity context5 = finderSettingProtectUI.getContext();
            kotlin.jvm.internal.o.f(context5, "getContext(...)");
            com.tencent.mm.plugin.finder.profile.uic.j2 j2Var2 = (com.tencent.mm.plugin.finder.profile.uic.j2) lVar2.get(np2.c.e(context5));
            if (j2Var2 != null) {
                j2Var2.D = null;
            }
        }
        finderSettingProtectUI.T6();
    }
}
