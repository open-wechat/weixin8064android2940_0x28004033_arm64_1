package p01;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.NeedVerifyQQEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.address.ui.WalletAddAddressUI;
import com.tencent.mm.plugin.address.ui.WalletSelectAddrUI;
import com.tencent.mm.plugin.address.ui.s2;
import com.tencent.mm.plugin.address.ui.t2;
import com.tencent.mm.plugin.address.ui.u2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.g0;
import dl.nk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import m01.l;
import nt0.n8;
import o01.f0;
import o01.n;
import o01.o;
import o01.p;
import tw4.e1;

/* loaded from: classes10.dex */
public class c implements u0 {

    /* renamed from: d */
    public Context f323558d;

    /* renamed from: e */
    public a f323559e;

    /* renamed from: f */
    public final HashSet f323560f = new HashSet();

    /* renamed from: g */
    public final HashSet f323561g = new HashSet();

    /* renamed from: h */
    public Dialog f323562h = null;

    /* renamed from: i */
    public final Set f323563i = new HashSet();

    public c(Context context, a aVar) {
        this.f323559e = null;
        this.f323558d = context;
        this.f323559e = aVar;
    }

    public void a(int i16) {
        ((HashSet) this.f323563i).add(Integer.valueOf(i16));
        n8.e().a(i16, this);
    }

    public void b(n1 n1Var, boolean z16) {
        Dialog dialog;
        this.f323561g.add(n1Var);
        if (z16 && ((dialog = this.f323562h) == null || (dialog != null && !dialog.isShowing()))) {
            Dialog dialog2 = this.f323562h;
            if (dialog2 != null) {
                dialog2.dismiss();
            }
            this.f323562h = e1.P(this.f323558d, "", "", true, true, new b(this));
        }
        n8.e().g(n1Var);
    }

