package com.tencent.mm.plugin.nearby.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes9.dex */
public class NearbyFriendsIntroUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.g0 f143259e = null;

    /* renamed from: f, reason: collision with root package name */
    public View f143260f;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c67;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f143260f = View.inflate(this, R.layout.bpr, null);
        ((Button) findViewById(R.id.k5n)).setOnClickListener(new q(this));
        ((vf2.k) ((dc5.g) bv4.n0.c(dc5.g.class))).ma(13L);
        setBackBtn(new r(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.h6j);
        initView();
        kq1.a aVar = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.NearbyPersonFragment);
        aVar.sd(this, qq1.a.PeopleNearby);
        aVar.ae(this, 40, 24184);
    }
}
