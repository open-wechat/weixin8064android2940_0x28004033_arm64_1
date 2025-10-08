package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class WeworkRoomUpgradeResultUI extends MMActivity {

    /* renamed from: e */
    public String f61068e;

    /* renamed from: f */
    public int f61069f;

    /* renamed from: g */
    public String f61070g;

    /* renamed from: h */
    public ArrayList f61071h;

    /* renamed from: i */
    public ArrayList f61072i;

    /* renamed from: m */
    public ImageView f61073m;

    /* renamed from: n */
    public TextView f61074n;

    /* renamed from: o */
    public RecyclerView f61075o;

    /* renamed from: p */
    public Button f61076p;

    /* renamed from: q */
    public Button f61077q;

    /* renamed from: r */
    public LinearLayoutManager f61078r;

    /* renamed from: s */
    public gc f61079s;

    public static void K6(Context context) {
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WeworkRoomUpgradeResultUI", "gotoWeWork context null", null);
            return;
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse("wxwork://jump"));
        intent.setPackage("com.tencent.wework");
        intent.setFlags(268435456);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/chatroom/ui/WeworkRoomUpgradeResultUI", "gotoWeWork", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/chatroom/ui/WeworkRoomUpgradeResultUI", "gotoWeWork", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d_f;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.c));
        setBackGroundColorResource(R.color.c);
        setMMTitle("");
        if (getSupportActionBar() != null) {
            getSupportActionBar().o();
        }
        this.f61073m = (ImageView) findViewById(R.id.h5n);
        this.f61074n = (TextView) findViewById(R.id.ci1);
        this.f61075o = (RecyclerView) findViewById(R.id.a5b);
        this.f61076p = (Button) findViewById(R.id.g6_);
        this.f61077q = (Button) findViewById(R.id.gsu);
        if (this.f61069f != 3) {
            ((TextView) findViewById(R.id.ch1)).setText(this.f61070g);
            this.f61075o.setVisibility(8);
            this.f61076p.setVisibility(0);
            this.f61077q.setVisibility(8);
            this.f61076p.setOnClickListener(new fc(this));
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f61073m.getLayoutParams();
        layoutParams.topMargin = is4.a.b(this, 48);
        this.f61073m.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f61074n.getLayoutParams();
        layoutParams2.topMargin = is4.a.b(this, 16);
        this.f61074n.setLayoutParams(layoutParams2);
        View viewFindViewById = findViewById(R.id.ch1);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/chatroom/ui/WeworkRoomUpgradeResultUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/chatroom/ui/WeworkRoomUpgradeResultUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f61075o.setVisibility(0);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        this.f61078r = linearLayoutManager;
        linearLayoutManager.Q(1);
        this.f61075o.setLayoutManager(this.f61078r);
        this.f61075o.N(new g4(getContext(), 0.5f, 56.0f));
        gc gcVar = new gc(getContext(), this.f61071h, this.f61072i);
        this.f61079s = gcVar;
        this.f61075o.setAdapter(gcVar);
        this.f61079s.notifyDataSetChanged();
        this.f61076p.setVisibility(8);
        this.f61077q.setVisibility(0);
        this.f61077q.setOnClickListener(new ec(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("");
        this.f61068e = getIntent().getStringExtra("RoomInfo_Id");
        boolean z16 = false;
        int intExtra = getIntent().getIntExtra("upgrade_openim_room_from_scene", 0);
        this.f61069f = intExtra;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeworkRoomUpgradeResultUI", "mFromScene:%s", Integer.valueOf(intExtra));
        if (this.f61069f == 3 || !com.tencent.mm.sdk.platformtools.x8.K0(this.f61068e)) {
            this.f61070g = getIntent().getStringExtra("popup_wording");
            this.f61071h = getIntent().getStringArrayListExtra("wework_upgrade_success_list");
            this.f61072i = getIntent().getStringArrayListExtra("wework_upgrade_fail_list");
            z16 = true;
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WeworkRoomUpgradeResultUI", "mRoomId is null", null);
            finish();
        }
        if (z16) {
            initView();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }
}
