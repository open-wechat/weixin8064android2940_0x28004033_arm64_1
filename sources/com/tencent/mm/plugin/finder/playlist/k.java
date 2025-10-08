package com.tencent.mm.plugin.finder.playlist;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.List;
import wq4.ss0;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class k {
    public k(kotlin.jvm.internal.i iVar) {
    }

    public static final void a(k kVar, FinderPlayListDrawer finderPlayListDrawer) {
        kVar.getClass();
        com.tencent.mm.plugin.finder.assist.h2.a(FinderPlayListDrawer.H, 100L, null, new j(finderPlayListDrawer), com.tencent.mm.plugin.finder.assist.i2.f96753e, null, 18, null);
    }

    public final Integer b(List list, int i16) {
        FinderItem feedObject;
        FinderObject feedObject2;
        zd2 object_extend;
        ss0 ss0Var;
        Object objY = list != null ? ph5.n0.Y(list, i16) : null;
        a2 a2Var = objY instanceof a2 ? (a2) objY : null;
        if (a2Var == null || (feedObject = a2Var.getFeedObject()) == null || (feedObject2 = feedObject.getFeedObject()) == null || (object_extend = feedObject2.getObject_extend()) == null || (ss0Var = (ss0) object_extend.getCustom(0)) == null) {
            return null;
        }
        return Integer.valueOf(ss0Var.getInteger(6));
    }
}
