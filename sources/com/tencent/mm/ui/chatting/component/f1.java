package com.tencent.mm.ui.chatting.component;

import android.content.DialogInterface;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class f1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f187361d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f187362e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinkedList f187363f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g2 f187364g;

    public f1(g2 g2Var, int i16, com.tencent.mm.storage.i8 i8Var, LinkedList linkedList) {
        this.f187364g = g2Var;
        this.f187361d = i16;
        this.f187362e = i8Var;
        this.f187363f = linkedList;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        if (this.f187361d == 1) {
            g2 g2Var = this.f187364g;
            com.tencent.mm.storage.i8 i8Var = this.f187362e;
            int iIntValue = g2Var.f187414p.intValue();
            LinkedList linkedList = this.f187363f;
            g2Var.s0(i8Var, iIntValue, linkedList, 1, 1, 1, (String) linkedList.get(0));
        }
    }
}
