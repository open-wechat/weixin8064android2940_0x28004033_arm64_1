package com.tencent.mm.plugin.voip.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.voip.model.VoipScoreState;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.g0;
import com.tencent.mm.ui.widget.dialog.r1;

@tw4.a(3)
/* loaded from: classes13.dex */
public class VoipScoreDialog extends MMActivity {

    /* renamed from: m */
    public static final /* synthetic */ int f167084m = 0;

    /* renamed from: e */
    public VoipScoreState f167085e;

    /* renamed from: f */
    public ViewGroup f167086f;

    /* renamed from: g */
    public final ImageView[] f167087g = new ImageView[5];

    /* renamed from: h */
    public g0 f167088h = null;

    /* renamed from: i */
    public int f167089i = 0;

    public static void K6(VoipScoreDialog voipScoreDialog, int i16) {
        af0.c.b("MicroMsg.VoipScoreDialog", "doScoreStat %s %s %s", Integer.valueOf(voipScoreDialog.f167089i), Integer.valueOf(i16), voipScoreDialog.f167085e);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15684, Integer.valueOf(voipScoreDialog.f167085e.f166259f), Long.valueOf(voipScoreDialog.f167085e.f166260g), Integer.valueOf(i16), Integer.valueOf(voipScoreDialog.f167089i), Integer.valueOf(voipScoreDialog.f167085e.f166258e), Long.valueOf(voipScoreDialog.f167085e.f166262i), Long.valueOf(voipScoreDialog.f167085e.f166261h));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d4t;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        VoipScoreState voipScoreState = (VoipScoreState) getIntent().getParcelableExtra("key_score_state");
        this.f167085e = voipScoreState;
        if (voipScoreState == null) {
            af0.c.a("MicroMsg.VoipScoreDialog", "onCreate error, scoreState is null", new Object[0]);
            finish();
            return;
        }
        ViewGroup viewGroup = (ViewGroup) View.inflate(this, R.layout.d4s, null);
        this.f167086f = viewGroup;
        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.man);
        ImageView[] imageViewArr = this.f167087g;
        imageViewArr[0] = imageView;
        imageViewArr[1] = (ImageView) this.f167086f.findViewById(R.id.mao);
        imageViewArr[2] = (ImageView) this.f167086f.findViewById(R.id.map);
        imageViewArr[3] = (ImageView) this.f167086f.findViewById(R.id.maq);
        imageViewArr[4] = (ImageView) this.f167086f.findViewById(R.id.mar);
        for (int i16 = 0; i16 < imageViewArr.length; i16++) {
            imageViewArr[i16].setOnClickListener(new q(this, i16));
        }
        r1 r1Var = new r1(this);
        r1Var.t(this.f167085e.f166257d);
        r1Var.d(this.f167086f);
        r1Var.n(getString(R.string.kd5));
        r1Var.l(new r(this));
        r1Var.a(false);
        r1Var.e(new s(this));
        g0 g0Var = r1Var.f198589c;
        this.f167088h = g0Var;
        if (g0Var != null) {
            g0Var.show();
        } else {
            finish();
        }
    }
}
