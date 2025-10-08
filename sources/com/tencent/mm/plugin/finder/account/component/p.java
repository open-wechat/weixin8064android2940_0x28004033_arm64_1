package com.tencent.mm.plugin.finder.account.component;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import c75.s0;
import c75.x;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.account.api.component.FinderAccountSwitchDrawer;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.ui.FinderCreateContactUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.oc;
import com.tencent.mm.ui.tc;
import com.tencent.mm.view.drawer.RecyclerViewDrawer;
import dz0.na;
import tw4.u7;

/* loaded from: classes2.dex */
public final class p implements x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f96016d;

    public p(s sVar) {
        this.f96016d = sVar;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        s0 holder = (s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        n12.a aVar = (n12.a) holder.f20435i;
        s sVar = this.f96016d;
        if (sVar.f96024i.a(sVar.getContext())) {
            return;
        }
        String str = aVar.f308193d.field_nickname;
        if (str == null || str.length() == 0) {
            if (!aVar.f308196g) {
                u7.m(sVar.getContext(), sVar.getResources().getString(R.string.f47179ci1, Integer.valueOf(sVar.f96027o)));
                return;
            }
            Intent intent = new Intent();
            int integer = sVar.f96029q.getInteger(0);
            intent.putExtra("KEY_CREATE_SCENE_USER_TYPE", integer != 1 ? integer != 2 ? integer != 3 ? integer != 4 ? 0 : 103 : 104 : 101 : 102);
            intent.putExtra("KEY_CREATE_SCENE_FEED_ID", sVar.f96029q.getLong(1));
            m2.j("MicroMsg.NewLife.FinderAccountSwitchUICForNewLife", "onAddAccount() called with: requestCode:11104 context = " + sVar.getContext(), null);
            na naVar = (na) n0.c(na.class);
            Activity context = sVar.getContext();
            ((j0) naVar).getClass();
            kotlin.jvm.internal.o.g(context, "context");
            intent.addFlags(67108864);
            intent.setClass(context, FinderCreateContactUI.class);
            MMFragmentActivity mMFragmentActivity = context instanceof MMFragmentActivity ? (MMFragmentActivity) context : null;
            oc ocVarStartActivityForResult = mMFragmentActivity != null ? mMFragmentActivity.startActivityForResult(intent) : null;
            if (ocVarStartActivityForResult != null) {
                ((tc) ocVarStartActivityForResult).f196675a = r.f96018a;
            }
            FinderAccountSwitchDrawer finderAccountSwitchDrawer = sVar.f96020e;
            if (finderAccountSwitchDrawer != null) {
                RecyclerViewDrawer.o(finderAccountSwitchDrawer, false, 1, null);
            }
        }
    }
}
