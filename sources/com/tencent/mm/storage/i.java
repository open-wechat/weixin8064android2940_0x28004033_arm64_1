package com.tencent.mm.storage;

import android.util.SparseArray;

/* loaded from: classes4.dex */
public class i extends ht4.l0 {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f183463f = {ht4.l0.getCreateSQLs(gl.n.initAutoDBInfo(null), "AddContactAntispamTicket")};

    /* renamed from: d, reason: collision with root package name */
    public final SparseArray f183464d;

    /* renamed from: e, reason: collision with root package name */
    public final xu4.a0 f183465e;

    public i(ht4.i0 i0Var) {
        super(i0Var, gl.n.initAutoDBInfo(null), "AddContactAntispamTicket", null);
        this.f183464d = new SparseArray();
        this.f183465e = (xu4.a0) i0Var;
    }

    public String G0(String str, int i16) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        String str2 = (String) this.f183464d.get(str.hashCode());
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            return str2;
        }
        h hVar = new h();
        hVar.field_userName = str;
        if (!get(hVar, "userName")) {
            return null;
        }
        O0(hVar.field_userName, hVar.field_scene, hVar.field_ticket);
        return hVar.field_ticket;
    }

    public void O0(String str, int i16, String str2) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        this.f183464d.put(str.hashCode(), str2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AntispamTicketStorage", "justAddToCache, username:%s, scene:%d, ticket:%s", str, Integer.valueOf(i16), str2);
    }

    public void x0(String str, int i16, String str2) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        h hVar = new h();
        hVar.field_userName = str;
        hVar.field_scene = i16;
        hVar.field_ticket = str2;
        boolean zReplace = replace(hVar);
        O0(str, i16, str2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AntispamTicketStorage", "addTicket, username:%s, scene:%d, ticket:%s, result: %b", str, Integer.valueOf(i16), str2, Boolean.valueOf(zReplace));
    }
}
