package com.tencent.mm.plugin.search.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.xweb.WebView;
import com.tencent.xweb.f1;
import es2.o;
import es2.p;
import es2.x;
import fs2.u;
import g94.m;
import h94.v;
import java.util.Calendar;
import oo3.a;
import oo3.c;
import oo3.d;

/* loaded from: classes9.dex */
public class FTSInfoUI extends MMActivity implements x {

    /* renamed from: e, reason: collision with root package name */
    public Button f150671e;

    /* renamed from: f, reason: collision with root package name */
    public Button f150672f;

    /* renamed from: g, reason: collision with root package name */
    public Button f150673g;

    /* renamed from: h, reason: collision with root package name */
    public Button f150674h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f150675i;

    /* renamed from: m, reason: collision with root package name */
    public r3 f150676m;

    /* renamed from: n, reason: collision with root package name */
    public final View.OnClickListener f150677n = new d(this);

    public static long K6() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    @Override // es2.x
    public void H0(u uVar) {
        r3 r3Var = this.f150676m;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        StringBuffer stringBuffer = new StringBuffer();
        StringBuilder sb6 = new StringBuilder("[DBSize]=");
        o oVar = p.f223686b;
        sb6.append(x8.g0(oVar.f223680a * 1048576));
        stringBuffer.append(sb6.toString());
        stringBuffer.append("\n");
        stringBuffer.append("[WXContact]=" + oVar.f223681b);
        stringBuffer.append("\n");
        stringBuffer.append("[WXChatroom]=" + oVar.f223682c);
        stringBuffer.append("\n");
        stringBuffer.append("[Favorite]=" + oVar.f223684e);
        stringBuffer.append("\n");
        stringBuffer.append("[Message]=" + oVar.f223683d);
        stringBuffer.append("\n");
        stringBuffer.append("[WebSearchH5Version]=" + o1.a(0));
        stringBuffer.append("\n");
        stringBuffer.append("[TopStoryH5Version]=" + o1.a(1));
        stringBuffer.append("\n");
        stringBuffer.append("[WxAppH5Version]=" + o1.a(3));
        stringBuffer.append("\n");
        stringBuffer.append("[BoxH5Version]=" + o1.a(2));
        stringBuffer.append("\n");
        StringBuilder sb7 = new StringBuilder("[TopStoryWebViewCore]=");
        ((m) ((v) n0.c(v.class))).getClass();
        f1 f1Var = WebView.f204177m;
        sb7.append(f1.WV_KIND_PINUS);
        stringBuffer.append(sb7.toString());
        stringBuffer.append("\n");
        stringBuffer.append("[PardusH5Version]=" + o1.a(5));
        stringBuffer.append("\n");
        this.f150675i.setText(stringBuffer.toString());
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bcb;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.fge);
        setBackBtn(new a(this));
        this.f150671e = (Button) findViewById(R.id.f41789hc5);
        this.f150675i = (TextView) findViewById(R.id.hcv);
        this.f150671e.setOnClickListener(new c(this));
        this.f150672f = (Button) findViewById(R.id.l5c);
        this.f150673g = (Button) findViewById(R.id.l5e);
        this.f150674h = (Button) findViewById(R.id.l5d);
        this.f150672f.setTag(1);
        this.f150673g.setTag(2);
        this.f150674h.setTag(3);
        Button button = this.f150672f;
        View.OnClickListener onClickListener = this.f150677n;
        button.setOnClickListener(onClickListener);
        this.f150673g.setOnClickListener(onClickListener);
        this.f150674h.setOnClickListener(onClickListener);
    }
}
