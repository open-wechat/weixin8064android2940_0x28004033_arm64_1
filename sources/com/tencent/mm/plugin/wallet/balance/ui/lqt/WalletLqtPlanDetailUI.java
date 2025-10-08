package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.wallet.balance.model.lqt.CgiLqtPlanOrderList$PlanItemParcel;
import com.tencent.mm.plugin.wallet_core.ui.WalletCheckPwdNewUI;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.wallet_core.ui.WalletTextView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import wq4.kw4;

/* loaded from: classes10.dex */
public class WalletLqtPlanDetailUI extends WalletLqtBasePresenterUI {
    public static final /* synthetic */ int E = 0;
    public int A;
    public int B;
    public boolean C;
    public boolean D;

    /* renamed from: g */
    public String f167982g;

    /* renamed from: i */
    public kw4 f167984i;

    /* renamed from: m */
    public q4 f167985m;

    /* renamed from: n */
    public WalletTextView f167986n;

    /* renamed from: o */
    public TextView f167987o;

    /* renamed from: p */
    public CdnImageView f167988p;

    /* renamed from: q */
    public TextView f167989q;

    /* renamed from: r */
    public TextView f167990r;

    /* renamed from: s */
    public TextView f167991s;

    /* renamed from: t */
    public ListView f167992t;

    /* renamed from: u */
    public LinearLayout f167993u;

    /* renamed from: v */
    public LinearLayout f167994v;

    /* renamed from: w */
    public LinearLayout f167995w;

    /* renamed from: x */
    public LinearLayout f167996x;

    /* renamed from: y */
    public View f167997y;

    /* renamed from: z */
    public View f167998z;

    /* renamed from: f */
    public final com.tencent.mm.plugin.wallet.balance.model.lqt.t1 f167981f = (com.tencent.mm.plugin.wallet.balance.model.lqt.t1) this.f167917e.a(this, com.tencent.mm.plugin.wallet.balance.model.lqt.t1.class);

    /* renamed from: h */
    public final List f167983h = new ArrayList();

