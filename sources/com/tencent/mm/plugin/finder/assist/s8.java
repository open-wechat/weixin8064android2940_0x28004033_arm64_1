package com.tencent.mm.plugin.finder.assist;

import wq4.m06;
import wq4.yx3;

/* loaded from: classes3.dex */
public final class s8 {

    /* renamed from: a */
    public static final s8 f97065a = new s8();

    /* renamed from: b */
    public static int f97066b;

    public final void a(m06 tag) {
        kotlin.jvm.internal.o.g(tag, "tag");
        String string = tag.getString(1);
        w8 w8Var = y8.f97209a;
        if (kotlin.jvm.internal.o.b(string, y8.f97227s.f97187b)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1552L, 10L);
            u8 u8Var = u8.f97112a;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorFlowStats", "reportPost", null);
            return;
        }
        if (kotlin.jvm.internal.o.b(string, y8.C.f97187b)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1552L, 11L);
            u8 u8Var2 = u8.f97112a;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorFlowStats", "reportCancel", null);
            return;
        }
        if (kotlin.jvm.internal.o.b(string, y8.f97229u.f97187b)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1552L, 12L);
            b(tag);
            u8 u8Var3 = u8.f97112a;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorFlowStats", "reportFailedCreateLive", null);
            return;
        }
        if (kotlin.jvm.internal.o.b(string, y8.f97232x.f97187b)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1552L, 13L);
            b(tag);
            u8 u8Var4 = u8.f97112a;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorFlowStats", "reportFailedJoinLive", null);
            return;
        }
        if (kotlin.jvm.internal.o.b(string, y8.f97234z.f97187b)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1552L, 14L);
            u8 u8Var5 = u8.f97112a;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorFlowStats", "reportFailedEnterRoom", null);
            return;
        }
        if (kotlin.jvm.internal.o.b(string, y8.B.f97187b)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1552L, 15L);
            u8 u8Var6 = u8.f97112a;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorFlowStats", "reportFailedShareFeed", null);
        } else if (kotlin.jvm.internal.o.b(string, y8.f97230v.f97187b)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1552L, 16L);
            u8 u8Var7 = u8.f97112a;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorFlowStats", "reportRecheckRealName", null);
        } else if (kotlin.jvm.internal.o.b(string, y8.D.f97187b)) {
            f97066b = 1;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1552L, 17L);
            u8 u8Var8 = u8.f97112a;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorFlowStats", "reportSuccLive", null);
        }
    }

    public final void b(m06 m06Var) {
        com.tencent.mm.protobuf.g byteString = m06Var.getByteString(4);
        if (byteString != null) {
            yx3 yx3Var = new yx3();
            try {
                yx3Var.parseFrom(byteString.g());
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                yx3Var = null;
            }
            if (yx3Var != null) {
                int integer = yx3Var.getInteger(1);
                if (integer == -100038) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1552L, 40L);
                    return;
                }
                switch (integer) {
                    case -200018:
                    case -200017:
                        break;
                    default:
                        switch (integer) {
                            case -200013:
                                break;
                            case -200012:
                            case -200011:
                                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1552L, 41L);
                                break;
                            case -200010:
                                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1552L, 44L);
                                break;
                            case -200009:
                                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1552L, 43L);
                                break;
                            default:
                                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1552L, 45L);
                                break;
                        }
                        return;
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1552L, 42L);
            }
        }
    }
}
