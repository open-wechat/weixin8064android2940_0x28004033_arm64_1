package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;

@Deprecated
/* loaded from: classes.dex */
public class RoomUpgradeResultUI extends MMActivity {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f60943p = 0;

    /* renamed from: e, reason: collision with root package name */
    public Button f60944e;

    /* renamed from: f, reason: collision with root package name */
    public String f60945f;

    /* renamed from: g, reason: collision with root package name */
    public View f60946g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f60947h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f60948i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f60949m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f60950n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.storage.e2 f60951o;

    public final void K6() {
        Intent intent = new Intent(this, (Class<?>) RoomUpgradeUI.class);
        intent.addFlags(67108864);
        intent.putExtra("finish_self", true);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/chatroom/ui/RoomUpgradeResultUI", "goBack", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/chatroom/ui/RoomUpgradeResultUI", "goBack", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void L6(String str) {
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) <= 0) {
            return;
        }
        String strK2 = d3VarN.k2();
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(this.f60947h, str);
        this.f60948i.setVisibility(0);
        this.f60948i.setText(strK2);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44520sr;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.i6t);
        setBackBtn(new v7(this));
        this.f60946g = findViewById(R.id.otm);
        this.f60947h = (ImageView) findViewById(R.id.otl);
        this.f60948i = (TextView) findViewById(R.id.otn);
        this.f60949m = (TextView) findViewById(R.id.otj);
        this.f60950n = (TextView) findViewById(R.id.otk);
        Button button = (Button) findViewById(R.id.h1y);
        this.f60944e = button;
        button.setOnClickListener(new w7(this));
        this.f60944e.setVisibility(0);
        String str = this.f60951o.field_roomowner;
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) > 0) {
            L6(str);
        } else {
            ((nt0.w6) nt0.x7.a()).a(str, this.f60945f, new y7(this, str));
        }
        int iF0 = this.f60951o.F0();
        this.f60949m.setVisibility(0);
        this.f60949m.setText(getString(R.string.f48696i71, Integer.valueOf(iF0)));
        this.f60944e.setText(R.string.i6w);
        this.f60950n.setVisibility(8);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("chatroom");
        this.f60945f = stringExtra;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoomUpgradeResultUI", "the roomName is %s", stringExtra);
        com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(this.f60945f);
        this.f60951o = e2VarG0;
        if (e2VarG0 == null) {
            K6();
        }
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        K6();
        return true;
    }
}
