package hy2;

/* loaded from: classes9.dex */
public abstract class a {
    public static void a(int i16, int i17) {
        switch (i16) {
            case 1:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 21L, 1L, false);
                break;
            case 2:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 23L, 1L, false);
                break;
            case 3:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 22L, 1L, false);
                break;
            case 4:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 20L, 1L, false);
                break;
            case 5:
                switch (i17) {
                    case 0:
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 10L, 1L, false);
                        break;
                    case 1:
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 11L, 1L, false);
                        break;
                    case 2:
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 12L, 1L, false);
                        break;
                    case 3:
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 13L, 1L, false);
                        break;
                    case 4:
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 14L, 1L, false);
                        break;
                    case 5:
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 15L, 1L, false);
                        break;
                    case 6:
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 16L, 1L, false);
                        break;
                    case 7:
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 17L, 1L, false);
                        break;
                    case 8:
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 18L, 1L, false);
                        break;
                }
            case 6:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 28L, 1L, false);
                break;
        }
    }

    public static void b(int i16) {
        if (i16 == 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 43L, 1L, false);
            return;
        }
        if (i16 == 1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 41L, 1L, false);
        } else if (i16 == 2) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 42L, 1L, false);
        } else {
            if (i16 != 4) {
                return;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 40L, 1L, false);
        }
    }
}
