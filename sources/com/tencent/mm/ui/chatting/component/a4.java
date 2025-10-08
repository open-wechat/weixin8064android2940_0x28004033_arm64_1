package com.tencent.mm.ui.chatting.component;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes7.dex */
public class a4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hx4.w f186971d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f186972e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b4 f186973f;

    public a4(b4 b4Var, hx4.w wVar, Context context) {
        this.f186973f = b4Var;
        this.f186971d = wVar;
        this.f186972e = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.storage.i8 i8Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingMoreBtnBarHelper", "delete message", null);
        hx4.w wVar = this.f186971d;
        g73.a[] aVarArr = (g73.a[]) ((com.tencent.mm.ui.chatting.adapter.k) wVar).U.toArray(new g73.a[0]);
        Arrays.sort(aVarArr, new z3(this));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) ((com.tencent.mm.ui.chatting.adapter.k) wVar).K;
        int size = arrayList2.size();
        int i17 = size;
        for (g73.a aVar : aVarArr) {
            do {
                size--;
                if (size >= 0) {
                    i8Var = (com.tencent.mm.storage.i8) arrayList2.get(size);
                    if (i8Var.getMsgId() <= aVar.f236580a) {
                        break;
                    }
                }
            } while (i8Var.m2());
            long msgId = i8Var.getMsgId();
            long j16 = aVar.f236580a;
            if (!(msgId == j16)) {
                do {
                    size--;
                    if (size < 0) {
                        break;
                    }
                } while (((com.tencent.mm.storage.i8) arrayList2.get(size)).getMsgId() != j16);
            } else {
                for (int i18 = i17 - 1; i18 > size; i18--) {
                    arrayList.add(p53.k1.a((com.tencent.mm.storage.i8) arrayList2.get(i18)));
                }
            }
            i17 = size;
        }
        b4 b4Var = this.f186973f;
        int i19 = ((a1) ((hx4.m) b4Var.f187031d.f186947d.f315255c.a(hx4.m.class))).A;
        int i26 = ((a1) ((hx4.m) b4Var.f187031d.f186947d.f315255c.a(hx4.m.class))).B;
        CopyOnWriteArraySet copyOnWriteArraySet = ((com.tencent.mm.ui.chatting.adapter.k) wVar).U;
        e5 e5Var = b4Var.f187031d;
        Context context = this.f186972e;
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingEditModeDelMsg", "do delete msg fail, context is null", null);
        } else if (copyOnWriteArraySet == null || copyOnWriteArraySet.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingEditModeDelMsg", "do delete msg fail, select ids is empty", null);
        } else {
            e5.f187304q.a(new com.tencent.mm.ui.chatting.d3(copyOnWriteArraySet, tw4.e1.P(context, context.getString(R.string.f46545yv), context.getString(R.string.bot), true, false, null), e5Var));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingEditModeDelMsg", "do delete msg by QuickSelect, ClickCount=%d, ResultCount=%d", Integer.valueOf(i19), Integer.valueOf(i26));
            ah0.v.J(null, new wy4.l(4L, copyOnWriteArraySet.size(), 0L, i19, i26, 1L));
        }
        if (arrayList.size() > 0) {
            com.tencent.mm.ui.chatting.e3.a(context, new CopyOnWriteArraySet(arrayList), b4Var.f187031d);
        }
        b4Var.f187031d.j0();
    }
}
