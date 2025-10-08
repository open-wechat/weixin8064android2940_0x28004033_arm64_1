package com.tencent.mm.plugin.finder.feed.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import org.chromium.base.BaseSwitches;
import wq4.bh1;
import wq4.df1;
import wq4.i35;
import wq4.s62;

@tw4.a(32)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0014B\u0007\u00a2\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016R$\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\b\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\f\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLiveVisitorWhiteListUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", BaseSwitches.V, "Loh5/f0;", "onClick", "s", "Landroid/view/View;", "getTitleGroup", "()Landroid/view/View;", "setTitleGroup", "(Landroid/view/View;)V", "titleGroup", "u", "getLiveModeGroup", "setLiveModeGroup", "liveModeGroup", "<init>", "()V", "com/tencent/mm/plugin/finder/feed/ui/yc", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderLiveVisitorWhiteListUI extends MMLiveFinderUI implements View.OnClickListener {
    public static final yc C = new yc(null);
    public boolean A;
    public String B;

    /* renamed from: s, reason: from kotlin metadata */
    public View titleGroup;

    /* renamed from: t */
    public TextView f103637t;

    /* renamed from: u, reason: from kotlin metadata */
    public View liveModeGroup;

    /* renamed from: v */
    public TextView f103639v;

    /* renamed from: w */
    public int f103640w;

    /* renamed from: x */
    public xc f103641x = xc.f104885d;

    /* renamed from: y */
    public boolean f103642y;

    /* renamed from: z */
    public boolean f103643z;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: O6 */
    public String getF103721u() {
        return "FinderLiveVisitorWhiteListUI";
    }

    public final void U6(int i16) {
        int i17 = this.f103640w;
        Pattern pattern = ah0.v.f3296a;
        a7(i16 | i17);
    }

    public final void V6() {
        TextView textView = this.f103637t;
        if (textView == null) {
            return;
        }
        boolean z16 = false;
        if (((ce2.t) d05.z.f207384a.a(this).a(ce2.t.class)).E) {
            ce2.t tVar = (ce2.t) d05.z.f207384a.a(this).a(ce2.t.class);
            if (tVar.C.getInteger(1) > 0 && tVar.C3() > 0) {
                z16 = true;
            }
        }
        textView.setEnabled(z16);
    }

    public final void W6(boolean z16) {
        d05.v vVarA;
        Class cls;
        if (z16) {
            vVarA = d05.z.f207384a.a(this);
            cls = ce2.z.class;
        } else {
            vVarA = d05.z.f207384a.a(this);
            cls = ce2.e0.class;
        }
        androidx.lifecycle.c1 c1VarA = vVarA.a(cls);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ce2.a aVar = (ce2.a) c1VarA;
        TextView textView = this.f103637t;
        if (textView == null) {
            return;
        }
        textView.setEnabled(aVar.f23178p.size() > 0 || aVar.f23179q.size() > 0 || aVar.f23180r.size() > 0);
    }

    public final void X6(xc mode, boolean z16) {
        kotlin.jvm.internal.o.g(mode, "mode");
        int iOrdinal = mode.ordinal();
        if (iOrdinal != 0) {
            d05.u uVar = d05.u.f207372a;
            if (iOrdinal == 1) {
                TextView textView = this.f103639v;
                if (textView != null) {
                    textView.setText(getString(R.string.e3i));
                }
                ((ce2.u) uVar.c(this).a(ce2.u.class)).getClass();
                String str = this.B;
                if (!(str == null || str.length() == 0)) {
                    if (!z16) {
                        ((ce2.e0) uVar.c(this).a(ce2.e0.class)).f23179q.clear();
                        LinkedList linkedList = ((ce2.e0) uVar.c(this).a(ce2.e0.class)).f23179q;
                        String str2 = this.B;
                        if (str2 == null) {
                            str2 = "";
                        }
                        linkedList.add(str2);
                        ((ce2.e0) uVar.c(this).a(ce2.e0.class)).f23182t.getList(2).clear();
                        LinkedList list = ((ce2.e0) uVar.c(this).a(ce2.e0.class)).f23182t.getList(2);
                        String str3 = this.B;
                        if (str3 == null) {
                            str3 = "";
                        }
                        list.add(str3);
                    }
                    ce2.e0 e0Var = (ce2.e0) uVar.c(this).a(ce2.e0.class);
                    String str4 = this.B;
                    e0Var.f23181s = str4 != null ? str4 : "";
                }
                ((ce2.e0) uVar.c(this).a(ce2.e0.class)).N3(true);
                ((ce2.t) uVar.c(this).a(ce2.t.class)).B3(false);
                ((ce2.z) uVar.c(this).a(ce2.z.class)).N3(false);
                ((ce2.e0) uVar.c(this).a(ce2.e0.class)).J3();
                W6(false);
            } else if (iOrdinal == 2) {
                TextView textView2 = this.f103639v;
                if (textView2 != null) {
                    textView2.setText(getString(R.string.e56));
                }
                d05.z zVar = d05.z.f207384a;
                ((ce2.u) zVar.a(this).a(ce2.u.class)).getClass();
                ((ce2.e0) zVar.a(this).a(ce2.e0.class)).N3(false);
                ((ce2.t) zVar.a(this).a(ce2.t.class)).B3(true);
                ((ce2.z) zVar.a(this).a(ce2.z.class)).N3(false);
                V6();
            } else if (iOrdinal == 3) {
                TextView textView3 = this.f103639v;
                if (textView3 != null) {
                    textView3.setText(getString(R.string.ea8));
                }
                ((ce2.u) uVar.c(this).a(ce2.u.class)).getClass();
                ((ce2.e0) uVar.c(this).a(ce2.e0.class)).N3(false);
                ((ce2.t) uVar.c(this).a(ce2.t.class)).B3(false);
                String str5 = this.B;
                if (!(str5 == null || str5.length() == 0)) {
                    if (!z16) {
                        ((ce2.z) uVar.c(this).a(ce2.z.class)).f23179q.clear();
                        LinkedList linkedList2 = ((ce2.z) uVar.c(this).a(ce2.z.class)).f23179q;
                        String str6 = this.B;
                        if (str6 == null) {
                            str6 = "";
                        }
                        linkedList2.add(str6);
                        ((ce2.z) uVar.c(this).a(ce2.z.class)).f23182t.getList(2).clear();
                        LinkedList list2 = ((ce2.z) uVar.c(this).a(ce2.z.class)).f23182t.getList(2);
                        String str7 = this.B;
                        if (str7 == null) {
                            str7 = "";
                        }
                        list2.add(str7);
                    }
                    ce2.z zVar2 = (ce2.z) uVar.c(this).a(ce2.z.class);
                    String str8 = this.B;
                    zVar2.f23181s = str8 != null ? str8 : "";
                }
                ((ce2.z) uVar.c(this).a(ce2.z.class)).N3(true);
                ((ce2.z) uVar.c(this).a(ce2.z.class)).J3();
                W6(true);
            } else if (iOrdinal == 4) {
                TextView textView4 = this.f103639v;
                if (textView4 != null) {
                    textView4.setText(Y6());
                }
                d05.z zVar3 = d05.z.f207384a;
                ((ce2.u) zVar3.a(this).a(ce2.u.class)).getClass();
                ((ce2.e0) zVar3.a(this).a(ce2.e0.class)).N3(false);
                ((ce2.t) zVar3.a(this).a(ce2.t.class)).B3(false);
                ((ce2.z) zVar3.a(this).a(ce2.z.class)).N3(false);
                TextView textView5 = this.f103637t;
                if (textView5 != null) {
                    textView5.setEnabled(true);
                }
            } else if (iOrdinal == 5) {
                TextView textView6 = this.f103639v;
                if (textView6 != null) {
                    textView6.setText(getContext().getString(R.string.nnv));
                }
                d05.z zVar4 = d05.z.f207384a;
                ((ce2.u) zVar4.a(this).a(ce2.u.class)).getClass();
                ((ce2.e0) zVar4.a(this).a(ce2.e0.class)).N3(false);
                ((ce2.t) zVar4.a(this).a(ce2.t.class)).B3(false);
                ((ce2.z) zVar4.a(this).a(ce2.z.class)).N3(false);
                TextView textView7 = this.f103637t;
                if (textView7 != null) {
                    textView7.setEnabled(false);
                }
            }
        } else {
            TextView textView8 = this.f103639v;
            if (textView8 != null) {
                textView8.setText(getString(R.string.eha));
            }
            d05.z zVar5 = d05.z.f207384a;
            ((ce2.u) zVar5.a(this).a(ce2.u.class)).getClass();
            ((ce2.e0) zVar5.a(this).a(ce2.e0.class)).N3(false);
            ((ce2.t) zVar5.a(this).a(ce2.t.class)).B3(false);
            ((ce2.z) zVar5.a(this).a(ce2.z.class)).N3(false);
            TextView textView9 = this.f103637t;
            if (textView9 != null) {
                textView9.setEnabled(true);
            }
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            yc2.h4 h4Var = yc2.h0.f433913i;
            yc2.p3 p3Var = yc2.p3.f434244e;
            h4Var.getClass();
            h4Var.A = p3Var;
        }
        if (!(mode == xc.f104889h)) {
            int i16 = this.f103640w;
            Pattern pattern = ah0.v.f3296a;
            a7(i16 & (-17));
            a7(this.f103640w & (-9));
            return;
        }
        a7(0);
        if (this.f103643z) {
            U6(16);
        }
        md2.j4 j4Var = md2.j4.f304079a;
        zd2.v0 v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
        if (j4Var.F(v0Var != null && v0Var.P4)) {
            U6(8);
        }
    }

    public final String Y6() {
        if (this.f103643z) {
            md2.j4 j4Var = md2.j4.f304079a;
            zd2.v0 v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
            boolean z16 = false;
            if (v0Var != null && v0Var.P4) {
                z16 = true;
            }
            if (j4Var.F(z16)) {
                String string = getString(R.string.lvv);
                kotlin.jvm.internal.o.d(string);
                return string;
            }
        }
        if (this.f103643z) {
            String string2 = getString(R.string.lvo);
            kotlin.jvm.internal.o.d(string2);
            return string2;
        }
        String string3 = getString(R.string.eh4);
        kotlin.jvm.internal.o.d(string3);
        return string3;
    }

    public final void Z6(boolean z16) {
        Class cls;
        i35 i35Var;
        StringBuilder sb6 = new StringBuilder("goBack isCancel:");
        sb6.append(z16);
        sb6.append(" chooseMode:");
        sb6.append(this.f103640w);
        sb6.append(", chooseWhiteList.size:");
        d05.u uVar = d05.u.f207372a;
        cls = ce2.e0.class;
        sb6.append(((ce2.e0) uVar.c(this).a(cls)).f23178p.size());
        sb6.append(", partician whiteList:");
        qd2.a aVar = qd2.a.f335566a;
        sb6.append(aVar.q(((ce2.e0) uVar.c(this).a(cls)).f23182t));
        sb6.append(", chargeInfo:");
        sb6.append(aVar.k(((ce2.t) uVar.c(this).a(ce2.t.class)).C));
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorWhiteListUI", sb6.toString(), null);
        if (z16) {
            setResult(0);
        } else {
            Intent intent = new Intent();
            xc xcVar = this.f103641x;
            if (xcVar == xc.f104887f) {
                ce2.t tVar = (ce2.t) uVar.c(this).a(ce2.t.class);
                i35 i35Var2 = (i35) tVar.C.getCustom(3);
                if (i35Var2 != null && i35Var2.getInteger(0) == 1) {
                    i35 i35Var3 = (i35) tVar.C.getCustom(3);
                    if (i35Var3 != null) {
                        i35Var3.set(2, 0);
                    }
                } else {
                    i35 i35Var4 = (i35) tVar.C.getCustom(3);
                    if ((i35Var4 != null && i35Var4.getInteger(0) == 2) && (i35Var = (i35) tVar.C.getCustom(3)) != null) {
                        i35Var.set(1, 0);
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveChargeWhiteListUIC", "after adjustLiveChargeInfo liveChargeInfo:" + aVar.k(tVar.C), null);
                intent.putExtra("KEY_PARAMS_VISIBILITY_MODE", 0);
                intent.putExtra("KEY_PARAMS_LIVE_CHARGE", ((ce2.t) uVar.c(this).a(ce2.t.class)).C.toByteArray());
                intent.putExtra("KEY_PARAMS_LIVE_CHARGE_VIP_FREE", ((ce2.t) uVar.c(this).a(ce2.t.class)).F);
                intent.putExtra("KEY_PARAMS_LIVE_CHARGE_FREE_FLAG", ((ce2.t) uVar.c(this).a(ce2.t.class)).G);
            } else {
                boolean z17 = xcVar == xc.f104888g;
                androidx.lifecycle.c1 c1VarA = uVar.c(this).a(z17 ? ce2.z.class : ce2.e0.class);
                kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                ce2.a aVar2 = (ce2.a) c1VarA;
                intent.putExtra("KEY_PARAMS_VISIBILITY_MODE", this.f103640w);
                intent.putExtra("KEY_PARAMS_IS_TEST_LIVE", z17);
                LinkedList linkedList = aVar2.f23178p;
                ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    arrayList.add(((df1) it.next()).toByteArray());
                }
                intent.putExtra("KEY_PARAMS_CHOOSE_WHITE_LIST", arrayList);
                intent.putStringArrayListExtra("KEY_PARAMS_CHOOSE_WHITE_LIST_ROOM", new ArrayList<>(aVar2.f23179q));
                intent.putStringArrayListExtra("KEY_PARAMS_CHOOSE_WHITE_LIST_USER", new ArrayList<>(aVar2.f23180r));
                intent.putExtra("KEY_PARAMS_LIVE_PART_WHITE_LIST", aVar2.f23182t.toByteArray());
            }
            setResult(-1, intent);
        }
        finish();
    }

    public final void a7(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorWhiteListUI", "chooseMode from:" + this.f103640w + " - to:" + i16, null);
        this.f103640w = i16;
    }

    public final void b7(xc value) {
        kotlin.jvm.internal.o.g(value, "value");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorWhiteListUI", "viewMode from:" + this.f103641x + " - to:" + value, null);
        this.f103641x = value;
    }

    public final void c7() {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this, 1, false);
        i1Var.f198461i = new bd(this);
        i1Var.f198469q = new cd(this);
        i1Var.u();
        Dialog dialog = i1Var.f198459g;
        kotlin.jvm.internal.o.f(dialog, "getDialog(...)");
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        com.tencent.mm.plugin.finder.view.q7.a(dialog, context);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b0k;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderLiveVisitorWhiteListUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.b5w) {
            Z6(true);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.g6h) {
            Z6(false);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.l0l) {
            c7();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveVisitorWhiteListUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        xc xcVar;
        int i16;
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        getContext().getWindow().addFlags(67108864);
        getContext().getWindow().clearFlags(67108864);
        getContext().getWindow().getDecorView().setSystemUiVisibility(1280);
        getContext().getWindow().addFlags(Integer.MIN_VALUE);
        getContext().getWindow().setStatusBarColor(0);
        getContext().getWindow().setNavigationBarColor(0);
        getContext().getWindow().setFormat(-3);
        getContext().getWindow().setSoftInputMode(51);
        getController().O0(com.tencent.mm.ui.oj.C());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorWhiteListUI", "[onCreate]", null);
        this.f103642y = getIntent().getBooleanExtra("KEY_PARAMS_IS_NOTICE_PAY_LIVE", false);
        this.f103643z = getIntent().getBooleanExtra("KEY_PARAMS_IS_SUPER_FANS_CLUB", false);
        this.A = getIntent().getBooleanExtra("KEY_PARAMS_WHITE_LIST_UNSELECT", false);
        String stringExtra = getIntent().getStringExtra("KEY_PARAMS_WHITE_LIST_CHATROOM_ID");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.B = stringExtra;
        View viewFindViewById = findViewById(R.id.oca);
        this.titleGroup = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.post(new zc(this));
        }
        TextView textView = (TextView) findViewById(R.id.b5w);
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        TextView textView2 = (TextView) findViewById(R.id.g6h);
        this.f103637t = textView2;
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
        View viewFindViewById2 = findViewById(R.id.l0l);
        this.liveModeGroup = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(this);
        }
        this.f103639v = (TextView) findViewById(R.id.l0p);
        d05.z zVar = d05.z.f207384a;
        ((ce2.u) zVar.a(this).a(ce2.u.class)).getClass();
        ce2.e0 e0Var = (ce2.e0) zVar.a(this).a(ce2.e0.class);
        e0Var.f23169d = (ViewGroup) e0Var.findViewById(R.id.kp8);
        View viewFindViewById3 = e0Var.findViewById(R.id.kp_);
        e0Var.f23170e = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(new ce2.b0(e0Var));
        }
        e0Var.f23171f = (TextView) e0Var.findViewById(R.id.kpc);
        View viewFindViewById4 = e0Var.findViewById(R.id.kpe);
        e0Var.f23172g = viewFindViewById4;
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnClickListener(new ce2.d0(e0Var));
        }
        e0Var.f23173h = e0Var.findViewById(R.id.kpd);
        e0Var.f23174i = e0Var.findViewById(R.id.kpg);
        e0Var.f23175m = (TextView) e0Var.findViewById(R.id.kph);
        TextView textView3 = (TextView) e0Var.findViewById(R.id.kpi);
        l62.c cVar = l62.c.f296145a;
        kotlin.jvm.internal.o.d(textView3);
        cVar.c(textView3);
        e0Var.f23176n = textView3;
        ce2.t tVar = (ce2.t) zVar.a(this).a(ce2.t.class);
        tVar.f23217e = (ViewGroup) tVar.findViewById(R.id.i7o);
        View viewFindViewById5 = tVar.findViewById(R.id.i8_);
        tVar.f23225p = viewFindViewById5;
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(new ce2.i(tVar));
        }
        TextView textView4 = (TextView) tVar.findViewById(R.id.i89);
        tVar.f23227r = textView4;
        if (textView4 != null) {
            j42.n.b(textView4, false);
        }
        tVar.f23226q = tVar.findViewById(R.id.i8a);
        View viewFindViewById6 = tVar.findViewById(R.id.i7e);
        tVar.f23228s = viewFindViewById6;
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(new ce2.j(tVar));
        }
        tVar.f23229t = (TextView) tVar.findViewById(R.id.i7i);
        View viewFindViewById7 = tVar.findViewById(R.id.i7h);
        int i17 = ((Boolean) ((oh5.n) tVar.f23216d).getValue()).booleanValue() ? 0 : 4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById7, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveChargeWhiteListUIC", "initLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById7.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById7, "com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveChargeWhiteListUIC", "initLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        tVar.f23230u = viewFindViewById7;
        View viewFindViewById8 = tVar.findViewById(R.id.i7l);
        tVar.f23231v = viewFindViewById8;
        if (viewFindViewById8 != null) {
            viewFindViewById8.setOnClickListener(new ce2.k(tVar));
        }
        tVar.f23232w = (TextView) tVar.findViewById(R.id.i7n);
        View viewFindViewById9 = tVar.findViewById(R.id.i7s);
        tVar.f23218f = viewFindViewById9;
        if (viewFindViewById9 != null) {
            viewFindViewById9.setOnClickListener(new ce2.l(tVar));
        }
        tVar.f23219g = (TextView) tVar.findViewById(R.id.i7v);
        View viewFindViewById10 = tVar.findViewById(R.id.i7x);
        tVar.f23220h = viewFindViewById10;
        if (viewFindViewById10 != null) {
            viewFindViewById10.setOnClickListener(new ce2.m(tVar));
        }
        tVar.f23221i = tVar.findViewById(R.id.i7w);
        tVar.f23222m = (TextView) tVar.findViewById(R.id.i8e);
        tVar.f23223n = tVar.findViewById(R.id.i7q);
        TextView textView5 = (TextView) tVar.findViewById(R.id.i7z);
        kotlin.jvm.internal.o.d(textView5);
        cVar.c(textView5);
        tVar.f23224o = textView5;
        boolean booleanExtra = tVar.getIntent().getBooleanExtra("KEY_PARAMS_IS_SUPER_FANS_CLUB", false);
        tVar.f23233x = (MMSwitchBtn) tVar.findViewById(R.id.igv);
        TextView textView6 = (TextView) tVar.findViewById(R.id.igu);
        md2.j4 j4Var = md2.j4.f304079a;
        md2.k4 k4Var = md2.k4.f304092a;
        qb2.nc ncVar = qb2.nc.f334681a;
        zd2.x0 x0Var = (zd2.x0) ncVar.i(zd2.x0.class);
        textView6.setText((j4Var.F(k4Var.T1(x0Var != null ? x0Var.f444318r : null)) && booleanExtra) ? tVar.getString(R.string.lvu) : booleanExtra ? tVar.getString(R.string.lvd) : tVar.getString(R.string.egy));
        View viewFindViewById11 = tVar.findViewById(R.id.igw);
        zd2.x0 x0Var2 = (zd2.x0) ncVar.i(zd2.x0.class);
        int i18 = (j4Var.F(k4Var.T1(x0Var2 != null ? x0Var2.f444318r : null)) || booleanExtra) ? 0 : 8;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(i18));
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById11, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveChargeWhiteListUIC", "initLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById11.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById11, "com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveChargeWhiteListUIC", "initLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        tVar.f23234y = viewFindViewById11;
        ce2.z zVar2 = (ce2.z) zVar.a(this).a(ce2.z.class);
        zVar2.f23169d = (ViewGroup) zVar2.findViewById(R.id.lsn);
        View viewFindViewById12 = zVar2.findViewById(R.id.lsd);
        zVar2.f23170e = viewFindViewById12;
        if (viewFindViewById12 != null) {
            viewFindViewById12.setOnClickListener(new ce2.w(zVar2));
        }
        zVar2.f23171f = (TextView) zVar2.findViewById(R.id.lsl);
        View viewFindViewById13 = zVar2.findViewById(R.id.lsp);
        zVar2.f23172g = viewFindViewById13;
        if (viewFindViewById13 != null) {
            viewFindViewById13.setOnClickListener(new ce2.y(zVar2));
        }
        zVar2.f23173h = zVar2.findViewById(R.id.lso);
        zVar2.f23174i = zVar2.findViewById(R.id.lsg);
        zVar2.f23175m = (TextView) zVar2.findViewById(R.id.lsh);
        TextView textView7 = (TextView) zVar2.findViewById(R.id.lsi);
        kotlin.jvm.internal.o.d(textView7);
        cVar.c(textView7);
        zVar2.f23176n = textView7;
        ((ce2.u) zVar.a(this).a(ce2.u.class)).getClass();
        ((ce2.z) zVar.a(this).a(ce2.z.class)).F3();
        ((ce2.e0) zVar.a(this).a(ce2.e0.class)).F3();
        ce2.t tVar2 = (ce2.t) zVar.a(this).a(ce2.t.class);
        byte[] byteArrayExtra = tVar2.getIntent().getByteArrayExtra("KEY_PARAMS_LIVE_CHARGE");
        if (byteArrayExtra != null) {
            bh1 bh1Var = new bh1();
            bh1Var.parseFrom(byteArrayExtra);
            tVar2.C = bh1Var;
        }
        if (((s62) tVar2.C.getCustom(2)) == null) {
            tVar2.C.set(2, new s62());
        }
        if (((i35) tVar2.C.getCustom(3)) == null) {
            tVar2.C.set(3, new i35());
        }
        i35 i35Var = (i35) tVar2.C.getCustom(3);
        if (i35Var != null) {
            if (i35Var.getInteger(0) == 0) {
                i16 = 1;
                i35Var.set(0, 1);
            } else {
                i16 = 1;
            }
            if (i35Var.getInteger(i16) == 0) {
                i35Var.set(i16, 180);
            }
            if (i35Var.getInteger(2) == 0) {
                i35Var.set(2, 180);
            }
        }
        Serializable serializableExtra = tVar2.getIntent().getSerializableExtra("KEY_PARAMS_WHITE_LIST");
        List list = serializableExtra instanceof List ? (List) serializableExtra : null;
        if (list != null) {
            k4Var.G2(list, tVar2.B);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveChargeWhiteListUIC", "live_charge_step1 initLogic liveChargeInfo:" + qd2.a.f335566a.k(tVar2.C), null);
        a7(getIntent().getIntExtra("KEY_PARAMS_VISIBILITY_MODE", 0));
        if (this.A) {
            xcVar = xc.f104890i;
        } else if (getIntent().getByteArrayExtra("KEY_PARAMS_LIVE_CHARGE") != null) {
            xcVar = xc.f104887f;
        } else if (getIntent().getBooleanExtra("KEY_PARAMS_IS_TEST_LIVE", false)) {
            xcVar = xc.f104888g;
        } else {
            int i19 = this.f103640w;
            xcVar = ah0.v.y(i19, 2) || ah0.v.y(i19, 4) || ah0.v.y(i19, 1) ? xc.f104886e : (ah0.v.y(this.f103640w, 8) || ah0.v.y(this.f103640w, 16)) ? xc.f104889h : xc.f104885d;
        }
        b7(xcVar);
        X6(this.f103641x, true);
        boolean booleanExtra2 = getIntent().getBooleanExtra("KEY_PARAMS_FIRST_ENTER_WHITE_LIST", false);
        if (booleanExtra2 && !this.f103642y) {
            getBodyView().post(new ad(this));
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorWhiteListUI", "initLogic chooseMode:" + this.f103640w + ",viewMode:" + this.f103641x + ",firstEnterWhiteList:" + booleanExtra2 + '!', null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onSwipeBack() {
        super.onSwipeBack();
        Z6(true);
    }

    public final void setLiveModeGroup(View view) {
        this.liveModeGroup = view;
    }

    public final void setTitleGroup(View view) {
        this.titleGroup = view;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(ce2.u.class);
        set.add(ce2.e0.class);
        set.add(ce2.t.class);
        set.add(ce2.z.class);
    }
}
