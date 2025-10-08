package com.tencent.mm.plugin.brandservice.ui.userinfo.ui;

import android.graphics.Paint;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.ui.MMActivity;
import kotlin.Metadata;
import pb3.t0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/brandservice/ui/userinfo/ui/BrandServiceUserInfoManageUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "com/tencent/mm/plugin/brandservice/ui/userinfo/ui/j", "plugin-brandservice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class BrandServiceUserInfoManageUI extends MMActivity {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f89184i = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f89185e = 251658241;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f89186f = oh5.h.a(new l(this));

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f89187g = oh5.h.a(new k(this));

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f89188h = oh5.h.a(p.f89212d);

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44352o5;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f89185e = getIntent().getIntExtra("intent_service_type", 251658241);
        setMMTitle("");
        setBackBtn(new m(this));
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.f35332c));
        TextView textView = (TextView) findViewById(R.id.j9_);
        TextPaint paint = textView != null ? textView.getPaint() : null;
        if (paint != null) {
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
        }
        TextPaint paint2 = textView != null ? textView.getPaint() : null;
        if (paint2 != null) {
            paint2.setStrokeWidth(0.8f);
        }
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.f40163ax0);
        View viewFindViewById = findViewById(R.id.f40164ax1);
        View viewFindViewById2 = findViewById(R.id.awz);
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.awt);
        oh5.g gVar = this.f89187g;
        ((t0) ((oh5.n) gVar).getValue()).A = (o) ((oh5.n) this.f89188h).getValue();
        recyclerView.setAdapter((t0) ((oh5.n) gVar).getValue());
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        ((MvvmList) ((oh5.n) this.f89186f).getValue()).f143245u.observe(this, new n(this, recyclerView, viewFindViewById, viewFindViewById2, progressBar));
        if (this.f89185e == 1) {
            ((TextView) findViewById(R.id.j9_)).setText(getString(R.string.n5c));
            ((TextView) findViewById(R.id.awy)).setText(getString(R.string.n5a));
        }
    }
}
