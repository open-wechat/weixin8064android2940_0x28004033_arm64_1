package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes2.dex */
public final class d30 {
    public d30(kotlin.jvm.internal.i iVar) {
    }

    public final e30 a(FinderItem finderItem) {
        kotlin.jvm.internal.o.g(finderItem, "finderItem");
        e30 e30Var = new e30();
        e30Var.field_createTime = finderItem.getCreateTime();
        e30Var.field_localFlag = 1;
        e30Var.field_finderItem = FinderItem.Companion.h(finderItem);
        e30Var.field_objectType = 0;
        e30Var.field_localId = finderItem.getLocalId();
        e30Var.field_watermarkFlag = finderItem.field_watermarkFlag;
        return e30Var;
    }
}
