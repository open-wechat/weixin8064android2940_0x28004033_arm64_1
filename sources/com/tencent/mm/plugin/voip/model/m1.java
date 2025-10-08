package com.tencent.mm.plugin.voip.model;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes13.dex */
public final class m1 {

    /* renamed from: a, reason: collision with root package name */
    public int f166697a;

    /* renamed from: b, reason: collision with root package name */
    public long f166698b;

    /* renamed from: c, reason: collision with root package name */
    public int f166699c;

    /* renamed from: d, reason: collision with root package name */
    public int f166700d;

    public boolean a(String str) {
        this.f166700d = 0;
        try {
            Map mapC = da.c(str, "voipinvitemsg", null);
            if (mapC == null) {
                return false;
            }
            if (mapC.get(".voipinvitemsg.roomid") != null) {
                this.f166697a = x8.O((String) mapC.get(".voipinvitemsg.roomid"), 0);
            }
            if (mapC.get(".voipinvitemsg.key") != null) {
                this.f166698b = x8.U((String) mapC.get(".voipinvitemsg.key"), 0L);
            }
            if (mapC.get(".voipinvitemsg.status") != null) {
                this.f166699c = x8.O((String) mapC.get(".voipinvitemsg.status"), 0);
            }
            if (mapC.get(".voipinvitemsg.invitetype") == null) {
                return true;
            }
            this.f166700d = x8.O((String) mapC.get(".voipinvitemsg.invitetype"), 0);
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.VoipExtension", e16, "", new Object[0]);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VoipExtension", "parse voip message error: %s", e16.getMessage());
            return false;
        }
    }
}