    public static void L6(WalletLqtPlanDetailUI walletLqtPlanDetailUI, int i16) throws ClassNotFoundException {
        walletLqtPlanDetailUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanDetailUI", "go to check pwd", null);
        Intent intent = new Intent(walletLqtPlanDetailUI, (Class<?>) WalletCheckPwdNewUI.class);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 3);
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
        intent.putExtra("subtitle", com.tencent.mm.plugin.wallet.balance.model.lqt.d3.a(i16));
        walletLqtPlanDetailUI.startActivityForResult(intent, i16);
    }

    public final void M6(int i16, int i17, int i18) {
        Dialog dialogE = com.tencent.mm.wallet_core.ui.b2.e(getContext(), false, false, null);
        com.tencent.mm.plugin.wallet.balance.model.lqt.s1 s1Var = this.f167981f.f167694d;
        s1Var.getClass();
        ((e65.q) ((e65.q) e65.u.g(Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18))).u(s1Var).s(new j4(this, dialogE))).p(new i4(this, dialogE));
    }

    @Override // com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtBasePresenterUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.btn;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanDetailUI", "activity result: %s, %s", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i17 == -1) {
            if (intent != null) {
                intent.putExtra("oper_type", i16);
                intent.putExtra("plan_id", this.A);
                setResult(-1, intent);
            } else {
                Intent intent2 = new Intent();
                intent2.putExtra("oper_type", i16);
                setResult(-1, intent2);
            }
        }
        finish();
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtBasePresenterUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        fixStatusbar(true);
        super.onCreate(bundle);
        Parcelable parcelableExtra = getIntent().getParcelableExtra("key_plan_item_detail");
        if (parcelableExtra instanceof CgiLqtPlanOrderList$PlanItemParcel) {
            this.f167984i = com.tencent.mm.plugin.wallet.balance.model.lqt.u.p((CgiLqtPlanOrderList$PlanItemParcel) parcelableExtra);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanDetailUI", "parcelable no instanceof CgiLqtPlanOrderList.PlanItemParcel", null);
            finish();
        }
        setMMTitle("");
        setActionbarColor(getResources().getColor(R.color.aaw));
        hideActionbarLine();
        kw4 kw4Var = this.f167984i;
        if (kw4Var != null) {
            addIconOptionMenu(0, R.raw.actionbar_icon_dark_more, new l4(this, kw4Var));
        }
        kw4 kw4Var2 = this.f167984i;
        if (kw4Var2 == null) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) View.inflate(getBaseContext(), R.layout.btl, null);
        this.f167996x = linearLayout;
        this.f167986n = (WalletTextView) linearLayout.findViewById(R.id.jq9);
        this.f167994v = (LinearLayout) this.f167996x.findViewById(R.id.nhf);
        this.f167995w = (LinearLayout) this.f167996x.findViewById(R.id.o7x);
        this.f167987o = (TextView) this.f167996x.findViewById(R.id.o7v);
        this.f167988p = (CdnImageView) this.f167996x.findViewById(R.id.ad9);
        this.f167989q = (TextView) this.f167996x.findViewById(R.id.bce);
        this.f167990r = (TextView) this.f167996x.findViewById(R.id.o7p);
        this.f167993u = (LinearLayout) this.f167996x.findViewById(R.id.o7q);
        this.f167998z = this.f167996x.findViewById(R.id.h08);
        this.f167991s = (TextView) this.f167996x.findViewById(R.id.nxi);
        this.f167992t = (ListView) findViewById(R.id.cw8);
        this.f167997y = findViewById(R.id.ivn);
        q4 q4Var = new q4(this, null);
        this.f167985m = q4Var;
        this.f167992t.setAdapter((ListAdapter) q4Var);
        this.f167992t.addHeaderView(this.f167996x);
        this.f167986n.b();
        BigDecimal bigDecimalI = com.tencent.mm.wallet_core.ui.r1.i("" + kw4Var2.f403511e, "100", 2, RoundingMode.HALF_UP);
        if (bigDecimalI.intValue() == bigDecimalI.doubleValue()) {
            WalletTextView walletTextView = this.f167986n;
            String strConcat = "" + bigDecimalI.intValue();
            if (!strConcat.contains(".")) {
                strConcat = strConcat.concat(".00");
            }
            walletTextView.setText(strConcat);
        } else {
            WalletTextView walletTextView2 = this.f167986n;
            String string = bigDecimalI.toString();
            if (!string.contains(".")) {
                string = string.concat(".00");
            }
            walletTextView2.setText(string);
        }
        this.f167987o.setText(getString(R.string.kq5, "" + kw4Var2.f403510d));
        s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
        xf4.c1 c1Var = new xf4.c1(kw4Var2.f403522s);
        ((r20.e) fVar).getClass();
        Bitmap bitmapD = yy0.w0.d(c1Var);
        if (bitmapD != null) {
            this.f167988p.setImageBitmap(bitmapD);
        }
        this.f167989q.setText(String.format("%s %s\uff08%s\uff09", kw4Var2.f403521r, kw4Var2.f403523t, kw4Var2.f403513g));
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f167995w.getLayoutParams();
        if (kw4Var2.f403520q != 1) {
            this.f167994v.setVisibility(0);
            layoutParams.setMargins(0, is4.a.b(getContext(), 8), 0, 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanDetailUI", "params.topMargin:%s", Integer.valueOf(layoutParams.topMargin));
        } else {
            this.f167994v.setVisibility(8);
            layoutParams.setMargins(0, is4.a.b(getContext(), 16), 0, 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanDetailUI", "params.topMargin:%s", Integer.valueOf(layoutParams.topMargin));
        }
        this.f167995w.setLayoutParams(layoutParams);
        this.B = 0;
        this.D = true;
        M6(kw4Var2.f403519p, 0, 6);
        this.f167992t.setOnScrollListener(new h4(this, kw4Var2));
        this.f167998z.setBackgroundColor(getContext().getResources().getColor(R.color.a));
    }
}
