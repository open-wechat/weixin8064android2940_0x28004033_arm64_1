package nd2;

import android.view.MenuItem;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import tw4.t4;
import wq4.sq1;
import wq4.th1;
import zd2.d4;

/* loaded from: classes3.dex */
public final class w0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f310248d;

    public w0(x0 x0Var) {
        this.f310248d = x0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        sq1 sq1VarD3;
        th1 th1Var;
        FinderContact finderContact;
        List<xd2.p> list;
        b1 b1VarA;
        b1 b1VarA2;
        List<xd2.p> list2;
        b1 b1VarA3;
        b1 b1VarA4;
        b1 b1VarA5 = null;
        if (menuItem.getItemId() == 1) {
            x0 x0Var = this.f310248d;
            LinkedList linkedList = x0Var.f310254c;
            linkedList.clear();
            h3 h3Var = h3.f310165d;
            b1 b1VarA6 = x0Var.a(h3Var, 1);
            if (b1VarA6 != null) {
                b1VarA6.f310118c = "1";
            } else {
                b1VarA6 = null;
            }
            linkedList.offerLast(b1VarA6);
            b1 b1VarA7 = x0Var.a(h3Var, 5);
            if (b1VarA7 != null) {
                b1VarA7.f310119d = 4000L;
                b1VarA7.f310118c = "1";
                b1VarA5 = b1VarA7;
            }
            linkedList.offerLast(b1VarA5);
            e1.f310141a.a(linkedList, false);
            return;
        }
        if (menuItem.getItemId() == 2) {
            x0 x0Var2 = this.f310248d;
            LinkedList linkedList2 = x0Var2.f310254c;
            linkedList2.clear();
            b1 b1VarA8 = x0Var2.a(h3.f310175q, 5);
            if (b1VarA8 != null) {
                b1VarA8.f310119d = 150L;
            } else {
                b1VarA8 = null;
            }
            linkedList2.offerLast(b1VarA8);
            b1 b1VarA9 = x0Var2.a(h3.f310173o, 1);
            if (b1VarA9 != null) {
                b1VarA9.f310119d = 250L;
            } else {
                b1VarA9 = null;
            }
            linkedList2.offerLast(b1VarA9);
            for (int i17 = 0; i17 < 20; i17++) {
                b1 b1VarA10 = x0Var2.a(h3.f310165d, 1);
                if (b1VarA10 != null) {
                    b1VarA10.f310119d = i17 * 100;
                    b1VarA10.f310118c = "1";
                } else {
                    b1VarA10 = null;
                }
                linkedList2.offerLast(b1VarA10);
            }
            e1.f310141a.a(linkedList2, false);
            return;
        }
        if (menuItem.getItemId() == 3) {
            x0 x0Var3 = this.f310248d;
            LinkedList linkedList3 = x0Var3.f310254c;
            linkedList3.clear();
            linkedList3.offerLast(x0Var3.a(h3.f310171m, 1));
            b1 b1VarA11 = x0Var3.a(h3.f310170i, 1);
            if (b1VarA11 != null) {
                b1VarA11.f310119d = 1000L;
                b1VarA11.f310121f = true;
                b1VarA11.f310120e = nt0.w1.m();
                b1VarA5 = b1VarA11;
            }
            linkedList3.offerLast(b1VarA5);
            e1.f310141a.a(linkedList3, false);
            return;
        }
        if (menuItem.getItemId() == 4) {
            LinkedList linkedList4 = this.f310248d.f310254c;
            linkedList4.clear();
            tb2.e eVar = tb2.e.f363001m;
            if (eVar != null && (list2 = ((d4) eVar.a(d4.class)).f443714w) != null) {
                for (xd2.p pVar : list2) {
                    HashMap map = e1.f310144d;
                    a1 a1Var = (a1) map.get(h3.f310165d);
                    if (a1Var != null) {
                        b1VarA3 = a1.a(a1Var, 0, 1, null);
                        b1VarA3.c(pVar.f422721c);
                    } else {
                        b1VarA3 = null;
                    }
                    linkedList4.offerLast(b1VarA3);
                    a1 a1Var2 = (a1) map.get(h3.f310172n);
                    if (a1Var2 != null) {
                        b1VarA4 = a1.a(a1Var2, 0, 1, null);
                        b1VarA4.f310119d = 1500L;
                        b1VarA4.c(pVar.f422721c);
                    } else {
                        b1VarA4 = null;
                    }
                    linkedList4.offerLast(b1VarA4);
                }
            }
            e1.f310141a.a(linkedList4, false);
            return;
        }
        if (menuItem.getItemId() == 5) {
            x0 x0Var4 = this.f310248d;
            LinkedList linkedList5 = x0Var4.f310254c;
            linkedList5.clear();
            h3 h3Var2 = h3.f310170i;
            b1 b1VarA12 = x0Var4.a(h3Var2, 1);
            if (b1VarA12 != null) {
                b1VarA12.f310118c = "1";
            } else {
                b1VarA12 = null;
            }
            linkedList5.offerLast(b1VarA12);
            b1 b1VarA13 = x0Var4.a(h3Var2, 1);
            if (b1VarA13 != null) {
                b1VarA13.f310118c = "1";
                b1VarA13.f310119d = 6000L;
                b1VarA5 = b1VarA13;
            }
            linkedList5.offerLast(b1VarA5);
            e1.f310141a.a(linkedList5, false);
            return;
        }
        if (menuItem.getItemId() == 6) {
            x0 x0Var5 = this.f310248d;
            LinkedList linkedList6 = x0Var5.f310254c;
            linkedList6.clear();
            String string = UUID.randomUUID().toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            h3 h3Var3 = h3.f310165d;
            b1 b1VarA14 = x0Var5.a(h3Var3, 1);
            if (b1VarA14 != null) {
                b1VarA14.f310118c = string;
            } else {
                b1VarA14 = null;
            }
            linkedList6.offerLast(b1VarA14);
            b1 b1VarA15 = x0Var5.a(h3Var3, 1);
            if (b1VarA15 != null) {
                b1VarA15.f310118c = string;
                b1VarA5 = b1VarA15;
            }
            linkedList6.offerLast(b1VarA5);
            e1.f310141a.a(linkedList6, true);
            return;
        }
        if (menuItem.getItemId() == 7) {
            x0 x0Var6 = this.f310248d;
            LinkedList linkedList7 = x0Var6.f310254c;
            linkedList7.clear();
            String string2 = UUID.randomUUID().toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            h3 h3Var4 = h3.f310165d;
            b1 b1VarA16 = x0Var6.a(h3Var4, 1);
            if (b1VarA16 != null) {
                b1VarA16.f310118c = string2;
                b1VarA16.b(string2);
            } else {
                b1VarA16 = null;
            }
            linkedList7.offerLast(b1VarA16);
            b1 b1VarA17 = x0Var6.a(h3Var4, 1);
            if (b1VarA17 != null) {
                b1VarA17.f310118c = string2;
                b1VarA17.b(string2);
            } else {
                b1VarA17 = null;
            }
            linkedList7.offerLast(b1VarA17);
            b1 b1VarA18 = x0Var6.a(h3Var4, 1);
            if (b1VarA18 != null) {
                b1VarA18.f310118c = string2;
                b1VarA18.b("");
            } else {
                b1VarA18 = null;
            }
            linkedList7.offerLast(b1VarA18);
            e1 e1Var = e1.f310141a;
            e1Var.a(linkedList7, false);
            linkedList7.clear();
            String string3 = UUID.randomUUID().toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            h3 h3Var5 = h3.f310167f;
            b1 b1VarA19 = x0Var6.a(h3Var5, 1);
            if (b1VarA19 != null) {
                b1VarA19.f310118c = string3;
                b1VarA19.b(string3);
            } else {
                b1VarA19 = null;
            }
            linkedList7.offerLast(b1VarA19);
            b1 b1VarA20 = x0Var6.a(h3Var5, 1);
            if (b1VarA20 != null) {
                b1VarA20.f310118c = string3;
                b1VarA20.b(string3);
            } else {
                b1VarA20 = null;
            }
            linkedList7.offerLast(b1VarA20);
            b1 b1VarA21 = x0Var6.a(h3Var5, 1);
            if (b1VarA21 != null) {
                b1VarA21.f310118c = string3;
                b1VarA21.b("");
                b1VarA5 = b1VarA21;
            }
            linkedList7.offerLast(b1VarA5);
            e1Var.a(linkedList7, true);
            return;
        }
        if (menuItem.getItemId() == 8) {
            x0 x0Var7 = this.f310248d;
            LinkedList linkedList8 = x0Var7.f310254c;
            linkedList8.clear();
            h3 h3Var6 = h3.f310165d;
            linkedList8.offerLast(x0Var7.a(h3Var6, 1));
            linkedList8.offerLast(x0Var7.a(h3Var6, 1));
            h3 h3Var7 = h3.f310167f;
            b1 b1VarA22 = x0Var7.a(h3Var7, 1);
            if (b1VarA22 != null) {
                b1VarA22.f310119d = 3900L;
            } else {
                b1VarA22 = null;
            }
            linkedList8.offerLast(b1VarA22);
            b1 b1VarA23 = x0Var7.a(h3Var7, 1);
            if (b1VarA23 != null) {
                b1VarA23.f310119d = 3900L;
            } else {
                b1VarA23 = null;
            }
            linkedList8.offerLast(b1VarA23);
            b1 b1VarA24 = x0Var7.a(h3Var6, 1);
            if (b1VarA24 != null) {
                b1VarA24.f310119d = 7900L;
            } else {
                b1VarA24 = null;
            }
            linkedList8.offerLast(b1VarA24);
            b1 b1VarA25 = x0Var7.a(h3Var6, 1);
            if (b1VarA25 != null) {
                b1VarA25.f310119d = 7900L;
            } else {
                b1VarA25 = null;
            }
            linkedList8.offerLast(b1VarA25);
            b1 b1VarA26 = x0Var7.a(h3.f310175q, 1);
            if (b1VarA26 != null) {
                b1VarA26.f310119d = 1000L;
            } else {
                b1VarA26 = null;
            }
            linkedList8.offerLast(b1VarA26);
            b1 b1VarA27 = x0Var7.a(h3.f310170i, 1);
            if (b1VarA27 != null) {
                b1VarA27.f310119d = 7000L;
                b1VarA5 = b1VarA27;
            }
            linkedList8.offerLast(b1VarA5);
            e1.f310141a.a(linkedList8, false);
            return;
        }
        if (menuItem.getItemId() == 9) {
            x0 x0Var8 = this.f310248d;
            LinkedList linkedList9 = x0Var8.f310254c;
            linkedList9.clear();
            String string4 = UUID.randomUUID().toString();
            kotlin.jvm.internal.o.f(string4, "toString(...)");
            h3 h3Var8 = h3.f310165d;
            b1 b1VarA28 = x0Var8.a(h3Var8, 1);
            if (b1VarA28 != null) {
                b1VarA28.f310118c = string4;
            } else {
                b1VarA28 = null;
            }
            linkedList9.offerLast(b1VarA28);
            b1 b1VarA29 = x0Var8.a(h3Var8, 10);
            if (b1VarA29 != null) {
                b1VarA29.f310118c = string4;
                b1VarA29.f310119d = 1000L;
            } else {
                b1VarA29 = null;
            }
            linkedList9.offerLast(b1VarA29);
            b1 b1VarA30 = x0Var8.a(h3.f310170i, 1);
            if (b1VarA30 != null) {
                b1VarA30.f310119d = 1001L;
                b1VarA5 = b1VarA30;
            }
            linkedList9.offerLast(b1VarA5);
            e1.f310141a.a(linkedList9, false);
            return;
        }
        if (menuItem.getItemId() != 10) {
            if (menuItem.getItemId() == 11) {
                LinkedList linkedList10 = this.f310248d.f310254c;
                linkedList10.clear();
                tb2.e eVar2 = tb2.e.f363001m;
                if (eVar2 != null && (sq1VarD3 = ((ae2.g) eVar2.a(ae2.g.class)).D3()) != null && (th1Var = sq1VarD3.f410097i) != null && (finderContact = (FinderContact) th1Var.getCustom(0)) != null) {
                    a1 a1Var3 = (a1) e1.f310144d.get(h3.f310176r);
                    if (a1Var3 != null) {
                        b1VarA5 = a1.a(a1Var3, 0, 1, null);
                        b1VarA5.c(finderContact.getUsername());
                    }
                    linkedList10.offerLast(b1VarA5);
                }
                e1.f310141a.a(linkedList10, false);
                return;
            }
            return;
        }
        x0 x0Var9 = this.f310248d;
        x0Var9.f310254c.clear();
        tb2.e eVar3 = tb2.e.f363001m;
        if (eVar3 != null && (list = ((d4) eVar3.a(d4.class)).f443706s) != null) {
            synchronized (list) {
                for (xd2.p pVar2 : list) {
                    LinkedList linkedList11 = x0Var9.f310254c;
                    HashMap map2 = e1.f310144d;
                    a1 a1Var4 = (a1) map2.get(h3.f310165d);
                    if (a1Var4 != null) {
                        b1VarA = a1.a(a1Var4, 0, 1, null);
                        b1VarA.c(pVar2.f422721c);
                        String str = pVar2.f422722d;
                        if (str == null) {
                            str = "";
                        }
                        b1VarA.f310120e = str;
                    } else {
                        b1VarA = null;
                    }
                    linkedList11.offerLast(b1VarA);
                    LinkedList linkedList12 = x0Var9.f310254c;
                    a1 a1Var5 = (a1) map2.get(h3.f310172n);
                    if (a1Var5 != null) {
                        b1VarA2 = a1.a(a1Var5, 0, 1, null);
                        b1VarA2.f310119d = 1500L;
                        b1VarA2.c(pVar2.f422721c);
                        String str2 = pVar2.f422722d;
                        if (str2 == null) {
                            str2 = "";
                        }
                        b1VarA2.f310120e = str2;
                    } else {
                        b1VarA2 = null;
                    }
                    linkedList12.offerLast(b1VarA2);
                }
            }
        }
        e1.f310141a.a(x0Var9.f310254c, false);
    }
}
