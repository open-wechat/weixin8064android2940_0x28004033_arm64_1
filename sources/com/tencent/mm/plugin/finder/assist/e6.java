package com.tencent.mm.plugin.finder.assist;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.ui.rc;
import java.util.ArrayList;
import wq4.al2;

/* loaded from: classes7.dex */
public final class e6 implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderItem f96647a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f96648b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f96649c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ al2 f96650d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f96651e;

    public e6(FinderItem finderItem, AppCompatActivity appCompatActivity, int i16, al2 al2Var, di5.l lVar) {
        this.f96647a = finderItem;
        this.f96648b = appCompatActivity;
        this.f96649c = i16;
        this.f96650d = al2Var;
        this.f96651e = lVar;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        ArrayList<String> arrayList = new ArrayList<>();
        AppCompatActivity activity = this.f96648b;
        FinderItem finderItem = this.f96647a;
        if (i16 == -1) {
            ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("SendMsgUsernames") : null;
            if (stringArrayListExtra == null) {
                stringArrayListExtra = new ArrayList<>(0);
            }
            arrayList = stringArrayListExtra;
            com.tencent.mm.sdk.platformtools.m2.j("FinderCommonService", "share finderObject " + finderItem.getId() + " to " + arrayList, null);
            ((PluginMessengerFoundation) bv4.n0.c(PluginMessengerFoundation.class)).da().h(arrayList);
            if (!arrayList.isEmpty()) {
                kotlin.jvm.internal.o.g(activity, "activity");
                Object objA = d05.z.f207384a.a(activity).a(jz.class);
                kotlin.jvm.internal.o.f(objA, "get(...)");
                g42.d dVarR = pp2.k9.R((pp2.k9) objA, 0, 1, null);
                if (dVarR != null) {
                    dVarR.a(new g42.a(1, finderItem.getId()));
                }
            }
        } else {
            kotlin.jvm.internal.o.g(activity, "activity");
            Object objA2 = d05.z.f207384a.a(activity).a(jz.class);
            kotlin.jvm.internal.o.f(objA2, "get(...)");
            g42.d dVarR2 = pp2.k9.R((pp2.k9) objA2, 0, 1, null);
            if (dVarR2 != null) {
                dVarR2.a(new g42.a(3, finderItem.getId()));
            }
        }
        long j16 = i16 == -1 ? 1L : 2L;
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3 f3Var = (fk2.f3) mVarC;
        long id6 = finderItem.getId();
        int i17 = this.f96649c;
        String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(arrayList, ";");
        kotlin.jvm.internal.o.f(strC1, "listToString(...)");
        fk2.f3.xd(f3Var, id6, i17, j16, strC1, this.f96650d, arrayList.size(), null, null, 192, null);
        di5.l lVar = this.f96651e;
        if (lVar != null) {
            lVar.invoke(arrayList);
        }
    }
}
