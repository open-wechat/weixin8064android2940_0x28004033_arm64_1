package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes2.dex */
public final class x4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sf2.z0 f99219d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99220e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w5 f99221f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x4(sf2.z0 z0Var, c75.s0 s0Var, w5 w5Var) {
        super(1);
        this.f99219d = z0Var;
        this.f99220e = s0Var;
        this.f99221f = w5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        tn2.n nVar;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        sf2.z0 z0Var = this.f99219d;
        z0Var.F = zBooleanValue;
        Context context = this.f99220e.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        if (jzVar != null) {
            FinderItem finderItem = z0Var.E;
            w5 w5Var = this.f99221f;
            if (zBooleanValue) {
                tn2.n nVar2 = w5Var.f99161e.f100482o;
                FrameLayout frameLayoutP = nVar2 != null ? nVar2.p() : null;
                if (frameLayoutP != null) {
                    frameLayoutP.setVisibility(0);
                }
                g42.d dVarR = pp2.k9.R(jzVar, 0, 1, null);
                if (dVarR != null) {
                    dVarR.a(new g42.a(13, finderItem.field_id));
                }
            } else {
                tn2.n nVar3 = w5Var.f99161e.f100482o;
                FrameLayout frameLayoutP2 = nVar3 != null ? nVar3.p() : null;
                if (frameLayoutP2 != null) {
                    frameLayoutP2.setVisibility(8);
                }
                g42.d dVarR2 = pp2.k9.R(jzVar, 0, 1, null);
                if (dVarR2 != null) {
                    dVarR2.a(new g42.a(5, finderItem.field_id));
                }
                com.tencent.mm.plugin.finder.feed.b7 b7Var = w5Var.f99161e;
                com.tencent.mm.plugin.finder.feed.b7 b7Var2 = b7Var instanceof com.tencent.mm.plugin.finder.feed.b7 ? b7Var : null;
                if (b7Var2 != null && (nVar = b7Var2.f100482o) != null) {
                    nVar.s().y(false);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
