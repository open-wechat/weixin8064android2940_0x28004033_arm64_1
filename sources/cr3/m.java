package cr3;

import com.tencent.mm.plugin.appbrand.jsapi.audio.e0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class m {
    public static final void a(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("doIdKeyReport", "com.tencent.mm.plugin.sns.ad.download.CommonDownloadAndDeeplinkReportHelper");
        switch (i17) {
            case 1:
                if (i16 != 4) {
                    g0.INSTANCE.y(1958, 35);
                    break;
                } else {
                    g0.INSTANCE.y(1958, 160);
                    break;
                }
            case 2:
                if (i16 != 4) {
                    g0.INSTANCE.y(1958, 36);
                    break;
                } else {
                    g0.INSTANCE.y(1958, 161);
                    break;
                }
            case 3:
                if (i16 != 4) {
                    g0.INSTANCE.y(1958, 37);
                    break;
                } else {
                    g0.INSTANCE.y(1958, 162);
                    break;
                }
            case 4:
                if (i16 != 4) {
                    g0.INSTANCE.y(1958, 38);
                    break;
                } else {
                    g0.INSTANCE.y(1958, 163);
                    break;
                }
            case 5:
                if (i16 != 4) {
                    g0.INSTANCE.y(1958, 39);
                    break;
                } else {
                    g0.INSTANCE.y(1958, 164);
                    break;
                }
            case 6:
                if (i16 != 4) {
                    g0.INSTANCE.y(1958, 44);
                    break;
                } else {
                    g0.INSTANCE.y(1958, 170);
                    break;
                }
            case 7:
                if (i16 != 4) {
                    g0.INSTANCE.y(1958, 45);
                    break;
                } else {
                    g0.INSTANCE.y(1958, 171);
                    break;
                }
            case 8:
                if (i16 != 4) {
                    g0.INSTANCE.y(1958, 46);
                    break;
                } else {
                    g0.INSTANCE.y(1958, 172);
                    break;
                }
            case 9:
                if (i16 != 4) {
                    g0.INSTANCE.y(1958, 58);
                    break;
                } else {
                    g0.INSTANCE.y(1958, 190);
                    break;
                }
            case 10:
                if (i16 != 4) {
                    g0.INSTANCE.y(1958, 61);
                    break;
                } else {
                    g0.INSTANCE.y(1958, 192);
                    break;
                }
            case 11:
                if (i16 != 4) {
                    g0.INSTANCE.y(1958, 59);
                    break;
                } else {
                    g0.INSTANCE.y(1958, 191);
                    break;
                }
            case 12:
                if (i16 != 4) {
                    g0.INSTANCE.y(1958, 40);
                    break;
                } else {
                    g0.INSTANCE.y(1958, 152);
                    break;
                }
            case 13:
                if (i16 != 4) {
                    g0.INSTANCE.y(1958, 41);
                    break;
                } else {
                    g0.INSTANCE.y(1958, 150);
                    break;
                }
            case 14:
                if (i16 != 4) {
                    g0.INSTANCE.y(1958, 47);
                    break;
                } else {
                    g0.INSTANCE.y(1958, 151);
                    break;
                }
            case 15:
                if (i16 != 4) {
                    g0.INSTANCE.y(1958, 60);
                    break;
                } else {
                    g0.INSTANCE.y(1958, e0.CTRL_INDEX);
                    break;
                }
            case 16:
                if (i16 != 4) {
                    g0.INSTANCE.y(1958, 111);
                    break;
                } else {
                    g0.INSTANCE.y(1958, 155);
                    break;
                }
            default:
                switch (i17) {
                    case 100:
                        if (i16 != 4) {
                            g0.INSTANCE.y(1958, 49);
                            break;
                        } else {
                            g0.INSTANCE.y(1958, 180);
                            break;
                        }
                    case 101:
                        if (i16 != 4) {
                            g0.INSTANCE.y(1958, 50);
                            break;
                        } else {
                            g0.INSTANCE.y(1958, 181);
                            break;
                        }
                    case 102:
                        if (i16 != 4) {
                            g0.INSTANCE.y(1958, 51);
                            break;
                        } else {
                            g0.INSTANCE.y(1958, 182);
                            break;
                        }
                    case 103:
                        if (i16 != 4) {
                            g0.INSTANCE.y(1958, 56);
                            break;
                        } else {
                            g0.INSTANCE.y(1958, 187);
                            break;
                        }
                    case 104:
                        if (i16 != 4) {
                            g0 g0Var = g0.INSTANCE;
                            g0Var.y(1958, 52);
                            g0Var.y(1958, 54);
                            break;
                        } else {
                            g0 g0Var2 = g0.INSTANCE;
                            g0Var2.y(1958, 183);
                            g0Var2.y(1958, 185);
                            break;
                        }
                    case 105:
                        if (i16 != 4) {
                            g0.INSTANCE.y(1958, 53);
                            break;
                        } else {
                            g0.INSTANCE.y(1958, 184);
                            break;
                        }
                    case 106:
                        if (i16 == 1) {
                            g0.INSTANCE.y(1958, 32);
                            break;
                        } else if (i16 == 4) {
                            g0.INSTANCE.y(1958, 186);
                            break;
                        } else {
                            g0.INSTANCE.y(1958, 55);
                            break;
                        }
                }
        }
        SnsMethodCalculate.markEndTimeMs("doIdKeyReport", "com.tencent.mm.plugin.sns.ad.download.CommonDownloadAndDeeplinkReportHelper");
    }

    public static final void b(int i16, int i17, jr3.a aVar, Boolean bool) {
        SnsMethodCalculate.markStartTimeMs("doReport", "com.tencent.mm.plugin.sns.ad.download.CommonDownloadAndDeeplinkReportHelper");
        switch (i17) {
            case 3:
            case 5:
                pw3.b0.f(aVar != null ? aVar.g() : null, aVar != null ? aVar.b() : null, 0, 11, aVar != null ? aVar.i() : null, aVar != null ? aVar.a() : null, i16, 1);
                a(i16, i17);
                break;
            case 6:
                if (kotlin.jvm.internal.o.b(bool, Boolean.TRUE)) {
                    pw3.b0.f(aVar != null ? aVar.g() : null, aVar != null ? aVar.b() : null, 3, 11, aVar != null ? aVar.i() : null, aVar != null ? aVar.a() : null, i16, 1);
                }
                a(i16, i17);
                break;
            case 7:
                if (kotlin.jvm.internal.o.b(bool, Boolean.TRUE)) {
                    pw3.b0.f(aVar != null ? aVar.g() : null, aVar != null ? aVar.b() : null, 4, 11, aVar != null ? aVar.i() : null, aVar != null ? aVar.a() : null, i16, 1);
                }
                a(i16, i17);
                break;
            case 8:
                if (kotlin.jvm.internal.o.b(bool, Boolean.TRUE)) {
                    pw3.b0.f(aVar != null ? aVar.g() : null, aVar != null ? aVar.b() : null, 2, 11, aVar != null ? aVar.i() : null, aVar != null ? aVar.a() : null, i16, 1);
                }
                a(i16, i17);
                break;
            case 9:
                pw3.b0.f(aVar != null ? aVar.g() : null, aVar != null ? aVar.b() : null, 5, 11, aVar != null ? aVar.i() : null, aVar != null ? aVar.a() : null, i16, 1);
                pw3.b0.f(aVar != null ? aVar.g() : null, aVar != null ? aVar.b() : null, 0, 12, aVar != null ? aVar.i() : null, aVar != null ? aVar.a() : null, i16, 1);
                a(i16, i17);
                break;
            case 10:
                pw3.b0.f(aVar != null ? aVar.g() : null, aVar != null ? aVar.b() : null, 4, 12, aVar != null ? aVar.i() : null, aVar != null ? aVar.a() : null, i16, 1);
                a(i16, i17);
                break;
            case 11:
                pw3.b0.f(aVar != null ? aVar.g() : null, aVar != null ? aVar.b() : null, 1, 12, aVar != null ? aVar.i() : null, aVar != null ? aVar.a() : null, i16, 1);
                a(i16, i17);
                break;
        }
        SnsMethodCalculate.markEndTimeMs("doReport", "com.tencent.mm.plugin.sns.ad.download.CommonDownloadAndDeeplinkReportHelper");
    }

    public static /* synthetic */ void c(int i16, int i17, jr3.a aVar, Boolean bool, int i18, Object obj) {
        SnsMethodCalculate.markStartTimeMs("doReport$default", "com.tencent.mm.plugin.sns.ad.download.CommonDownloadAndDeeplinkReportHelper");
        if ((i18 & 8) != 0) {
            bool = null;
        }
        b(i16, i17, aVar, bool);
        SnsMethodCalculate.markEndTimeMs("doReport$default", "com.tencent.mm.plugin.sns.ad.download.CommonDownloadAndDeeplinkReportHelper");
    }
}
