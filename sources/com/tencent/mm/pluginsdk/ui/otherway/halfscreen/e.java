package com.tencent.mm.pluginsdk.ui.otherway.halfscreen;

import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import c75.s0;
import c75.x;
import com.tencent.mm.pluginsdk.ui.otherway.t;
import com.tencent.mm.pluginsdk.ui.otherway.u;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import oh5.f0;
import ph5.n0;

/* loaded from: classes6.dex */
public final class e implements x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f180521d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y60.g f180522e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t f180523f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f180524g;

    public e(ArrayList arrayList, y60.g gVar, t tVar, i iVar) {
        this.f180521d = arrayList;
        this.f180522e = gVar;
        this.f180523f = tVar;
        this.f180524g = iVar;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        f0 f0Var;
        s0 holder = (s0) h3Var;
        o.g(adapter, "adapter");
        o.g(view, "view");
        o.g(holder, "holder");
        ArrayList arrayList = this.f180521d;
        u uVar = (u) n0.Y(arrayList, i16);
        i iVar = this.f180524g;
        if (uVar != null) {
            this.f180522e.b(uVar);
            t tVar = this.f180523f;
            tVar.b(tVar.f180565a, uVar);
            iVar.getActivity().finish();
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.s(iVar.f180529d, "onItemClick, position: " + i16 + ", dataList size: " + arrayList.size(), null);
        }
    }
}
