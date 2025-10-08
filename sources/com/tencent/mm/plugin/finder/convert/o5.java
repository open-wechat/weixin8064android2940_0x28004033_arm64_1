package com.tencent.mm.plugin.finder.convert;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.view.FinderCommentEditText;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONObject;
import wq4.be2;
import wq4.t51;

/* loaded from: classes2.dex */
public final class o5 implements com.tencent.mm.plugin.lite.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.lite.s f98458a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w5 f98459b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f98460c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderItem f98461d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98462e;

    public o5(com.tencent.mm.plugin.lite.s sVar, w5 w5Var, View view, FinderItem finderItem, c75.s0 s0Var) {
        this.f98458a = sVar;
        this.f98459b = w5Var;
        this.f98460c = view;
        this.f98461d = finderItem;
        this.f98462e = s0Var;
    }

    @Override // com.tencent.mm.plugin.lite.r
    public final boolean onDispatch(long j16, String str, Object obj, int i16) {
        FinderCommentEditText editText;
        Object obj2 = null;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedCommentHeaderConvert", "actionName: " + str, null);
        if (str != null) {
            int iHashCode = str.hashCode();
            FinderItem finderItem = this.f98461d;
            if (iHashCode != -920358756) {
                View view = this.f98460c;
                com.tencent.mm.plugin.lite.s sVar = this.f98458a;
                if (iHashCode != -673610291) {
                    if (iHashCode == 724925971 && str.equals("finderFeedFansHeatupShowKeyboard")) {
                        i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
                        long j17 = sVar.f135535c;
                        Intent intent = new Intent();
                        ((com.tencent.mm.feature.lite.i) g0Var).getClass();
                        LiteAppCenter.closeWindow(j17, intent);
                        w5 w5Var = this.f98459b;
                        com.tencent.mm.plugin.finder.feed.b7 b7Var = w5Var.f99161e;
                        if (!b7Var.I) {
                            tn2.n nVar = b7Var.f100482o;
                            if (nVar != null && (editText = nVar.n().getEditText()) != null) {
                                editText.requestFocus();
                            }
                            view.postDelayed(new m5(w5Var), 800L);
                        }
                        return false;
                    }
                } else if (str.equals("finderFeedFansHeatupGuide")) {
                    i40.g0 g0Var2 = (i40.g0) bv4.n0.c(i40.g0.class);
                    long j18 = sVar.f135535c;
                    Intent intent2 = new Intent();
                    ((com.tencent.mm.feature.lite.i) g0Var2).getClass();
                    LiteAppCenter.closeWindow(j18, intent2);
                    view.postDelayed(new n5(this.f98462e, finderItem), 800L);
                    return false;
                }
            } else if (str.equals("finderFeedFansHeatupCompleted") && (obj instanceof JSONObject)) {
                JSONObject jSONObject = (JSONObject) obj;
                try {
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeGetInt", "", e16);
                }
                int i17 = jSONObject.has("result") ? jSONObject.getInt("result") : 0;
                if (i17 == 1) {
                    d05.u uVar = d05.u.f207372a;
                    androidx.lifecycle.j0 j0VarM3 = ((y42.i0) uVar.e(pp2.f5.class).a(y42.i0.class)).M3(finderItem.getId());
                    be2 be2Var = (be2) j0VarM3.getValue();
                    if (be2Var != null) {
                        String strM = nt0.w1.m();
                        LinkedList list = be2Var.getList(0);
                        kotlin.jvm.internal.o.f(list, "getHelp_promotion_infos(...)");
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (((t51) next).getBoolean(3)) {
                                obj2 = next;
                                break;
                            }
                        }
                        if (obj2 == null) {
                            LinkedList list2 = be2Var.getList(0);
                            t51 t51Var = new t51();
                            t51Var.set(1, strM);
                            t51Var.set(2, Boolean.valueOf(((to2.a1) ((np2.h) uVar.e(pp2.f5.class).c(np2.h.class))).A3()));
                            t51Var.set(3, Boolean.TRUE);
                            list2.addFirst(t51Var);
                            j0VarM3.postValue(be2Var);
                        }
                        be2Var.set(3, 1);
                    }
                }
            }
        }
        return false;
    }
}
