package com.tencent.mm.plugin.wallet.wecoin.ui;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import b32.g;
import b32.h;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.view.WcPayMoneyLoadingView;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.wallet_core.ui.r1;
import df4.q;
import df4.s;
import dz0.j5;
import dz0.w6;
import ef4.a2;
import ef4.b2;
import ef4.e2;
import ef4.g2;
import ef4.h2;
import ef4.i2;
import ef4.y1;
import ef4.z1;
import g32.s0;
import ie0.a;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Objects;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.kc;
import pp2.f5;
import qp2.j;
import rg0.j1;
import s00.x0;
import wq4.j7;
import wq4.j75;
import wq4.kw0;
import wq4.q12;
import wq4.uq5;
import y42.l0;
import y42.t2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-wxpay_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public class WeCoinIncomeDetailView extends MMActivity {
    public static final /* synthetic */ int F = 0;
    public View A;
    public TextView B;
    public View C;
    public TextView D;
    public j7 E;

    /* renamed from: e, reason: collision with root package name */
    public View f169148e;

    /* renamed from: f, reason: collision with root package name */
    public View f169149f;

    /* renamed from: g, reason: collision with root package name */
    public View f169150g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f169151h;

    /* renamed from: i, reason: collision with root package name */
    public View f169152i;

    /* renamed from: m, reason: collision with root package name */
    public View f169153m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f169154n;

    /* renamed from: o, reason: collision with root package name */
    public WcPayMoneyLoadingView f169155o;

    /* renamed from: p, reason: collision with root package name */
    public ProgressBar f169156p;

    /* renamed from: q, reason: collision with root package name */
    public LinearLayout f169157q;

    /* renamed from: r, reason: collision with root package name */
    public Button f169158r;

    /* renamed from: s, reason: collision with root package name */
    public Button f169159s;

    /* renamed from: t, reason: collision with root package name */
    public s f169160t;

    /* renamed from: u, reason: collision with root package name */
    public r3 f169161u;

    /* renamed from: v, reason: collision with root package name */
    public View f169162v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f169163w;

    /* renamed from: x, reason: collision with root package name */
    public View f169164x;

    /* renamed from: y, reason: collision with root package name */
    public LinearLayout f169165y;

    /* renamed from: z, reason: collision with root package name */
    public int f169166z;

    public static final void K6(WeCoinIncomeDetailView weCoinIncomeDetailView, long j16, View view, TextView textView) throws Resources.NotFoundException {
        weCoinIncomeDetailView.getClass();
        String strO = r1.o(r1.i(v.t(j16), "100", 2, RoundingMode.HALF_UP).doubleValue());
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "showPendingBalance", "(JLandroid/view/View;Landroid/widget/TextView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "showPendingBalance", "(JLandroid/view/View;Landroid/widget/TextView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (textView != null) {
            textView.setText(weCoinIncomeDetailView.getResources().getString(R.string.kf_, strO));
        }
        if (view != null) {
            view.setOnClickListener(new g2(weCoinIncomeDetailView));
        }
    }

    public static final void L6(WeCoinIncomeDetailView weCoinIncomeDetailView) {
        s sVar = weCoinIncomeDetailView.f169160t;
        if (sVar == null) {
            o.o("mViewModel");
            throw null;
        }
        j75 j75Var = (j75) sVar.f211051h.getValue();
        s sVar2 = weCoinIncomeDetailView.f169160t;
        if (sVar2 == null) {
            o.o("mViewModel");
            throw null;
        }
        Long l16 = (Long) sVar2.f211049f.getValue();
        if (l16 == null) {
            l16 = 0L;
        }
        long jLongValue = l16.longValue();
        StringBuilder sb6 = new StringBuilder("updateClickButtonEvent balance:");
        sb6.append(jLongValue);
        sb6.append(", mViewModel.useNewStyle:");
        s sVar3 = weCoinIncomeDetailView.f169160t;
        if (sVar3 == null) {
            o.o("mViewModel");
            throw null;
        }
        sb6.append(sVar3.f211056p);
        m2.j("MicroMsg.WeCoinIncomeDetailView", sb6.toString(), null);
        s sVar4 = weCoinIncomeDetailView.f169160t;
        if (sVar4 == null) {
            o.o("mViewModel");
            throw null;
        }
        if (sVar4.f211056p) {
            Button button = weCoinIncomeDetailView.f169159s;
            if (button == null) {
                o.o("mCloseBtn");
                throw null;
            }
            button.setVisibility(8);
            if (jLongValue > 0) {
                Button button2 = weCoinIncomeDetailView.f169158r;
                if (button2 == null) {
                    o.o("mFetchBtn");
                    throw null;
                }
                button2.setVisibility(0);
            } else {
                Button button3 = weCoinIncomeDetailView.f169158r;
                if (button3 == null) {
                    o.o("mFetchBtn");
                    throw null;
                }
                button3.setVisibility(8);
            }
        } else if (jLongValue == 0 && sVar4.f211062v) {
            Button button4 = weCoinIncomeDetailView.f169159s;
            if (button4 == null) {
                o.o("mCloseBtn");
                throw null;
            }
            button4.setVisibility(0);
            Button button5 = weCoinIncomeDetailView.f169158r;
            if (button5 == null) {
                o.o("mFetchBtn");
                throw null;
            }
            button5.setVisibility(8);
            Button button6 = weCoinIncomeDetailView.f169159s;
            if (button6 == null) {
                o.o("mCloseBtn");
                throw null;
            }
            button6.setOnClickListener(new h2(weCoinIncomeDetailView));
        } else {
            Button button7 = weCoinIncomeDetailView.f169159s;
            if (button7 == null) {
                o.o("mCloseBtn");
                throw null;
            }
            button7.setVisibility(8);
            Button button8 = weCoinIncomeDetailView.f169158r;
            if (button8 == null) {
                o.o("mFetchBtn");
                throw null;
            }
            button8.setVisibility(0);
        }
        Objects.toString(j75Var);
        Button button9 = weCoinIncomeDetailView.f169158r;
        if (button9 == null) {
            o.o("mFetchBtn");
            throw null;
        }
        button9.setEnabled(false);
        if (jLongValue <= 0) {
            return;
        }
        Button button10 = weCoinIncomeDetailView.f169158r;
        if (button10 == null) {
            o.o("mFetchBtn");
            throw null;
        }
        button10.setEnabled(true);
        Button button11 = weCoinIncomeDetailView.f169158r;
        if (button11 != null) {
            button11.setOnClickListener(new i2(weCoinIncomeDetailView, j75Var));
        } else {
            o.o("mFetchBtn");
            throw null;
        }
    }

    public final void M6() {
        s sVar = this.f169160t;
        if (sVar == null) {
            o.o("mViewModel");
            throw null;
        }
        kw0 kw0Var = sVar.f211060t;
        LinkedList list = kw0Var != null ? kw0Var.getList(6) : null;
        if (list == null || list.isEmpty()) {
            s sVar2 = this.f169160t;
            if (sVar2 != null) {
                N6(sVar2.f211058r, null, 0, null, null);
                return;
            } else {
                o.o("mViewModel");
                throw null;
            }
        }
        i1 i1Var = new i1((Context) getContext(), 1, true);
        i1Var.q(getContext().getString(R.string.lpl), 17, 0);
        i1Var.f198461i = new y1(list, this);
        i1Var.f198469q = new z1(list, this);
        i1Var.u();
    }

    public final void N6(FinderJumpInfo finderJumpInfo, Long l16, int i16, String str, String str2) {
        StringBuilder sb6 = new StringBuilder("click encash, jumpInfo:");
        sb6.append(finderJumpInfo != null ? s.f211046x.a(finderJumpInfo) : null);
        m2.j("MicroMsg.WeCoinIncomeDetailView", sb6.toString(), null);
        if (finderJumpInfo != null) {
            if (this.f169160t == null) {
                o.o("mViewModel");
                throw null;
            }
            m2.j("MicroMsg.WeCoinIncomeDetailViewModel", "jumpEncashInterceptor", null);
            ((f5) n0.c(f5.class)).getClass();
            t2 t2Var = t2.f429717a;
            l0 l0Var = new l0(finderJumpInfo);
            l0Var.f429624n = 0;
            t2.g(t2Var, this, l0Var, 0, null, 8, null);
            return;
        }
        Intent intent = new Intent(getContext(), (Class<?>) WeCoinEncashView.class);
        if (l16 == null) {
            s sVar = this.f169160t;
            if (sVar == null) {
                o.o("mViewModel");
                throw null;
            }
            l16 = (Long) sVar.f211049f.getValue();
        }
        if (l16 != null) {
            intent.putExtra("wecoin_income_balance", l16.longValue());
        }
        s sVar2 = this.f169160t;
        if (sVar2 == null) {
            o.o("mViewModel");
            throw null;
        }
        intent.putExtra("wecoin_enter_encash_business_kv_data", sVar2.f211061u);
        s sVar3 = this.f169160t;
        if (sVar3 == null) {
            o.o("mViewModel");
            throw null;
        }
        intent.putExtra("WECOIN_BUSINESS_ID", sVar3.f211047d);
        s sVar4 = this.f169160t;
        if (sVar4 == null) {
            o.o("mViewModel");
            throw null;
        }
        intent.putExtra("WECOIN_ENCASH_SCENE", sVar4.f211059s);
        intent.putExtra("WECOIN_ENCASH_BIZ_TYPE", i16);
        intent.putExtra("WECOIN_ENCASH_BIZ_ACCT_ID", str);
        intent.putExtra("WECOIN_ENCASH_KEYBOARD_TIPS", str2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "gotoIncomeBalanceView", "(Lcom/tencent/mm/protocal/protobuf/FinderJumpInfo;Ljava/lang/Long;ILjava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        a.f(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "gotoIncomeBalanceView", "(Lcom/tencent/mm/protocal/protobuf/FinderJumpInfo;Ljava/lang/Long;ILjava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void O6() {
        int i16;
        Resources resources;
        int i17;
        View viewFindViewById = findViewById(R.id.f39801vo);
        if (viewFindViewById == null) {
            return;
        }
        WeImageView weImageView = (WeImageView) findViewById(R.id.f39800vn);
        TextView textView = (TextView) findViewById(R.id.f39802vp);
        WeImageView weImageView2 = (WeImageView) findViewById(R.id.f39799vm);
        View viewFindViewById2 = findViewById(R.id.f39798vl);
        j7 j7Var = this.E;
        if (j7Var != null) {
            FinderJumpInfo finderJumpInfo = j7Var != null ? (FinderJumpInfo) j7Var.getCustom(2) : null;
            if (finderJumpInfo != null) {
                String jump_id = finderJumpInfo.getJump_id();
                if (!(jump_id == null || jump_id.length() == 0)) {
                    r2 r2VarD = j1.u().d();
                    y2 y2Var = y2.USERINFO_FINDER_LIVE_LAST_INCOME_ANNOUNCEMENT_ID_STRING_SYNC;
                    String strV = r2VarD.v(y2Var, "");
                    r2 r2VarD2 = j1.u().d();
                    y2 y2Var2 = y2.USERINFO_FINDER_LIVE_LAST_INCOME_ANNOUNCEMENT_FETCH_TIME_INT_SYNC;
                    int iR = r2VarD2.r(y2Var2, 0);
                    r2 r2VarD3 = j1.u().d();
                    y2 y2Var3 = y2.USERINFO_FINDER_LIVE_LAST_INCOME_ANNOUNCEMENT_CLICK_BOOLEAN_SYNC;
                    boolean zO = r2VarD3.o(y2Var3, false);
                    int iE = kc.e();
                    if (!o.b(strV, finderJumpInfo.getJump_id())) {
                        i16 = 0;
                        r2 r2VarD4 = j1.u().d();
                        String jump_id2 = finderJumpInfo.getJump_id();
                        if (jump_id2 == null) {
                            jump_id2 = "";
                        }
                        r2VarD4.x(y2Var, jump_id2);
                        j1.u().d().x(y2Var2, Integer.valueOf(iE));
                        j1.u().d().x(y2Var3, Boolean.FALSE);
                    } else {
                        if (zO) {
                            m2.j("MicroMsg.WeCoinIncomeDetailView", "has clicked lastId:" + strV, null);
                            ArrayList arrayList = new ArrayList();
                            ThreadLocal threadLocal = c.f279565a;
                            arrayList.add(8);
                            Collections.reverse(arrayList);
                            a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "refreshAnnouncement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                            a.f(viewFindViewById, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "refreshAnnouncement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            return;
                        }
                        if (iR > 0 && iE - iR > j7Var.getInteger(1)) {
                            m2.j("MicroMsg.WeCoinIncomeDetailView", "out of active_time, lastId:" + strV + ", current:" + iE + ", lastFetchTime:" + iR + ", " + j7Var.getInteger(1), null);
                            ArrayList arrayList2 = new ArrayList();
                            ThreadLocal threadLocal2 = c.f279565a;
                            arrayList2.add(8);
                            Collections.reverse(arrayList2);
                            a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "refreshAnnouncement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                            a.f(viewFindViewById, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "refreshAnnouncement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            return;
                        }
                        i16 = 0;
                    }
                    if (j7Var.getInteger(5) == 2) {
                        if (weImageView != null) {
                            weImageView.s(R.raw.icons_outlined_error, R.color.f35373ac);
                        }
                        if (oj.C()) {
                            resources = getContext().getResources();
                            i17 = R.drawable.cnt;
                        } else {
                            resources = getContext().getResources();
                            i17 = R.drawable.cns;
                        }
                        viewFindViewById.setBackground(resources.getDrawable(i17));
                        if (textView != null) {
                            textView.setTextColor(getContext().getResources().getColor(R.color.FG_1));
                        }
                        if (weImageView2 != null) {
                            weImageView2.s(R.raw.icons_outlined_arrow, R.color.FG_1);
                        }
                    } else {
                        if (weImageView != null) {
                            weImageView.s(R.raw.announce_icon, R.color.f35393an);
                        }
                        viewFindViewById.setBackground(getContext().getResources().getDrawable(R.drawable.ahg));
                        if (textView != null) {
                            textView.setTextColor(getContext().getResources().getColor(R.color.f35393an));
                        }
                        if (weImageView2 != null) {
                            weImageView2.s(R.raw.icons_outlined_arrow, R.color.f35393an);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = c.f279565a;
                    arrayList3.add(Integer.valueOf(i16));
                    Collections.reverse(arrayList3);
                    FinderJumpInfo finderJumpInfo2 = finderJumpInfo;
                    a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "refreshAnnouncement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList3.get(i16)).intValue());
                    a.f(viewFindViewById, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "refreshAnnouncement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    if (textView != null) {
                        String string = j7Var.getString(i16);
                        textView.setText(string != null ? string : "");
                    }
                    boolean z16 = j7Var.getBoolean(3);
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setOnClickListener(new e2(finderJumpInfo2, viewFindViewById, z16, this));
                    }
                    if (z16) {
                        if (weImageView != null) {
                            weImageView.setVisibility(i16);
                        }
                        if (weImageView2 == null) {
                            return;
                        }
                        weImageView2.setVisibility(i16);
                        return;
                    }
                    if (j7Var.getInteger(5) == 2) {
                        if (weImageView != null) {
                            weImageView.setVisibility(i16);
                        }
                        if (weImageView2 == null) {
                            return;
                        }
                        weImageView2.setVisibility(8);
                        return;
                    }
                    if (weImageView != null) {
                        weImageView.setVisibility(8);
                    }
                    if (weImageView2 != null) {
                        weImageView2.setVisibility(8);
                    }
                    if (textView == null) {
                        return;
                    }
                    textView.setGravity(17);
                    return;
                }
            }
            m2.j("MicroMsg.WeCoinIncomeDetailView", "jumpInfo or id is empty", null);
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "refreshAnnouncement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
            a.f(viewFindViewById, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "refreshAnnouncement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void P6(long j16) {
        View view = this.f169150g;
        if (view == null) {
            o.o("normalModeMoneyLayout");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "showMoney", "(J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "showMoney", "(J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        String strO = r1.o(r1.i("" + j16, "100", 2, RoundingMode.HALF_UP).doubleValue());
        WcPayMoneyLoadingView wcPayMoneyLoadingView = this.f169155o;
        if (wcPayMoneyLoadingView != null) {
            wcPayMoneyLoadingView.e(strO, false);
        } else {
            o.o("mBalanceView");
            throw null;
        }
    }

    public final void Q6(Long l16) {
        if (l16 != null) {
            long jLongValue = l16.longValue();
            StringBuilder sb6 = new StringBuilder("updateIncomeBalanceView balance:");
            sb6.append(l16);
            sb6.append(", mViewModel.useNewStyle:");
            s sVar = this.f169160t;
            if (sVar == null) {
                o.o("mViewModel");
                throw null;
            }
            sb6.append(sVar.f211056p);
            m2.j("MicroMsg.WeCoinIncomeDetailView", sb6.toString(), null);
            s sVar2 = this.f169160t;
            if (sVar2 == null) {
                o.o("mViewModel");
                throw null;
            }
            if (sVar2.f211056p) {
                View view = this.f169148e;
                if (view == null) {
                    o.o("normalModeTitleLayout");
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "updateIncomeBalanceView", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                a.f(view, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "updateIncomeBalanceView", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view2 = this.f169149f;
                if (view2 == null) {
                    o.o("normalModeContentLayout");
                    throw null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "updateIncomeBalanceView", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                a.f(view2, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "updateIncomeBalanceView", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view3 = this.f169153m;
                if (view3 == null) {
                    o.o("cocertActivateModeLayout");
                    throw null;
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "updateIncomeBalanceView", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                a.f(view3, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "updateIncomeBalanceView", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                TextView textView = this.f169151h;
                if (textView == null) {
                    o.o("normalModeTips");
                    throw null;
                }
                textView.setVisibility(8);
                if (jLongValue > 0) {
                    P6(jLongValue);
                    return;
                }
                View view4 = this.f169150g;
                if (view4 == null) {
                    o.o("normalModeMoneyLayout");
                    throw null;
                }
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "updateIncomeBalanceView", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                a.f(view4, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "updateIncomeBalanceView", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view5 = this.f169148e;
                if (view5 == null) {
                    o.o("normalModeTitleLayout");
                    throw null;
                }
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "updateIncomeBalanceView", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                a.f(view5, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "updateIncomeBalanceView", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            if (jLongValue == 0) {
                if (sVar2 == null) {
                    o.o("mViewModel");
                    throw null;
                }
                if (sVar2.f211062v) {
                    View view6 = this.f169148e;
                    if (view6 == null) {
                        o.o("normalModeTitleLayout");
                        throw null;
                    }
                    ArrayList arrayList6 = new ArrayList();
                    ThreadLocal threadLocal2 = c.f279565a;
                    arrayList6.add(8);
                    Collections.reverse(arrayList6);
                    a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "updateIncomeBalanceView", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                    a.f(view6, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "updateIncomeBalanceView", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view7 = this.f169149f;
                    if (view7 == null) {
                        o.o("normalModeContentLayout");
                        throw null;
                    }
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(8);
                    Collections.reverse(arrayList7);
                    a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "updateIncomeBalanceView", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
                    a.f(view7, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "updateIncomeBalanceView", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    TextView textView2 = this.f169151h;
                    if (textView2 == null) {
                        o.o("normalModeTips");
                        throw null;
                    }
                    textView2.setVisibility(8);
                    View view8 = this.f169153m;
                    if (view8 == null) {
                        o.o("cocertActivateModeLayout");
                        throw null;
                    }
                    ArrayList arrayList8 = new ArrayList();
                    arrayList8.add(0);
                    Collections.reverse(arrayList8);
                    a.d(view8, arrayList8.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "updateIncomeBalanceView", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
                    a.f(view8, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "updateIncomeBalanceView", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    TextView textView3 = this.f169154n;
                    if (textView3 == null) {
                        o.o("cocertActivateModeTips");
                        throw null;
                    }
                    textView3.setVisibility(0);
                    TextView textView4 = this.f169154n;
                    if (textView4 == null) {
                        o.o("cocertActivateModeTips");
                        throw null;
                    }
                    s sVar3 = this.f169160t;
                    if (sVar3 != null) {
                        textView4.setText(sVar3.f211063w);
                        return;
                    } else {
                        o.o("mViewModel");
                        throw null;
                    }
                }
            }
            View view9 = this.f169148e;
            if (view9 == null) {
                o.o("normalModeTitleLayout");
                throw null;
            }
            ArrayList arrayList9 = new ArrayList();
            ThreadLocal threadLocal3 = c.f279565a;
            arrayList9.add(0);
            Collections.reverse(arrayList9);
            a.d(view9, arrayList9.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "updateIncomeBalanceView", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList9.get(0)).intValue());
            a.f(view9, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "updateIncomeBalanceView", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view10 = this.f169149f;
            if (view10 == null) {
                o.o("normalModeContentLayout");
                throw null;
            }
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(0);
            Collections.reverse(arrayList10);
            a.d(view10, arrayList10.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "updateIncomeBalanceView", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view10.setVisibility(((Integer) arrayList10.get(0)).intValue());
            a.f(view10, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "updateIncomeBalanceView", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView5 = this.f169151h;
            if (textView5 == null) {
                o.o("normalModeTips");
                throw null;
            }
            textView5.setVisibility(0);
            View view11 = this.f169153m;
            if (view11 == null) {
                o.o("cocertActivateModeLayout");
                throw null;
            }
            ArrayList arrayList11 = new ArrayList();
            arrayList11.add(8);
            Collections.reverse(arrayList11);
            a.d(view11, arrayList11.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "updateIncomeBalanceView", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view11.setVisibility(((Integer) arrayList11.get(0)).intValue());
            a.f(view11, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "updateIncomeBalanceView", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView6 = this.f169154n;
            if (textView6 == null) {
                o.o("cocertActivateModeTips");
                throw null;
            }
            textView6.setVisibility(8);
            s sVar4 = this.f169160t;
            if (sVar4 == null) {
                o.o("mViewModel");
                throw null;
            }
            String str = sVar4.f211063w;
            if (!(str.length() > 0)) {
                str = null;
            }
            if (str != null) {
                TextView textView7 = this.f169151h;
                if (textView7 == null) {
                    o.o("normalModeTips");
                    throw null;
                }
                textView7.setText(getString(R.string.f49233kf3, str));
            }
            P6(jLongValue);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44047cd;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        q12 q12Var;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String string;
        String string2;
        setActionbarColor(getResources().getColor(R.color.aaw));
        hideActionbarLine();
        setMMTitle("");
        View viewFindViewById = findViewById(R.id.kde);
        o.f(viewFindViewById, "findViewById(...)");
        this.f169148e = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.kdb);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f169149f = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.qdb);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f169150g = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.kdd);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f169151h = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.qd9);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f169152i = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.f40433c04);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f169153m = viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.f40434c05);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f169154n = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.f43769pa4);
        o.f(viewFindViewById8, "findViewById(...)");
        this.f169155o = (WcPayMoneyLoadingView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.pcr);
        o.f(viewFindViewById9, "findViewById(...)");
        this.f169156p = (ProgressBar) viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.pkc);
        o.f(viewFindViewById10, "findViewById(...)");
        this.f169157q = (LinearLayout) viewFindViewById10;
        this.f169162v = findViewById(R.id.ac_);
        this.f169163w = (TextView) findViewById(R.id.iem);
        this.f169164x = findViewById(R.id.f39209fc);
        WcPayMoneyLoadingView wcPayMoneyLoadingView = this.f169155o;
        if (wcPayMoneyLoadingView == null) {
            o.o("mBalanceView");
            throw null;
        }
        ProgressBar progressBar = this.f169156p;
        if (progressBar == null) {
            o.o("mMoneyLoadingPb");
            throw null;
        }
        wcPayMoneyLoadingView.setLoadingPb(progressBar);
        WcPayMoneyLoadingView wcPayMoneyLoadingView2 = this.f169155o;
        if (wcPayMoneyLoadingView2 == null) {
            o.o("mBalanceView");
            throw null;
        }
        wcPayMoneyLoadingView2.setPrefixSymbol(getString(R.string.kyi));
        androidx.lifecycle.o lifecycle = getLifecycle();
        WcPayMoneyLoadingView wcPayMoneyLoadingView3 = this.f169155o;
        if (wcPayMoneyLoadingView3 == null) {
            o.o("mBalanceView");
            throw null;
        }
        lifecycle.a(wcPayMoneyLoadingView3);
        View viewFindViewById11 = findViewById(R.id.f43766pa1);
        o.f(viewFindViewById11, "findViewById(...)");
        this.f169158r = (Button) viewFindViewById11;
        View viewFindViewById12 = findViewById(R.id.f43765pa0);
        o.f(viewFindViewById12, "findViewById(...)");
        this.f169159s = (Button) viewFindViewById12;
        this.f169165y = (LinearLayout) findViewById(R.id.dh9);
        ((WeImageView) findViewById(R.id.pkf)).setOnClickListener(new a2(this));
        this.A = findViewById(R.id.oah);
        this.B = (TextView) findViewById(R.id.qd_);
        this.C = findViewById(R.id.kt5);
        this.D = (TextView) findViewById(R.id.kt6);
        setBackBtn(new b2(this), R.raw.actionbar_icon_dark_back);
        Q6(0L);
        View view = this.f169162v;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "initLiveTaskEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView", "initLiveTaskEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (((x0) n0.c(x0.class)) != null) {
            g gVar = h.f11556a;
            q12Var = new q12();
            q12Var.set(2, Boolean.valueOf(v.y((int) gVar.e().field_liveSwitchFlag, 512)));
            uq5 uq5Var = gVar.e().field_settlementInfo;
            if (uq5Var == null || (string = uq5Var.getString(0)) == null) {
                string = "";
            }
            q12Var.set(0, string);
            uq5 uq5Var2 = gVar.e().field_settlementInfo;
            if (uq5Var2 == null || (string2 = uq5Var2.getString(1)) == null) {
                string2 = "";
            }
            q12Var.set(1, string2);
        } else {
            q12Var = null;
        }
        StringBuilder sb6 = new StringBuilder("settlementEnable:");
        sb6.append(q12Var != null ? Boolean.valueOf(q12Var.getBoolean(2)) : null);
        sb6.append(", url:");
        sb6.append(q12Var != null ? q12Var.getString(1) : null);
        sb6.append(", tip:");
        sb6.append(q12Var != null ? q12Var.getString(0) : null);
        m2.j("MicroMsg.WeCoinIncomeDetailView", sb6.toString(), null);
        if (!(q12Var != null && q12Var.getBoolean(2))) {
            View view2 = this.f169164x;
            Object layoutParams = view2 != null ? view2.getLayoutParams() : null;
            marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = lk.a(getContext(), 64);
            }
            TextView textView = this.f169163w;
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        if (x8.K0(q12Var.getString(0))) {
            View view3 = this.f169164x;
            Object layoutParams2 = view3 != null ? view3.getLayoutParams() : null;
            marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = lk.a(getContext(), 64);
            }
            TextView textView2 = this.f169163w;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            TextView textView3 = this.f169163w;
            if (textView3 == null) {
                return;
            }
            textView3.setText("");
            return;
        }
        View view4 = this.f169164x;
        Object layoutParams3 = view4 != null ? view4.getLayoutParams() : null;
        marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = lk.a(getContext(), 48);
        }
        TextView textView4 = this.f169163w;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
        TextView textView5 = this.f169163w;
        if (textView5 == null) {
            return;
        }
        textView5.setText(q12Var.getString(0));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        s sVar = this.f169160t;
        if (sVar == null) {
            o.o("mViewModel");
            throw null;
        }
        sVar.D3(10);
        super.onBackPressed();
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0191  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r25) {
        /*
            Method dump skipped, instructions count: 797
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinIncomeDetailView.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        s sVar = this.f169160t;
        if (sVar == null) {
            o.o("mViewModel");
            throw null;
        }
        sVar.C3("", 9, 1, 0, "");
        f5 f5Var = (f5) n0.c(f5.class);
        q qVar = new q(sVar, this);
        ((w6) f5Var).getClass();
        s0 s0Var = new s0(np2.c.e(this));
        j.r(s0Var, this, null, 0L, 6, null);
        v.S(s0Var.j(), new j5(qVar)).m(this);
    }
}
