package com.tencent.mm.plugin.teenmode.ui;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;
import java.util.Collections;

@p55.d(0)
/* loaded from: classes7.dex */
public class SettingsTeenModeIntro extends MMActivity {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f162945i = 0;

    /* renamed from: e, reason: collision with root package name */
    public Button f162946e;

    /* renamed from: f, reason: collision with root package name */
    public CheckBox f162947f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f162948g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f162949h;

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return nt0.b2.X() ? R.layout.ebg : R.layout.cm7;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        boolean booleanExtra = getIntent().getBooleanExtra("IntentKey_ForceDisplay", false);
        o44.x.f316525b = booleanExtra;
        if (booleanExtra) {
            setBackBtnVisible(false);
            if (getSwipeBackLayout() != null) {
                getSwipeBackLayout().setEnableGesture(false);
            }
        }
        String stringExtra = getIntent().getStringExtra("IntentKey_DeadlineWord");
        if (nt0.b2.X() && !x8.K0(stringExtra)) {
            View viewFindViewById = findViewById(R.id.tzb);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeIntro", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeIntro", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            TextView textView = (TextView) findViewById(R.id.tzc);
            if (textView != null) {
                textView.setText(stringExtra);
            }
        }
        this.f162949h = (TextView) findViewById(R.id.odf);
        String stringExtra2 = getIntent().getStringExtra("IntentKey_Title");
        sj.b(this.f162949h);
        if (!x8.K0(stringExtra2)) {
            this.f162949h.setText(stringExtra2);
        }
        Button button = (Button) findViewById(R.id.nzr);
        this.f162946e = button;
        button.setEnabled(false);
        this.f162946e.setOnClickListener(new k3(this));
        CheckBox checkBox = (CheckBox) findViewById(R.id.hun);
        this.f162947f = checkBox;
        checkBox.post(new m3(this));
        this.f162947f.setOnCheckedChangeListener(new n3(this));
        String string = getString(R.string.jrr);
        String string2 = getString(R.string.jrs);
        int iLastIndexOf = string.lastIndexOf(string2);
        if (iLastIndexOf < 0) {
            return;
        }
        int length = string2.length() + iLastIndexOf;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        spannableStringBuilder.setSpan(new o3(this, 1, null), iLastIndexOf, length, 18);
        TextView textView2 = (TextView) findViewById(R.id.huo);
        this.f162948g = textView2;
        textView2.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(this));
        this.f162948g.setClickable(true);
        this.f162948g.setText(spannableStringBuilder);
        setBackBtn(new p3(this), getIntent().getIntExtra("IntentKey_BackIconRes", 0));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (o44.x.f316525b) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("");
        initView();
    }

    @Override // android.view.Window.Callback
    public void onPointerCaptureChanged(boolean z16) {
    }
}
