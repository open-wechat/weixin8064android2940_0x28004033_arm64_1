package com.tencent.mm.plugin.finder.assist;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.qc;
import java.util.ArrayList;
import wq4.al2;

/* loaded from: classes7.dex */
public final class l6 implements qc {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderItem f96869d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f96870e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f96871f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ al2 f96872g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f96873h;

    public l6(FinderItem finderItem, AppCompatActivity appCompatActivity, kotlin.jvm.internal.f0 f0Var, al2 al2Var, di5.l lVar) {
        this.f96869d = finderItem;
        this.f96870e = appCompatActivity;
        this.f96871f = f0Var;
        this.f96872g = al2Var;
        this.f96873h = lVar;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        ArrayList<String> arrayList = new ArrayList<>();
        AppCompatActivity activity = this.f96870e;
        FinderItem finderItem = this.f96869d;
        if (i17 == -1) {
            ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("SendMsgUsernames") : null;
            if (stringArrayListExtra == null) {
                stringArrayListExtra = new ArrayList<>(0);
            }
            arrayList = stringArrayListExtra;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", "share finderObject " + finderItem.getId() + " to " + arrayList, null);
            if (!arrayList.isEmpty()) {
                kotlin.jvm.internal.o.g(activity, "activity");
                Object objA = d05.z.f207384a.a(activity).a(jz.class);
                kotlin.jvm.internal.o.f(objA, "get(...)");
                g42.d dVarR = pp2.k9.R((pp2.k9) objA, 0, 1, null);
                if (dVarR != null) {
                    dVarR.a(new g42.a(1, finderItem.getId()));
                }
            }
            ((PluginMessengerFoundation) bv4.n0.c(PluginMessengerFoundation.class)).da().h(arrayList);
            com.tencent.mm.ui.widget.snackbar.j.b(((MMFragmentActivity) activity).getResources().getString(R.string.fw6), null, activity, null, null);
        } else {
            kotlin.jvm.internal.o.g(activity, "activity");
            Object objA2 = d05.z.f207384a.a(activity).a(jz.class);
            kotlin.jvm.internal.o.f(objA2, "get(...)");
            g42.d dVarR2 = pp2.k9.R((pp2.k9) objA2, 0, 1, null);
            if (dVarR2 != null) {
                dVarR2.a(new g42.a(3, finderItem.getId()));
            }
        }
        long j16 = i17 == -1 ? 1L : 2L;
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3 f3Var = (fk2.f3) mVarC;
        long id6 = finderItem.getId();
        int i18 = this.f96871f.f292775d;
        String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(arrayList, ";");
        kotlin.jvm.internal.o.f(strC1, "listToString(...)");
        fk2.f3.xd(f3Var, id6, i18, j16, strC1, this.f96872g, arrayList.size(), null, null, 192, null);
        di5.l lVar = this.f96873h;
        if (lVar != null) {
            lVar.invoke(arrayList);
        }
    }
}
