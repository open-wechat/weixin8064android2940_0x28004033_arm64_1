package com.tencent.mm.ui.contact;

import android.content.DialogInterface;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class v9 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f194275d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f194276e;

    public v9(SelectContactUI selectContactUI, LinkedList linkedList) {
        this.f194276e = selectContactUI;
        this.f194275d = linkedList;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = SelectContactUI.f193611f2;
        SelectContactUI selectContactUI = this.f194276e;
        selectContactUI.getClass();
        LinkedList linkedList = this.f194275d;
        nh5.a.g(null, linkedList.size() > 0);
        LinkedList linkedList2 = new LinkedList();
        for (int i18 = 0; i18 < linkedList.size(); i18++) {
            linkedList2.add(3);
        }
        new xp4.d4(selectContactUI, new w9(selectContactUI)).f(linkedList, linkedList2, null);
    }
}
