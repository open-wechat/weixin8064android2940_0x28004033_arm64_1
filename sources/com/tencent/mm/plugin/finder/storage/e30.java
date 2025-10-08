package com.tencent.mm.plugin.finder.storage;

import wq4.s61;
import wq4.v04;

/* loaded from: classes2.dex */
public class e30 extends gl.y3 {
    public static final d30 N = new d30(null);
    public static final ht4.e0 P = gl.y3.initAutoDBInfo(e30.class);
    public FinderItem L;
    public ad0.g M;

    public final boolean D0() {
        return this.field_objectType == 7 && this.M != null;
    }

    public final String E0() {
        return "localId:" + this.field_localId + ", objectId:" + ah0.v.t(this.field_objectId) + ", version:" + this.field_version + ", markDeleted:" + this.field_markDeleted;
    }

    public final void F0() {
        FinderItem finderItem = this.L;
        if (finderItem != null) {
            this.field_finderItem = FinderItem.Companion.h(finderItem);
        }
        String[] strArr = dl2.m.f214848n;
        this.field_dbversion = dl2.m.f214849o;
    }

    @Override // gl.y3, ht4.f0
    public ht4.e0 getDBInfo() {
        return P;
    }

    public final v04 getPostInfo() {
        return y0().getPostInfo();
    }

    public final FinderItem y0() {
        if (D0()) {
            return new FinderItem();
        }
        FinderItem finderItem = this.L;
        if (finderItem != null) {
            return finderItem;
        }
        o30 o30Var = FinderItem.Companion;
        s61 field_finderItem = this.field_finderItem;
        kotlin.jvm.internal.o.f(field_finderItem, "field_finderItem");
        FinderItem finderItemG = o30Var.g(field_finderItem, this.field_localId);
        finderItemG.field_watermarkFlag = this.field_watermarkFlag;
        this.L = finderItemG;
        return finderItemG;
    }
}
