package com.tencent.mm.plugin.backup.roambackup;

import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f87212d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f87213e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(long j16, Map map) {
        super(1);
        this.f87212d = j16;
        this.f87213e = map;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String message;
        RoamBackupRecoverReport28098Struct it = (RoamBackupRecoverReport28098Struct) obj;
        kotlin.jvm.internal.o.g(it, "it");
        it.f57149k = this.f87212d;
        Map dict = this.f87213e;
        kotlin.jvm.internal.o.g(dict, "dict");
        try {
            String string = new JSONObject(dict).toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            message = wk5.i0.r(string, ",", ";", false);
        } catch (Exception e16) {
            m2.n("MicroMsg.RoamReport28098", e16, "json error", new Object[0]);
            message = e16.getMessage();
        }
        it.p(message);
        return oh5.f0.f319900a;
    }
}
