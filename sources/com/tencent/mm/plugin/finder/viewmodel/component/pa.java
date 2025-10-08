package com.tencent.mm.plugin.finder.viewmodel.component;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* loaded from: classes2.dex */
public final class pa extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderDescPanelUIC f127364d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f127365e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pa(FinderDescPanelUIC finderDescPanelUIC, boolean z16) {
        super(0);
        this.f127364d = finderDescPanelUIC;
        this.f127365e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        FinderDescPanelUIC finderDescPanelUIC = this.f127364d;
        finderDescPanelUIC.f125495t = this.f127365e;
        ((ArrayList) finderDescPanelUIC.f125496u).clear();
        ((LinkedHashMap) finderDescPanelUIC.f125497v).clear();
        finderDescPanelUIC.B3((ad) ((oh5.n) finderDescPanelUIC.f125488m).getValue());
        finderDescPanelUIC.B3((vd) ((oh5.n) finderDescPanelUIC.f125492q).getValue());
        finderDescPanelUIC.B3((ie) ((oh5.n) finderDescPanelUIC.f125489n).getValue());
        finderDescPanelUIC.B3((ze) ((oh5.n) finderDescPanelUIC.f125490o).getValue());
        finderDescPanelUIC.B3((b1) ((oh5.n) finderDescPanelUIC.f125494s).getValue());
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        if (((Boolean) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f119027fc).getValue()).p()).booleanValue()) {
            finderDescPanelUIC.B3((ca) ((oh5.n) finderDescPanelUIC.f125493r).getValue());
        }
        if (!finderDescPanelUIC.f125495t || ((Boolean) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f119012ec).getValue()).p()).booleanValue()) {
            finderDescPanelUIC.B3((hd) ((oh5.n) finderDescPanelUIC.f125491p).getValue());
        }
        return oh5.f0.f319900a;
    }
}
