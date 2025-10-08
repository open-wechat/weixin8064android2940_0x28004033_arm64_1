package com.tencent.mm.plugin.ipcall.ui;

import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class l0 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bz2.l f134419d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f134420e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f134421f;

    public l0(m0 m0Var, bz2.l lVar, int i16) {
        this.f134421f = m0Var;
        this.f134419d = lVar;
        this.f134420e = i16;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (i16 == 0) {
            m0 m0Var = this.f134421f;
            m0Var.getClass();
            bz2.l lVar = this.f134419d;
            if (lVar.field_addressId > 0) {
                bz2.m mVarBa = com.tencent.mm.plugin.ipcall.model.r.Ba();
                long j16 = lVar.field_addressId;
                mVarBa.getClass();
                if (j16 > 0) {
                    mVarBa.f18744d.delete("IPCallRecord", "addressId=?", new String[]{String.valueOf(j16)});
                }
            } else {
                bz2.m mVarBa2 = com.tencent.mm.plugin.ipcall.model.r.Ba();
                String str = lVar.field_phonenumber;
                mVarBa2.getClass();
                if (!x8.K0(str)) {
                    mVarBa2.f18744d.delete("IPCallRecord", "phonenumber=?", new String[]{str});
                }
            }
            j3 j3Var = m0Var.f134455b;
            j3Var.f134405q.remove(this.f134420e);
            j3Var.notifyDataSetChanged();
            if (m0Var.f134455b.getCount() > 0) {
                View view = m0Var.f134456c;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallAddressController", "deleteRecordIntenal", "(Lcom/tencent/mm/plugin/ipcall/model/storage/IPCallRecord;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/ipcall/ui/IPCallAddressController", "deleteRecordIntenal", "(Lcom/tencent/mm/plugin/ipcall/model/storage/IPCallRecord;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            View view2 = m0Var.f134456c;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallAddressController", "deleteRecordIntenal", "(Lcom/tencent/mm/plugin/ipcall/model/storage/IPCallRecord;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/ipcall/ui/IPCallAddressController", "deleteRecordIntenal", "(Lcom/tencent/mm/plugin/ipcall/model/storage/IPCallRecord;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
