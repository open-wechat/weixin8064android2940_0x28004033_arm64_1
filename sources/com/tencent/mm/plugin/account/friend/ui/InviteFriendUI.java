package com.tencent.mm.plugin.account.friend.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.g;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.ui.tools.v0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.MMActivity;
import is4.a;
import java.security.NoSuchAlgorithmException;
import nz0.i;
import qo4.b;
import rg0.j1;
import rj.k;
import rj.v;
import rt.a0;
import rt.c0;
import rt.e0;
import s20.f;
import sz0.i0;
import sz0.j0;
import sz0.k0;
import yy0.w0;
import yz0.e;

/* loaded from: classes7.dex */
public class InviteFriendUI extends MMActivity implements e0 {

    /* renamed from: e */
    public int f68919e;

    /* renamed from: f */
    public String f68920f;

    /* renamed from: g */
    public String f68921g;

    /* renamed from: h */
    public String f68922h;

    /* renamed from: i */
    public String f68923i;

    /* renamed from: m */
    public ImageView f68924m;

    /* renamed from: n */
    public Button f68925n;

    /* renamed from: o */
    public int f68926o;

    /* renamed from: p */
    public int f68927p;

    /* renamed from: q */
    public String f68928q = null;

    public static void K6(InviteFriendUI inviteFriendUI) {
        int i16 = inviteFriendUI.f68926o;
        if (i16 <= 0 || inviteFriendUI.f68927p <= 0) {
            return;
        }
        g0.INSTANCE.c(10991, Integer.valueOf(i16), 7, Integer.valueOf(inviteFriendUI.f68927p));
    }

    @Override // rt.e0
    public void U(String str) {
        String str2 = this.f68920f;
        if (str2 == null || str2.equals("")) {
            return;
        }
        ((w) ((c0) n0.c(c0.class))).getClass();
        long jU = -1;
        if (d3.j4(str)) {
            try {
                jU = x8.U(str.split("@")[0], -1L);
            } catch (Exception unused) {
            }
        }
        if (jU > 0) {
            if (this.f68920f.equals("" + jU) && this.f68919e == 0) {
                ImageView imageView = this.f68924m;
                ((w) ((c0) n0.c(c0.class))).getClass();
                imageView.setImageBitmap(g.a(str));
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.blb;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws NoSuchAlgorithmException {
        Bitmap bitmapA;
        Bitmap bitmapB;
        this.f68924m = (ImageView) findViewById(R.id.heq);
        TextView textView = (TextView) findViewById(R.id.hev);
        TextView textView2 = (TextView) findViewById(R.id.hex);
        TextView textView3 = (TextView) findViewById(R.id.hew);
        this.f68925n = (Button) findViewById(R.id.het);
        Button button = (Button) findViewById(R.id.hey);
        textView.setText(this.f68921g);
        textView3.setText(getString(R.string.g1q, this.f68921g));
        Bitmap bitmapA2 = null;
        if (this.f68919e == 1) {
            this.f68924m.setBackgroundDrawable(a.i(this, R.raw.default_mobile_avatar));
            textView2.setText(getString(R.string.u5) + this.f68920f);
            String strG = k.g(this.f68920f.getBytes());
            if (j1.u().l()) {
                ((i) ((e) n0.c(e.class))).getClass();
                rz0.a aVarH = nz0.k.aa().h(strG);
                if (aVarH != null) {
                    String str = aVarH.f350848c;
                    if (str == null) {
                        str = "";
                    }
                    bitmapB = b.b(str, this, false);
                } else {
                    bitmapB = null;
                }
            } else {
                ((w) ((a0) n0.c(a0.class))).getClass();
                bitmapB = b1.da().h(a3.f181960a);
            }
            if (bitmapB != null) {
                this.f68924m.setImageBitmap(bitmapB);
            } else {
                this.f68924m.setImageDrawable(a.i(this, R.raw.default_mobile_avatar));
            }
        }
        if (this.f68919e == 0) {
            this.f68924m.setBackgroundDrawable(a.i(this, R.raw.default_qq_avatar));
            textView2.setText(getString(R.string.u_) + this.f68920f);
            long jB = (long) v.b(this.f68920f);
            if (jB != 0) {
                ((w) ((c0) n0.c(c0.class))).getClass();
                bitmapA2 = g.a(new v(jB) + "@qqim");
            }
            if (bitmapA2 == null) {
                this.f68924m.setImageDrawable(a.i(this, R.raw.default_qq_avatar));
            } else {
                this.f68924m.setImageBitmap(bitmapA2);
            }
            button.setVisibility(0);
        }
        if (this.f68919e == 2) {
            this.f68925n.setText(R.string.fqy);
            this.f68924m.setBackgroundDrawable(a.i(this, R.drawable.bho));
            textView2.setText(getString(R.string.tu) + this.f68920f);
            if (j1.u().l()) {
                c0 c0Var = (c0) n0.c(c0.class);
                String str2 = this.f68922h;
                ((w) c0Var).getClass();
                bitmapA = g.a(str2 + "@google");
            } else {
                ((w) ((a0) n0.c(a0.class))).getClass();
                bitmapA = b1.da().h(a3.f181960a);
            }
            if (bitmapA != null) {
                this.f68924m.setImageBitmap(bitmapA);
            } else {
                this.f68924m.setImageDrawable(a.i(this, R.drawable.bho));
            }
            if (TextUtils.isEmpty(this.f68921g)) {
                textView.setText(x8.Q1(this.f68920f));
                textView3.setText(getString(R.string.g1q, x8.Q1(this.f68920f)));
            }
        }
        if (this.f68919e == 3) {
            this.f68925n.setText(R.string.g1p);
            f fVar = (f) n0.c(f.class);
            String str3 = this.f68928q;
            ((r20.e) fVar).getClass();
            Bitmap bitmapD = w0.d(new v0(str3, str3, 0, 0));
            if (bitmapD != null) {
                this.f68924m.setImageBitmap(bitmapD);
            } else {
                this.f68924m.setImageResource(R.raw.default_avatar);
            }
            button.setVisibility(8);
        }
        this.f68925n.setOnClickListener(new i0(this));
        button.setOnClickListener(new j0(this));
        setBackBtn(new k0(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws NoSuchAlgorithmException {
        super.onCreate(bundle);
        setMMTitle(R.string.g1s);
        Intent intent = getIntent();
        this.f68919e = intent.getIntExtra("friend_type", -1);
        this.f68921g = intent.getStringExtra("friend_nick");
        this.f68920f = intent.getStringExtra("friend_num");
        this.f68922h = intent.getStringExtra("friend_googleID");
        this.f68923i = intent.getStringExtra("friend_googleItemID");
        String str = this.f68920f;
        if (str == null) {
            str = "";
        }
        this.f68920f = str;
        intent.getStringExtra("friend_linkedInID");
        this.f68928q = intent.getStringExtra("friend_linkedInPicUrl");
        initView();
        this.f68926o = intent.getIntExtra("search_kvstat_scene", 0);
        this.f68927p = intent.getIntExtra("search_kvstat_position", 0);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ((w) ((a0) n0.c(a0.class))).getClass();
        b1.da().f66469a.j(this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ((w) ((a0) n0.c(a0.class))).getClass();
        b1.da().f66469a.a(this, Looper.getMainLooper());
    }
}
