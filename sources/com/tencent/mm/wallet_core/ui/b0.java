package com.tencent.mm.wallet_core.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.autogen.mmdata.rpt.WalletAutoReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Stack;
import java.util.UUID;

/* loaded from: classes10.dex */
public abstract class b0 {

    /* renamed from: a */
    public static WalletAutoReportStruct f200755a = null;

    /* renamed from: b */
    public static String f200756b = "";

    /* renamed from: c */
    public static int f200757c = 0;

    /* renamed from: d */
    public static String f200758d = "";

    /* renamed from: e */
    public static Stack f200759e;

    public static String a() {
        if (x8.K0(f200756b)) {
            f200756b = UUID.randomUUID().toString();
        }
        return f200756b;
    }

    public static CharSequence b(View view) {
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i16 = 0; i16 < viewGroup.getChildCount(); i16++) {
            View childAt = viewGroup.getChildAt(i16);
            if (childAt instanceof ViewGroup) {
                String string = b((ViewGroup) childAt).toString();
                if (!x8.K0(string)) {
                    return string;
                }
            } else if (childAt instanceof TextView) {
                String string2 = ((TextView) childAt).getText().toString();
                if (!x8.K0(string2)) {
                    return string2;
                }
            } else if (childAt instanceof Button) {
                String string3 = ((Button) childAt).getText().toString();
                if (!x8.K0(string3)) {
                    return string3;
                }
            } else {
                continue;
            }
        }
        return "";
    }

    public static void c(String str) {
        if (f200759e == null) {
            f200759e = new Stack();
        }
        Stack stack = f200759e;
        if (stack.size() == 0) {
            f200756b = "";
            f200757c = 0;
            f200755a = null;
            f200759e.clear();
            f(1, 1, "[Begin]" + str, "");
        }
        stack.push(str);
        f(2, 1, str, "");
    }

    public static void d(String str) {
        if (f200759e == null) {
            f200759e = new Stack();
        }
        Stack stack = f200759e;
        if (stack.size() > 0) {
            stack.pop();
        }
        if (stack.size() == 0) {
            f(1, 2, "[End]" + str, "");
            stack.clear();
        }
    }

    public static void e(View view) {
        if (view == null) {
            return;
        }
        String string = view instanceof Button ? ((Button) view).getText().toString() : view instanceof TextView ? ((TextView) view).getText().toString() : view instanceof ImageView ? "ImageView" : view instanceof ViewGroup ? ((String) b(view)).toString() : "";
        if (x8.K0(string)) {
            return;
        }
        f(3, 1, string, "");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void f(int i16, int i17, String str, String str2) {
        String str3;
        boolean z16 = false;
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_android_auto_report_config, false);
        m2.j("MicroMsg.WalletAutoReportUtil", " isOpenAutoReport \uff1a%s", Boolean.valueOf(zNa));
        if (zNa) {
            if (!str.equals("MallIndexUIv2") && !str.equals("cgi_1679") && !str.equals("cgi_4362") && !str.equals("cgi_1501") && !str.equals("WalletOfflineEntranceUI") && !str.equals("WalletOfflineCoinPurseUI") && !str.equals("cgi_1742") && !str.equals("cgi_1645") && !str.equals("cgi_568") && !str.equals("cgi_571") && !str.equals("cgi_385") && !str.equals("cgi_1725")) {
                z16 = true;
            }
            if (z16) {
                if (!x8.K0(str)) {
                    if (str.contains(",")) {
                        str = str.replaceAll(",", "+").trim();
                    }
                    if (str.contains("\uff0c")) {
                        str = str.replaceAll("\uff0c", "+").trim();
                    }
                }
                if (f200755a == null) {
                    f200755a = new WalletAutoReportStruct();
                }
                WalletAutoReportStruct walletAutoReportStruct = f200755a;
                walletAutoReportStruct.f59277d = i16;
                walletAutoReportStruct.f59278e = walletAutoReportStruct.b("SessionId", a(), true);
                String str4 = f200758d;
                f200758d = str;
                walletAutoReportStruct.f59280g = walletAutoReportStruct.b("URL", str4 + "/" + str, true);
                walletAutoReportStruct.f59281h = walletAutoReportStruct.b("ReportTimeStamp", String.valueOf(System.currentTimeMillis()), true);
                walletAutoReportStruct.f59282i = (long) i17;
                walletAutoReportStruct.f59283j = walletAutoReportStruct.b("ExtInfo", str2, true);
                int i18 = f200757c + 1;
                f200757c = i18;
                walletAutoReportStruct.f59279f = i18;
                walletAutoReportStruct.k();
                StringBuilder sb6 = new StringBuilder("KindaNativeLog.type: ");
                String str5 = "UseCase";
                switch (i16) {
                    case 1:
                        str3 = "UseCase";
                        break;
                    case 2:
                        str3 = "UIPage";
                        break;
                    case 3:
                        str3 = "View";
                        break;
                    case 4:
                        str3 = "Dialog";
                        break;
                    case 5:
                        str3 = "Cgi";
                        break;
                    case 6:
                        str3 = "SystemEvent";
                        break;
                    default:
                        m2.j("MicroMsg.WalletAutoReportUtil", "unknow type\uff1a%s", Integer.valueOf(i16));
                        str3 = "UseCase";
                        break;
                }
                sb6.append(str3);
                sb6.append("\nKindaNativeLog.sessionID: ");
                sb6.append(f200756b);
                sb6.append("\nKindaNativeLog.url: ");
                sb6.append(str);
                sb6.append("\nKindaNativeLog.action: ");
                switch (i16) {
                    case 1:
                        if (i17 == 1) {
                            str5 = "StartUseCase";
                            break;
                        } else if (i17 == 2) {
                            str5 = "EndUseCase";
                            break;
                        } else {
                            if (i17 != 3) {
                                m2.j("MicroMsg.WalletAutoReportUtil", "unknow action\uff1a%s", Integer.valueOf(i17));
                            }
                            str5 = "ClearedAllUseCase";
                            break;
                        }
                    case 2:
                        if (i17 == 1) {
                            str5 = "ShowUIPage";
                            break;
                        } else {
                            if (i17 != 2) {
                                m2.j("MicroMsg.WalletAutoReportUtil", "unknow action\uff1a%s", Integer.valueOf(i17));
                            }
                            str5 = "DimissUIPage";
                            break;
                        }
                    case 3:
                        if (i17 == 1) {
                            str5 = "ClicKView";
                            break;
                        } else {
                            if (i17 != 2) {
                                m2.j("MicroMsg.WalletAutoReportUtil", "unknow action\uff1a%s", Integer.valueOf(i17));
                            }
                            str5 = "ShowView";
                            break;
                        }
                    case 4:
                        if (i17 == 1) {
                            str5 = "ShowDialog";
                            break;
                        } else {
                            if (i17 != 2) {
                                m2.j("MicroMsg.WalletAutoReportUtil", "unknow action\uff1a%s", Integer.valueOf(i17));
                            }
                            str5 = "ClickDialogButton";
                            break;
                        }
                    case 5:
                        if (i17 == 1) {
                            str5 = "StartCgi";
                            break;
                        } else {
                            if (i17 != 2) {
                                m2.j("MicroMsg.WalletAutoReportUtil", "unknow action\uff1a%s", Integer.valueOf(i17));
                            }
                            str5 = "EndCgi";
                            break;
                        }
                    case 6:
                        str5 = "Terminate";
                        switch (i17) {
                            case 1:
                                str5 = "EnterBackground";
                                break;
                            case 2:
                                str5 = "EnterForeground";
                                break;
                            case 3:
                                str5 = "BecomeActive";
                                break;
                            case 4:
                                str5 = "ResignActive";
                                break;
                            case 5:
                                str5 = "MemoryWarning";
                                break;
                            case 6:
                                break;
                            case 7:
                                str5 = "NetworkChange";
                                break;
                            default:
                                m2.j("MicroMsg.WalletAutoReportUtil", "unknow action\uff1a%s", Integer.valueOf(i17));
                                break;
                        }
                    default:
                        m2.j("MicroMsg.WalletAutoReportUtil", "unknow type\uff1a%s", Integer.valueOf(i16));
                        break;
                }
                sb6.append(str5);
                sb6.append("\nKindaNativeLog.sequence: ");
                sb6.append(f200757c);
                sb6.append("\nKindaNativeLog.ext: ");
                sb6.append(str2);
                sb6.append("\n");
                m2.j("MicroMsg.WalletAutoReportUtil", "KindaNativeLog reportString :%s", sb6.toString());
            }
        }
    }

    public static void g(int i16) {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_android_auto_report_cgi_config, false);
        m2.j("MicroMsg.WalletAutoReportUtil", " isOpenCgiReport \uff1a%s", Boolean.valueOf(zNa));
        if (zNa) {
            f(5, 1, "cgi_" + i16, "");
        }
    }
}
