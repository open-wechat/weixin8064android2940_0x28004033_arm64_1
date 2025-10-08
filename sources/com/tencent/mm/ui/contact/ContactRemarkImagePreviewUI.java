package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.SpinnerAdapter;
import com.tencent.mm.R;
import com.tencent.mm.ui.tools.MMGestureGallery;
import com.tencent.mm.ui.vas.VASActivity;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class ContactRemarkImagePreviewUI extends VASActivity {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f193429p = 0;

    /* renamed from: e, reason: collision with root package name */
    public MMGestureGallery f193430e;

    /* renamed from: f, reason: collision with root package name */
    public View f193431f;

    /* renamed from: g, reason: collision with root package name */
    public String f193432g;

    /* renamed from: h, reason: collision with root package name */
    public ArrayList f193433h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f193434i;

    /* renamed from: m, reason: collision with root package name */
    public int f193435m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f193436n = false;

    /* renamed from: o, reason: collision with root package name */
    public p1 f193437o;

    public final void L6() {
        if (this.f193436n) {
            Intent intent = new Intent();
            intent.putExtra("response_delete", true);
            intent.putExtra("remark_image_path", this.f193433h);
            setResult(-1, intent);
        }
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a2m;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f193431f = findViewById(R.id.cgc);
        this.f193430e = (MMGestureGallery) findViewById(R.id.ghs);
        setMMTitle(R.string.gy5);
        setActionbarColor(getContext().getResources().getColor(R.color.BW_0));
        setNavigationbarColor(getContext().getResources().getColor(R.color.BW_0));
        this.f193430e.setVerticalFadingEdgeEnabled(false);
        this.f193430e.setHorizontalFadingEdgeEnabled(false);
        boolean z16 = com.tencent.mm.sdk.platformtools.l1.f182313a;
        p1 p1Var = new p1(this);
        this.f193437o = p1Var;
        p1Var.f194139d = this.f193433h;
        this.f193430e.setAdapter((SpinnerAdapter) p1Var);
        this.f193430e.setSelection(this.f193435m);
        this.f193430e.setOnItemClickListener(new o1(this));
        addIconOptionMenu(0, R.raw.actionbar_icon_dark_more, new m1(this));
        setBackBtn(new n1(this));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f193432g = getIntent().getStringExtra("Contact_User");
        this.f193433h = getIntent().getStringArrayListExtra("remark_image_path");
        getIntent().getBooleanExtra("view_temp_remark_image", false);
        this.f193434i = getIntent().getBooleanExtra("view_only", false);
        this.f193435m = getIntent().getIntExtra("selected_item", 0);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f193432g)) {
            finish();
        } else {
            initView();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        L6();
        return true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }
}
