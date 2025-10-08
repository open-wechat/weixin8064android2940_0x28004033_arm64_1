package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import com.tencent.mm.ui.chatting.view.ServiceNotifyHeaderView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public final class en extends g0 {

    /* renamed from: b */
    public final HashMap f190951b;

    /* renamed from: c */
    public View f190952c;

    /* renamed from: d */
    public ServiceNotifyHeaderView f190953d;

    /* renamed from: e */
    public View f190954e;

    public en(HashMap selectors) {
        kotlin.jvm.internal.o.g(selectors, "selectors");
        this.f190951b = new HashMap();
        Set<Map.Entry> setEntrySet = selectors.entrySet();
        kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
        for (Map.Entry entry : setEntrySet) {
            HashMap map = this.f190951b;
            Object key = entry.getKey();
            kotlin.jvm.internal.o.f(key, "<get-key>(...)");
            map.put(key, ((uz4.f0) ((uz4.h0) entry.getValue())).f377209b);
        }
    }

    public final uz4.g0 a(String tmplId) {
        kotlin.jvm.internal.o.g(tmplId, "tmplId");
        HashMap map = this.f190951b;
        uz4.g0 g0Var = (uz4.g0) map.get(tmplId);
        Set setEntrySet = map.entrySet();
        kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            if (true ^ kotlin.jvm.internal.o.b(((Map.Entry) obj).getKey(), tmplId)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((uz4.i) ((uz4.g0) ((Map.Entry) it.next()).getValue())).a(false);
        }
        if (g0Var != null) {
            ((uz4.i) g0Var).a(true);
        }
        return g0Var;
    }
}
