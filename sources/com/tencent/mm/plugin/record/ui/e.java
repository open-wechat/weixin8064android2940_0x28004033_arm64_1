package com.tencent.mm.plugin.record.ui;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import vz1.g3;

/* loaded from: classes7.dex */
public class e implements g3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f146156d;

    public e(f fVar) {
        this.f146156d = fVar;
    }

    @Override // vz1.g3
    public void r5(vz1.s1 s1Var) {
        f fVar = this.f146156d;
        b bVar = (b) fVar.f146179q;
        long j16 = s1Var.field_favLocalId;
        if (j16 != bVar.f146127c.field_localId) {
            m2.j("MicroMsg.FavRecordAdapter", "not equal Id %d %d", Long.valueOf(j16), Long.valueOf(bVar.f146127c.field_localId));
            return;
        }
        if (4 == s1Var.field_status) {
            HashMap map = f.f146162y;
            String str = s1Var.field_dataId;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "null";
            }
            map.put(str, Boolean.TRUE);
        }
        boolean zF0 = s1Var.F0();
        q3 q3Var = fVar.f146172g;
        if (zF0) {
            q3Var.post(new d(this, s1Var));
        }
        q3Var.post(fVar.f146185w);
    }
}