    public void c(int i16) {
        n8.e().s(i16, this);
        Set set = this.f323563i;
        ((HashSet) set).remove(Integer.valueOf(i16));
        if (((HashSet) set).isEmpty()) {
            Dialog dialog = this.f323562h;
            if (dialog != null) {
                dialog.dismiss();
                this.f323562h = null;
            }
            HashSet hashSet = this.f323560f;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                n8.e().d((n1) it.next());
            }
            HashSet hashSet2 = this.f323561g;
            Iterator it5 = hashSet2.iterator();
            while (it5.hasNext()) {
                n8.e().d((n1) it5.next());
            }
            hashSet.clear();
            hashSet2.clear();
            this.f323559e = null;
            this.f323558d = null;
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws ClassNotFoundException {
        boolean z16;
        a aVar;
        Dialog dialog;
        HashSet hashSet = this.f323561g;
        boolean zContains = hashSet.contains(n1Var);
        HashSet hashSet2 = this.f323560f;
        boolean z17 = false;
        if (zContains) {
            hashSet.remove(n1Var);
        } else {
            if (!hashSet2.contains(n1Var)) {
                z16 = false;
                if (hashSet.isEmpty() && hashSet2.isEmpty() && (dialog = this.f323562h) != null) {
                    dialog.dismiss();
                    this.f323562h = null;
                }
                if (z16 || (aVar = this.f323559e) == null) {
                }
                WalletSelectAddrUI walletSelectAddrUI = (WalletSelectAddrUI) aVar;
                walletSelectAddrUI.f70126n.onSceneEnd(i16, i17, str, n1Var);
                if (i16 != 0 || i17 != 0) {
                    if (n1Var.getType() == 419 && i17 == -3103) {
                        e1.J(walletSelectAddrUI, true, str, "", walletSelectAddrUI.getString(R.string.dv), walletSelectAddrUI.getString(R.string.sg), new t2(walletSelectAddrUI), new u2(walletSelectAddrUI));
                        return;
                    }
                    return;
                }
                if (n1Var.getType() == 417) {
                    if (((o) n1Var).f315834f) {
                        View viewFindViewById = walletSelectAddrUI.getContentView().findViewById(R.id.me);
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        Collections.reverse(arrayList);
                        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/address/ui/WalletSelectAddrUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/address/ui/WalletSelectAddrUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        walletSelectAddrUI.M6();
                        if (walletSelectAddrUI.f70131s && ((LinkedList) walletSelectAddrUI.f70120e).size() == 0) {
                            Intent intent = new Intent();
                            intent.setClass(walletSelectAddrUI, WalletAddAddressUI.class);
                            walletSelectAddrUI.startActivityForResult(intent, 1);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (n1Var.getType() == 416) {
                    l.aa();
                    q01.b bVarA = l.fa().a(((p) n1Var).f315837f);
                    if (bVarA != null) {
                        l.aa();
                        f0 f0VarFa = l.fa();
                        if (f0VarFa.f315816a == null) {
                            f0VarFa.f315816a = new q01.a();
                        }
                        int i18 = 0;
                        while (true) {
                            if (i18 >= f0VarFa.f315816a.f332027d.size()) {
                                break;
                            }
                            if (((q01.b) f0VarFa.f315816a.f332027d.get(i18)).f332028d == bVarA.f332028d) {
                                f0VarFa.f315816a.f332027d.remove(i18);
                                z17 = true;
                                break;
                            }
                            i18++;
                        }
                        m2.j("MicroMsg.WalletSelectAddrUI", "delte addr " + z17, null);
                    }
                    walletSelectAddrUI.M6();
                    return;
                }
                if (n1Var.getType() == 419) {
                    q01.b bVar = walletSelectAddrUI.f70123h;
                    if (bVar != null) {
                        walletSelectAddrUI.setResult(-1, r01.a.a(bVar));
                        m2.j("MicroMsg.WalletSelectAddrUI", "[setResult] OK, address selected", null);
                        walletSelectAddrUI.finish();
                        return;
                    }
                    return;
                }
                if (n1Var.getType() == 582) {
                    String string = walletSelectAddrUI.getString(R.string.g2);
                    int i19 = ((n) n1Var).f315829d;
                    if (i19 == 0) {
                        n8.b().q().w(196657, Boolean.TRUE);
                        walletSelectAddrUI.f70128p.setVisibility(8);
                        walletSelectAddrUI.M6();
                        View contentView = walletSelectAddrUI.getContentView();
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(0);
                        Collections.reverse(arrayList2);
                        ie0.a.d(contentView, arrayList2.toArray(), "com/tencent/mm/plugin/address/ui/WalletSelectAddrUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        contentView.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(contentView, "com/tencent/mm/plugin/address/ui/WalletSelectAddrUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        String string2 = walletSelectAddrUI.getString(R.string.g4);
                        g0 g0Var = walletSelectAddrUI.f70136x;
                        if (g0Var != null) {
                            g0Var.dismiss();
                        }
                        walletSelectAddrUI.f70136x = e1.F(walletSelectAddrUI, string2, null, true, null);
                        return;
                    }
                    if (i19 == 1 || i19 == 2) {
                        n8.b().q().w(196657, Boolean.TRUE);
                        walletSelectAddrUI.f70128p.setVisibility(8);
                        String string3 = walletSelectAddrUI.getString(R.string.g3);
                        g0 g0Var2 = walletSelectAddrUI.f70136x;
                        if (g0Var2 != null) {
                            g0Var2.dismiss();
                        }
                        walletSelectAddrUI.f70136x = e1.F(walletSelectAddrUI, string3, null, true, null);
                        return;
                    }
                    if (i19 != 3) {
                        g0 g0Var3 = walletSelectAddrUI.f70136x;
                        if (g0Var3 != null) {
                            g0Var3.dismiss();
                        }
                        walletSelectAddrUI.f70136x = e1.F(walletSelectAddrUI, string, null, true, null);
                        return;
                    }
                    NeedVerifyQQEvent needVerifyQQEvent = new NeedVerifyQQEvent();
                    nk nkVar = needVerifyQQEvent.f51862g;
                    nkVar.f213674a = walletSelectAddrUI;
                    nkVar.f213675b = new s2(walletSelectAddrUI, needVerifyQQEvent);
                    needVerifyQQEvent.b(Looper.myLooper());
                    return;
                }
                return;
            }
            hashSet2.remove(n1Var);
        }
        z16 = true;
        if (hashSet.isEmpty()) {
            dialog.dismiss();
            this.f323562h = null;
        }
        if (z16) {
        }
    }
}
