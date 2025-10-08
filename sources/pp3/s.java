package pp3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.setting.ui.fixtools.FixToolsUpLogUploadingUI;
import com.tencent.mm.sdk.platformtools.m2;
import lp3.m;

/* loaded from: classes10.dex */
public class s implements m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FixToolsUpLogUploadingUI f329675a;

    public s(FixToolsUpLogUploadingUI fixToolsUpLogUploadingUI) {
        this.f329675a = fixToolsUpLogUploadingUI;
    }

    @Override // lp3.m
    public void a(int i16, long j16, long j17, boolean z16) {
        m2.j("MicroMsg.FixToolsUpLogUploadingUI", "fixToolsUplogProgressCallback percent:%d", Integer.valueOf(i16));
        FixToolsUpLogUploadingUI fixToolsUpLogUploadingUI = this.f329675a;
        if (i16 < 0) {
            g0.INSTANCE.idkeyStat(873L, 18L, 1L, false);
            fixToolsUpLogUploadingUI.f150703m.setImageResource(R.raw.fix_tools_failed);
            fixToolsUpLogUploadingUI.f150702i.setText(R.string.fae);
            fixToolsUpLogUploadingUI.f150705o.setVisibility(8);
            fixToolsUpLogUploadingUI.f150706p.setVisibility(8);
            fixToolsUpLogUploadingUI.f150704n.setVisibility(4);
            fixToolsUpLogUploadingUI.f150700g.setVisibility(0);
            fixToolsUpLogUploadingUI.f150701h.setVisibility(8);
            return;
        }
        if (i16 >= 100) {
            g0.INSTANCE.idkeyStat(873L, 17L, 1L, false);
            fixToolsUpLogUploadingUI.f150703m.setImageResource(R.raw.fix_tools_finish);
            fixToolsUpLogUploadingUI.f150702i.setText(R.string.faf);
            fixToolsUpLogUploadingUI.f150705o.setVisibility(8);
            fixToolsUpLogUploadingUI.f150706p.setVisibility(8);
            fixToolsUpLogUploadingUI.f150704n.setVisibility(4);
            fixToolsUpLogUploadingUI.f150700g.setVisibility(0);
            fixToolsUpLogUploadingUI.f150701h.setVisibility(8);
            fixToolsUpLogUploadingUI.f150699f = true;
            return;
        }
        if (!z16) {
            fixToolsUpLogUploadingUI.f150705o.setProgress(i16);
            fixToolsUpLogUploadingUI.f150706p.setText(String.format("%s / %s", fixToolsUpLogUploadingUI.Q6(j17), fixToolsUpLogUploadingUI.Q6(j16)));
            return;
        }
        g0.INSTANCE.idkeyStat(873L, 19L, 1L, false);
        fixToolsUpLogUploadingUI.f150703m.setImageResource(R.raw.fix_tools_failed);
        fixToolsUpLogUploadingUI.f150702i.setText(R.string.faa);
        fixToolsUpLogUploadingUI.f150705o.setVisibility(8);
        fixToolsUpLogUploadingUI.f150706p.setVisibility(8);
        fixToolsUpLogUploadingUI.f150704n.setVisibility(4);
        fixToolsUpLogUploadingUI.f150700g.setVisibility(0);
        fixToolsUpLogUploadingUI.f150701h.setVisibility(8);
    }
}
