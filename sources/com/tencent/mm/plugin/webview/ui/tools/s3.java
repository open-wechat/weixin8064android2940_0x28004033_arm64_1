package com.tencent.mm.plugin.webview.ui.tools;

import android.app.PendingIntent;
import android.content.res.Resources;
import android.view.MenuItem;
import com.tencent.mm.plugin.handoff.model.HandOffURL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes6.dex */
public final class s3 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ w3 f176685d;

    public s3(w3 w3Var) {
        this.f176685d = w3Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException, PendingIntent.CanceledException {
        HandOffURL handOffURL;
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        w3 w3Var = this.f176685d;
        yt.a aVar = null;
        com.tencent.mm.sdk.platformtools.m2.j(w3Var.f176820d, "onMMMenuItemSelected: " + i16 + ", " + ((Object) menuItem.getTitle()), null);
        w3Var.c("click", menuItem);
        boolean z16 = menuItem instanceof tw4.h4;
        String str = w3Var.f176820d;
        if (z16) {
            tw4.h4 h4Var = (tw4.h4) menuItem;
            if (h4Var.f367662r) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "onMMMenuItemSelected: disabled, title = " + ((Object) h4Var.getTitle()), null);
                return;
            }
        }
        int itemId = menuItem.getItemId();
        if (itemId == 1) {
            a6 a6VarF = w3Var.f();
            if (a6VarF != null) {
                a6VarF.X(1);
                a6VarF.c().t8(0);
            }
        } else if (itemId == 2) {
            a6 a6VarF2 = w3Var.f();
            if (a6VarF2 != null) {
                a6VarF2.U();
            }
        } else if (itemId == 3) {
            a6 a6VarF3 = w3Var.f();
            if (a6VarF3 != null) {
                a6VarF3.G();
            }
        } else if (itemId == 6) {
            a6 a6VarF4 = w3Var.f();
            if (a6VarF4 != null) {
                a6VarF4.J();
            }
        } else if (itemId == 7) {
            a6 a6VarF5 = w3Var.f();
            if (a6VarF5 != null) {
                a6VarF5.N();
            }
        } else if (itemId == 8) {
            a6 a6VarF6 = w3Var.f();
            if (a6VarF6 != null) {
                a6VarF6.R();
            }
        } else if (itemId == 10) {
            a6 a6VarF7 = w3Var.f();
            if (a6VarF7 != null) {
                a6VarF7.X(11);
                a6VarF7.o(null);
            }
        } else if (itemId == 11) {
            a6 a6VarF8 = w3Var.f();
            if (a6VarF8 != null) {
                a6VarF8.K();
            }
        } else if (itemId == 20) {
            a6 a6VarF9 = w3Var.f();
            if (a6VarF9 != null) {
                a6VarF9.S();
            }
        } else if (itemId == 22) {
            a6 a6VarF10 = w3Var.f();
            if (a6VarF10 != null) {
                a6VarF10.T();
            }
        } else if (itemId == 26) {
            a6 a6VarF11 = w3Var.f();
            if (a6VarF11 != null) {
                a6VarF11.V();
            }
        } else if (itemId == 28) {
            a6 a6VarF12 = w3Var.f();
            if (a6VarF12 != null) {
                a6VarF12.O();
            }
        } else if (itemId == 31) {
            a6 a6VarF13 = w3Var.f();
            if (a6VarF13 != null) {
                a6VarF13.Q();
            }
        } else if (itemId == 46) {
            a6 a6VarF14 = w3Var.f();
            if (a6VarF14 != null && (handOffURL = a6VarF14.c().f173775m2) != null) {
                ((mx2.i) bv4.n0.c(mx2.i.class)).F5(handOffURL);
            }
        } else if (itemId == 48) {
            a6 a6VarF15 = w3Var.f();
            if (a6VarF15 != null) {
                a6VarF15.H();
            }
        } else if (itemId == 50) {
            a6 a6VarF16 = w3Var.f();
            if (a6VarF16 != null) {
                a6VarF16.k();
            }
        } else if (itemId == 51) {
            a6 a6VarF17 = w3Var.f();
            if (a6VarF17 != null) {
                a6VarF17.F();
            }
        } else if (itemId == 57) {
            a6 a6VarF18 = w3Var.f();
            if (a6VarF18 != null) {
                a6VarF18.P();
            }
        } else if (itemId != 58) {
            switch (itemId) {
                case 35:
                    a6 a6VarF19 = w3Var.f();
                    if (a6VarF19 != null) {
                        a6VarF19.L();
                        break;
                    }
                    break;
                case 36:
                    a6 a6VarF20 = w3Var.f();
                    if (a6VarF20 != null) {
                        a6VarF20.I();
                        break;
                    }
                    break;
                case 37:
                    a6 a6VarF21 = w3Var.f();
                    if (a6VarF21 != null) {
                        a6VarF21.W();
                        break;
                    }
                    break;
                default:
                    com.tencent.mm.sdk.platformtools.m2.s(str, "custom menu item title: " + ((Object) menuItem.getTitle()) + ", ID: " + menuItem.getItemId(), null);
                    break;
            }
        } else {
            a6 a6VarF22 = w3Var.f();
            if (a6VarF22 != null) {
                a6VarF22.M(menuItem);
            }
        }
        String str2 = (String) ((LinkedHashMap) w3.L).get(Integer.valueOf(menuItem.getItemId()));
        if (str2 == null) {
            str2 = "";
        }
        Iterator it = ((ArrayList) w3Var.f176824h).iterator();
        while (true) {
            if (it.hasNext()) {
                for (yt.a aVar2 : ((yt.b) it.next()).f439239b) {
                    if (kotlin.jvm.internal.o.b(aVar2.f439224a, str2)) {
                        aVar = aVar2;
                    }
                }
            }
        }
        if (aVar != null && aVar.f439231h) {
            w3Var.f176822f = false;
            yt.n2 n2Var = w3Var.f176823g;
            if (n2Var != null) {
                ((el1.d) ((oh5.n) ((cl1.m) n2Var).f24635d).getValue()).f();
            }
        }
    }
}
