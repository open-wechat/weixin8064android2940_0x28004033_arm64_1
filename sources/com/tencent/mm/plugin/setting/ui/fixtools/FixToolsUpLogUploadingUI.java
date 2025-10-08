package com.tencent.mm.plugin.setting.ui.fixtools;

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMWizardActivity;
import lp3.m;
import pp3.n;
import pp3.q;
import pp3.r;
import pp3.s;
import tw4.a;

@a(3)
/* loaded from: classes10.dex */
public class FixToolsUpLogUploadingUI extends MMWizardActivity {

    /* renamed from: r */
    public static final /* synthetic */ int f150698r = 0;

    /* renamed from: g */
    public Button f150700g;

    /* renamed from: h */
    public Button f150701h;

    /* renamed from: i */
    public TextView f150702i;

    /* renamed from: m */
    public ImageView f150703m;

    /* renamed from: n */
    public TextView f150704n;

    /* renamed from: o */
    public ProgressBar f150705o;

    /* renamed from: p */
    public TextView f150706p;

    /* renamed from: f */
    public boolean f150699f = false;

    /* renamed from: q */
    public final m f150707q = new s(this);

    public final String Q6(long j16) {
        return j16 < 0 ? "-" : j16 < 1024 ? String.format("%s B", Long.valueOf(j16)) : j16 < 1048576 ? String.format("%.1f KB", Float.valueOf(j16 / 1024.0f)) : j16 < 1073741824 ? String.format("%.1f MB", Float.valueOf(j16 / 1048576.0f)) : String.format("%.1f GB", Float.valueOf(j16 / 1.0737418E9f));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ban;
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent().getExtras() == null || !getIntent().getExtras().getBoolean("MMWizardActivity.WIZARD_ROOT_KILLSELF", false)) {
            setMMTitle(R.string.fa9);
            this.f150702i = (TextView) findViewById(R.id.g7e);
            this.f150703m = (ImageView) findViewById(R.id.g7_);
            this.f150700g = (Button) findViewById(R.id.g79);
            this.f150701h = (Button) findViewById(R.id.g75);
            this.f150705o = (ProgressBar) findViewById(R.id.g7a);
            this.f150706p = (TextView) findViewById(R.id.g7c);
            this.f150704n = (TextView) findViewById(R.id.g7b);
            this.f150703m.setImageResource(R.raw.fix_tools_uplog);
            this.f150702i.setText(R.string.fai);
            this.f150700g.setOnClickListener(new n(this));
            this.f150701h.setOnClickListener(new q(this));
            setBackBtn(new r(this));
            this.f150705o.setVisibility(0);
            this.f150706p.setVisibility(0);
            this.f150700g.setVisibility(8);
            this.f150701h.setVisibility(0);
            lp3.n.a().c(this.f150707q, getIntent().getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_DATE), getIntent().getStringExtra("begin_hour"), getIntent().getStringExtra("end_hour"), x8.u1(getIntent().getStringExtra("KEY_CCNUM"), ""), x8.u1(getIntent().getStringExtra("KEY_PHONENUM"), ""));
            lp3.n nVarA = lp3.n.a();
            String[] strArr = {nVarA.f299130b, nVarA.f299131c, nVarA.f299132d};
            if (strArr[0] == null || strArr[1] == null || strArr[2] == null) {
                return;
            }
            this.f150704n.setVisibility(0);
            String str = strArr[0];
            int length = str.length();
            if (length >= 8) {
                int i16 = length - 4;
                String strSubstring = strArr[0].substring(length - 8, i16);
                int i17 = length - 2;
                str = String.format("%s.%s.%s", strSubstring, strArr[0].substring(i16, i17), strArr[0].substring(i17));
            }
            this.f150704n.setText(String.format("%s %s~%s", str, strArr[1], strArr[2]));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        N6(1);
        return true;
    }
}
