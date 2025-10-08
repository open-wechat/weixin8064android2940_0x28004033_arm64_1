package com.tencent.mm.plugin.ipcall.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import nt0.n8;

/* loaded from: classes10.dex */
public class IPCallUserProfileUI extends MMActivity {
    public static final /* synthetic */ int C = 0;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f134247e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f134248f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f134249g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f134250h;

    /* renamed from: i, reason: collision with root package name */
    public LinearLayout f134251i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f134252m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f134253n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f134254o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f134255p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f134256q;

    /* renamed from: r, reason: collision with root package name */
    public Button f134257r;

    /* renamed from: s, reason: collision with root package name */
    public String f134258s;

    /* renamed from: t, reason: collision with root package name */
    public String f134259t;

    /* renamed from: u, reason: collision with root package name */
    public String f134260u;

    /* renamed from: v, reason: collision with root package name */
    public String f134261v;

    /* renamed from: w, reason: collision with root package name */
    public Bitmap f134262w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f134263x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f134264y = false;

    /* renamed from: z, reason: collision with root package name */
    public Cursor f134265z = null;
    public boolean A = false;
    public final zy2.d B = new zy2.d();

    public static void K6(IPCallUserProfileUI iPCallUserProfileUI, String str) throws ClassNotFoundException {
        iPCallUserProfileUI.getClass();
        if (cz2.f.c(iPCallUserProfileUI)) {
            Intent intent = new Intent(iPCallUserProfileUI, (Class<?>) IPCallDialUI.class);
            if (iPCallUserProfileUI.A) {
                intent.putExtra("IPCallTalkUI_dialScene", 4);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12059, 0, 0, 0, 0, 4);
            } else {
                intent.putExtra("IPCallTalkUI_dialScene", 2);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12059, 0, 0, 0, 0, 2);
            }
            intent.putExtra("IPCallTalkUI_contactId", iPCallUserProfileUI.f134260u);
            intent.putExtra("IPCallTalkUI_nickname", iPCallUserProfileUI.f134258s);
            intent.putExtra("IPCallTalkUI_phoneNumber", cz2.f.i(str));
            intent.putExtra("IPCallTalkUI_toWechatUsername", iPCallUserProfileUI.f134259t);
            iPCallUserProfileUI.startActivityForResult(intent, 1001);
            iPCallUserProfileUI.f134263x = true;
        }
    }

    public final void L6() {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.cb8, (ViewGroup) this.f134251i, false);
        this.f134251i.addView(viewInflate);
        viewInflate.setOnClickListener(new m5(this));
    }

    public final void M6(String str, int i16, boolean z16) {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.f45385cb5, (ViewGroup) this.f134250h, false);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.i3j);
        if (z16) {
            linearLayout.setBackgroundDrawable(getResources().getDrawable(R.drawable.bfj));
        } else {
            linearLayout.setBackgroundDrawable(null);
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.f42632kv0);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.kuz);
        textView2.setText(cz2.c.c(cz2.f.i(str)));
        textView.setText(cz2.c.n(i16));
        viewInflate.setClickable(true);
        viewInflate.setOnClickListener(new o5(this, str));
        viewInflate.setOnLongClickListener(new p5(this, textView2));
        this.f134250h.addView(viewInflate);
    }

    public final void N6(bz2.l lVar, boolean z16, int i16) throws Resources.NotFoundException {
        if (lVar != null) {
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.cb7, (ViewGroup) this.f134251i, false);
            TextView textView = (TextView) viewInflate.findViewById(R.id.l_z);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.f42762la1);
            TextView textView3 = (TextView) viewInflate.findViewById(R.id.f42763la2);
            textView2.setText(cz2.c.c(lVar.field_phonenumber));
            long j16 = lVar.field_duration;
            if (j16 > 0) {
                textView3.setText(cz2.f.a(j16));
            } else {
                textView3.setText(cz2.f.h(lVar.field_status));
            }
            textView.setText(cz2.f.b(lVar.field_calltime));
            if (z16) {
                viewInflate.setBackgroundDrawable(getResources().getDrawable(R.drawable.av9));
                int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.f37396a81);
                viewInflate.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
            }
            if (1 == i16) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewInflate.getLayoutParams();
                layoutParams.height = is4.a.h(getContext(), R.dimen.a7b);
                viewInflate.setLayoutParams(layoutParams);
            }
            this.f134251i.addView(viewInflate);
        }
    }

    public final void O6() {
        Cursor cursorL;
        bz2.c cVarO0;
        if (!this.A) {
            this.f134251i.setVisibility(8);
            this.f134255p.setVisibility(8);
        }
        if (x8.K0(this.f134260u)) {
            cursorL = com.tencent.mm.plugin.ipcall.model.r.Ba().f18744d.l("IPCallRecord", bz2.m.f18743f, "phonenumber=?", new String[]{this.f134261v}, null, null, "calltime desc limit 4");
        } else {
            String str = this.f134260u;
            cursorL = null;
            if (!x8.K0(str) && (cVarO0 = com.tencent.mm.plugin.ipcall.model.r.aa().O0(str)) != null) {
                long j16 = cVarO0.systemRowid;
                if (j16 != -1) {
                    cursorL = com.tencent.mm.plugin.ipcall.model.r.Ba().f18744d.l("IPCallRecord", bz2.m.f18743f, "addressId=?", new String[]{j16 + ""}, null, null, "calltime desc limit 4");
                }
            }
        }
        if (cursorL == null || cursorL.getCount() <= 0) {
            this.f134251i.setVisibility(8);
            this.f134255p.setVisibility(8);
            return;
        }
        try {
            try {
                if (cursorL.moveToFirst()) {
                    int i16 = 0;
                    while (!cursorL.isAfterLast()) {
                        bz2.l lVar = new bz2.l();
                        lVar.convertFrom(cursorL);
                        i16++;
                        boolean z16 = i16 >= 3;
                        N6(lVar, z16, cursorL.getCount());
                        if (z16) {
                            break;
                        } else {
                            cursorL.moveToNext();
                        }
                    }
                    if (i16 <= 0) {
                        this.f134251i.setVisibility(8);
                    } else if (cursorL.getCount() >= 4) {
                        L6();
                    }
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallUserProfileUI", "initRecordList, error: %s", e16.getMessage());
            }
        } finally {
            cursorL.close();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.blu;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12061, 0, 1, 0, 0, 0, 0);
        setBackBtn(new n5(this));
        setMMTitle(R.string.g49);
        this.f134247e = (ImageView) findViewById(R.id.a_4);
        this.f134248f = (TextView) findViewById(R.id.nun);
        this.f134249g = (TextView) findViewById(R.id.pju);
        this.f134250h = (LinearLayout) findViewById(R.id.l_f);
        this.f134252m = (TextView) findViewById(R.id.l_d);
        this.f134254o = (TextView) findViewById(R.id.l_c);
        this.f134253n = (TextView) findViewById(R.id.l_b);
        this.f134251i = (LinearLayout) findViewById(R.id.f42761la0);
        this.f134255p = (TextView) findViewById(R.id.lpt);
        this.f134256q = (TextView) findViewById(R.id.hez);
        this.f134257r = (Button) findViewById(R.id.f42758l94);
        this.f134260u = getIntent().getStringExtra("IPCallProfileUI_contactid");
        this.f134258s = getIntent().getStringExtra("IPCallProfileUI_systemUsername");
        this.f134259t = getIntent().getStringExtra("IPCallProfileUI_wechatUsername");
        this.f134261v = getIntent().getStringExtra("IPCallProfileUI_phonenumber");
        this.A = getIntent().getBooleanExtra("IPCallProfileUI_isNeedShowRecord", false);
        if (!x8.K0(this.f134260u)) {
            Bitmap bitmapD = cz2.c.d(this, this.f134260u, false);
            this.f134262w = bitmapD;
            if (bitmapD != null) {
                this.f134247e.setImageBitmap(bitmapD);
            }
        }
        if (this.f134262w == null && !x8.K0(this.f134259t)) {
            rt.c0 c0Var = (rt.c0) bv4.n0.c(rt.c0.class);
            String str = this.f134259t;
            ((com.tencent.mm.feature.avatar.w) c0Var).getClass();
            Bitmap bitmapA = com.tencent.mm.modelavatar.g.a(str);
            this.f134262w = bitmapA;
            if (bitmapA != null) {
                this.f134247e.setImageBitmap(bitmapA);
            }
        }
        if (!x8.K0(this.f134258s)) {
            this.f134248f.setText(this.f134258s);
        } else if (!x8.K0(this.f134261v)) {
            this.f134248f.setText(cz2.c.c(this.f134261v));
        }
        if (x8.K0(this.f134259t) || this.f134259t.endsWith("@stranger")) {
            this.f134249g.setVisibility(8);
        } else {
            p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
            String str2 = this.f134259t;
            ((o53.a) u0Var).getClass();
            String string = getString(R.string.g4_, nt0.x1.c(str2));
            TextView textView = this.f134249g;
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(this, string));
        }
        if (!x8.K0(this.f134260u)) {
            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
            if (!pp4.u.d(this, "android.permission.READ_CONTACTS", true)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallUserProfileUI", "no contact permission", null);
                return;
            } else {
                Cursor cursorQuery = getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, "contact_id=?", new String[]{this.f134260u}, null);
                this.f134265z = cursorQuery;
                this.f134264y = cursorQuery.getCount() <= 1;
            }
        }
        O6();
        this.f134254o.setVisibility(8);
        this.f134253n.setVisibility(8);
        this.f134252m.setVisibility(8);
        this.f134257r.setVisibility(8);
        this.f134256q.setVisibility(8);
        if (!x8.K0(this.f134259t) && !x8.K0(this.f134258s)) {
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) n8.b().r()).n(this.f134259t, true);
            if (d3VarN != null && !d3VarN.u2()) {
                this.f134257r.setOnClickListener(new u5(this));
                this.f134257r.setText(R.string.f48178g44);
                this.f134257r.setVisibility(0);
            }
        } else if (!x8.K0(this.f134260u) && !x8.K0(this.f134258s)) {
            this.f134257r.setOnClickListener(new v5(this));
            this.f134257r.setText(R.string.g47);
        } else if (!x8.K0(this.f134261v)) {
            this.f134253n.setVisibility(0);
            this.f134254o.setVisibility(0);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            Intent intent = new Intent("android.intent.action.INSERT");
            intent.setType("vnd.android.cursor.dir/contact");
            intent.putExtra("phone", "10086");
            if (x8.I0(context, intent, false, false)) {
                this.f134252m.setVisibility(0);
            }
            this.f134252m.setOnClickListener(new w5(this));
            this.f134253n.setOnClickListener(new x5(this));
            this.f134254o.setOnClickListener(new l5(this));
            this.f134257r.setOnClickListener(new v5(this));
            this.f134257r.setText(R.string.g47);
        }
        ArrayList arrayList = new ArrayList();
        Cursor cursor = this.f134265z;
        if (cursor == null || cursor.getCount() <= 0) {
            this.f134250h.setVisibility(8);
            return;
        }
        try {
            try {
                if (this.f134265z.moveToFirst()) {
                    int i16 = 0;
                    while (!this.f134265z.isAfterLast()) {
                        i16++;
                        Cursor cursor2 = this.f134265z;
                        String string2 = cursor2.getString(cursor2.getColumnIndex("data1"));
                        Cursor cursor3 = this.f134265z;
                        int i17 = cursor3.getInt(cursor3.getColumnIndex("data2"));
                        if (!arrayList.contains(string2)) {
                            arrayList.add(string2);
                            if (i16 == this.f134265z.getCount()) {
                                M6(string2, i17, false);
                            } else {
                                M6(string2, i17, true);
                            }
                        }
                        this.f134265z.moveToNext();
                    }
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallUserProfileUI", "initPhoneNumberList error: %s", e16.getMessage());
            }
        } finally {
            this.f134265z.close();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f134263x) {
            this.f134263x = false;
            this.f134251i.removeAllViews();
            O6();
        }
    }
}
