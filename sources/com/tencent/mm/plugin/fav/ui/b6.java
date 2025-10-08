package com.tencent.mm.plugin.fav.ui;

import android.app.Dialog;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.zg;

/* loaded from: classes3.dex */
public class b6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f94955d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Dialog f94956e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FavTagEditUI f94957f;

    public b6(FavTagEditUI favTagEditUI, List list, Dialog dialog) {
        this.f94957f = favTagEditUI;
        this.f94955d = list;
        this.f94956e = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        LinkedList linkedList = new LinkedList();
        FavTagEditUI favTagEditUI = this.f94957f;
        LinkedList linkedList2 = favTagEditUI.f94868e.field_tagProto.f402531f;
        Iterator it = this.f94955d.iterator();
        while (true) {
            i16 = 0;
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            a02.a aVarF = a02.b.f63a.f(str);
            if (aVarF != null) {
                i16 = aVarF.field_id;
                int iIndexOf = linkedList2.indexOf(Integer.valueOf(i16));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTagEditUI", "[addTagSingleSelect] index = " + iIndexOf + ", remove ids size = " + linkedList2.size(), null);
                if (iIndexOf > 0) {
                    linkedList2.remove(iIndexOf);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTagEditUI", "[addTagSingleSelect] tag name = " + str + ", tagID = " + i16, null);
            zg zgVar = new zg();
            zgVar.f415998e = i16;
            zgVar.f415999f = str;
            zgVar.f415997d = favTagEditUI.f94868e.field_id;
            zgVar.f416000g = 1;
            linkedList.add(zgVar);
        }
        while (i16 < linkedList2.size()) {
            int iIntValue = ((Integer) linkedList2.get(i16)).intValue();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTagEditUI", "[addTagSingleSelect] remove tag id = " + iIntValue, null);
            a02.a aVarE = a02.b.f63a.e(iIntValue);
            if (aVarE == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavTagEditUI", "[addTagSingleSelect] favTag = null, id = " + iIntValue, null);
            } else {
                zg zgVar2 = new zg();
                zgVar2.f415998e = iIntValue;
                zgVar2.f415999f = aVarE.field_name;
                zgVar2.f415997d = favTagEditUI.f94868e.field_id;
                zgVar2.f416000g = 2;
                linkedList.add(zgVar2);
            }
            i16++;
        }
        vz1.a4 a4VarVb = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).vb();
        final Dialog dialog = this.f94956e;
        ((a02.l) a4VarVb).J3(linkedList, new di5.l() { // from class: com.tencent.mm.plugin.fav.ui.b6$$a
            @Override // di5.l
            public final Object invoke(Object obj) {
                b6 b6Var = this.f94958d;
                b6Var.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    return null;
                }
                com.tencent.mm.sdk.platformtools.x3.h(new c6(b6Var, dialog));
                return null;
            }
        });
    }
}
