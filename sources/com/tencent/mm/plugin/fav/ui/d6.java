package com.tencent.mm.plugin.fav.ui;

import android.app.Dialog;
import java.util.LinkedList;
import java.util.List;
import wq4.zg;

/* loaded from: classes3.dex */
public class d6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f94997d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Dialog f94998e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FavTagEditUI f94999f;

    public d6(FavTagEditUI favTagEditUI, List list, Dialog dialog) {
        this.f94999f = favTagEditUI;
        this.f94997d = list;
        this.f94998e = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        LinkedList linkedList = new LinkedList();
        int i16 = 0;
        while (true) {
            FavTagEditUI favTagEditUI = this.f94999f;
            if (i16 >= favTagEditUI.f94878r.size()) {
                vz1.a4 a4VarVb = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).vb();
                final Dialog dialog = this.f94998e;
                ((a02.l) a4VarVb).J3(linkedList, new di5.l() { // from class: com.tencent.mm.plugin.fav.ui.d6$$a
                    @Override // di5.l
                    public final Object invoke(Object obj) {
                        d6 d6Var = this.f95000d;
                        d6Var.getClass();
                        if (!((Boolean) obj).booleanValue()) {
                            return null;
                        }
                        com.tencent.mm.sdk.platformtools.x3.h(new e6(d6Var, dialog));
                        return null;
                    }
                });
                return;
            }
            vz1.d2 d2Var = (vz1.d2) favTagEditUI.f94878r.get(i16);
            for (String str : this.f94997d) {
                a02.a aVarF = a02.b.f63a.f(str);
                int i17 = aVarF == null ? 0 : aVarF.field_id;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTagEditUI", "[addTagMultiSelect] tag name = " + str + ", tagID = " + i17, null);
                zg zgVar = new zg();
                zgVar.f415998e = i17;
                zgVar.f415999f = str;
                zgVar.f415997d = d2Var.field_id;
                zgVar.f416000g = 1;
                linkedList.add(zgVar);
            }
            i16++;
        }
    }
}
