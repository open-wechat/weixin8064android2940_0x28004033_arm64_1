package com.tencent.mm.plugin.fav.ui;

import android.app.Dialog;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.zg;

/* loaded from: classes3.dex */
public class pa implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String[] f95660d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f95661e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Dialog f95662f;

    public pa(FavoriteIndexUI favoriteIndexUI, String[] strArr, List list, Dialog dialog) {
        this.f95660d = strArr;
        this.f95661e = list;
        this.f95662f = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        LinkedList linkedList = new LinkedList();
        ArrayList arrayList = new ArrayList();
        for (String str : this.f95660d) {
            a02.a aVarF = a02.b.f63a.f(str);
            if (aVarF == null) {
                arrayList.add(str);
                i16 = 0;
            } else {
                i16 = aVarF.field_id;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteIndexUI", "tag name = " + str + ", tagID = " + i16, null);
            int i17 = 0;
            while (true) {
                List list = this.f95661e;
                if (i17 < list.size()) {
                    vz1.d2 d2Var = (vz1.d2) list.get(i17);
                    zg zgVar = new zg();
                    zgVar.f415998e = i16;
                    zgVar.f415999f = str;
                    zgVar.f415997d = d2Var.field_id;
                    zgVar.f416000g = 1;
                    linkedList.add(zgVar);
                    i17++;
                }
            }
        }
        vz1.a4 a4VarVb = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).vb();
        final Dialog dialog = this.f95662f;
        ((a02.l) a4VarVb).J3(linkedList, new di5.l() { // from class: com.tencent.mm.plugin.fav.ui.pa$$a
            @Override // di5.l
            public final Object invoke(Object obj) {
                pa paVar = this.f95663d;
                paVar.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    return null;
                }
                com.tencent.mm.sdk.platformtools.x3.h(new qa(paVar, dialog));
                return null;
            }
        });
    }
}
