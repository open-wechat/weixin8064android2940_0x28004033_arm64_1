package com.tencent.mm.plugin.finder.ui;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FavFragment;", "Lcom/tencent/mm/plugin/finder/ui/SettingFragment;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class FavFragment extends SettingFragment {
    public FavFragment() {
        super("    \u6536\u85cf   ", 2);
    }

    @Override // com.tencent.mm.plugin.finder.ui.SettingFragment
    public ArrayList e0() throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Object next;
        Set stringSet = com.tencent.mm.sdk.platformtools.r4.M("finder_debug_settings_fav").getStringSet("fav_1", ph5.r0.f327433d);
        kotlin.jvm.internal.o.d(stringSet);
        HashSet hashSet = new HashSet(stringSet);
        List listD0 = d0();
        ArrayList arrayList = new ArrayList();
        for (String str : ph5.n0.B0(hashSet)) {
            Iterator it = listD0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.o.b(((o32.g) next).f316324d, str)) {
                    break;
                }
            }
            o32.g gVar = (o32.g) next;
            if (gVar != null) {
                arrayList.add(gVar);
            }
        }
        return arrayList;
    }
}
