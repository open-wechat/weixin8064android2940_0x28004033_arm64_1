package com.tencent.mm.ui.chatting.presenter;

import android.database.Cursor;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import nt0.n8;
import wq4.ll2;
import wq4.um2;

/* loaded from: classes7.dex */
public final class i0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k0 f189928d;

    /* renamed from: e */
    public final /* synthetic */ boolean f189929e;

    public i0(k0 k0Var, boolean z16) {
        this.f189928d = k0Var;
        this.f189929e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        rn0.q qVarU;
        pp2.i iVar;
        um2 um2Var;
        Cursor cursorG1 = ((k8) n8.b().v()).g1(this.f189928d.f189943e, 0, -1);
        if (cursorG1 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FeedHistoryListPresenter", "loadData cursor is null!!", null);
            return;
        }
        k0 k0Var = this.f189928d;
        boolean z16 = this.f189929e;
        try {
            ArrayList arrayList = new ArrayList();
            while (cursorG1.moveToNext()) {
                i8 i8Var = new i8();
                i8Var.convertFrom(cursorG1);
                String strJ = i8Var.j();
                if (strJ != null && (qVarU = rn0.q.u(strJ)) != null) {
                    int i16 = qVarU.f347435i;
                    k0Var.getClass();
                    if ((i16 == 51 || i16 == 129) && (iVar = (pp2.i) qVarU.x(pp2.i.class)) != null && (um2Var = iVar.f329481b) != null) {
                        ll2 ll2Var = new ll2();
                        ll2Var.set(0, Long.valueOf(i8Var.getMsgId()));
                        ll2Var.set(3, i8Var.V0());
                        ll2Var.set(1, Long.valueOf(i8Var.getCreateTime()));
                        ll2Var.set(2, um2Var);
                        arrayList.add(ll2Var);
                    }
                }
            }
            ((rd5.t0) rd5.t0.f344539d).B(new h0(k0Var, arrayList, z16));
            ai5.b.a(cursorG1, null);
        } finally {
        }
    }
}
