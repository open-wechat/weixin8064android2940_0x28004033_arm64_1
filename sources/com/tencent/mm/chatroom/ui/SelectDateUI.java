package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.os.Bundle;
import android.transition.Transition;
import android.transition.TransitionInflater;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.HashMap;

/* loaded from: classes12.dex */
public class SelectDateUI extends MMActivity implements gm.a {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f61018p = 0;

    /* renamed from: e, reason: collision with root package name */
    public DayPickerView f61019e;

    /* renamed from: f, reason: collision with root package name */
    public String f61020f;

    /* renamed from: g, reason: collision with root package name */
    public HashMap f61021g;

    /* renamed from: h, reason: collision with root package name */
    public long f61022h = -1;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.sdk.platformtools.q3 f61023i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f61024m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f61025n;

    /* renamed from: o, reason: collision with root package name */
    public RelativeLayout f61026o;

    public final int[] K6() {
        bc bcVar = (bc) this.f61019e.getChildAt(0);
        if (bcVar != null) {
            return new int[]{bcVar.I, bcVar.D + 1};
        }
        return null;
    }

    public void L6(km.a aVar) {
        if (aVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SelectDateUI", "null == calendarDay", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectDateUI", "Day Selected timestamp:%s day:%s month:%s year:%s", Long.valueOf(aVar.f291347e), Integer.valueOf(aVar.f291344b), Integer.valueOf(aVar.f291345c), Integer.valueOf(aVar.f291346d));
        long j16 = aVar.f291348f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectDateUI", "[goToChattingUI] msgLocalId:%s", Long.valueOf(j16));
        oq4.l.u(this, ".ui.chatting.ChattingUI", new Intent().putExtra("Chat_User", this.f61020f).putExtra("finish_direct", true).putExtra("from_date_search", true).putExtra("msg_local_id", j16), null);
        if (com.tencent.mm.storage.d3.F4(this.f61020f)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27229, 1, 4, "", 0, 0, Long.valueOf(aVar.f291347e / 1000));
        }
    }

    public void M6(int i16, int i17) {
        this.f61025n.setText(getString(R.string.nb7, Integer.valueOf(i16), Integer.valueOf(i17)));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cjn;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Transition transitionInflateTransition = TransitionInflater.from(this).inflateTransition(android.R.transition.fade);
        transitionInflateTransition.excludeTarget(getWindow().getDecorView().findViewById(R.id.f39176ei), true);
        transitionInflateTransition.excludeTarget(android.R.id.statusBarBackground, true);
        getWindow().setEnterTransition(transitionInflateTransition);
        setMMTitle(R.string.ic9);
        this.f61026o = (RelativeLayout) findViewById(R.id.u1r);
        this.f61019e = (DayPickerView) findViewById(R.id.kvr);
        this.f61025n = (TextView) findViewById(R.id.thd);
        this.f61024m = (TextView) findViewById(R.id.mf6);
        this.f61021g = new HashMap();
        this.f61023i = new com.tencent.mm.sdk.platformtools.q3(getMainLooper());
        this.f61020f = getIntent().getStringExtra("detail_username");
        this.f61019e.setScrolledCallback(new z9(this));
        ot4.d.b(new ba(this), "prepare_data");
        setBackBtn(new ca(this));
        this.f61026o.setOnClickListener(new da(this));
    }
}
