package qs1;

import android.widget.Button;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader.model.m0;
import com.tencent.mm.plugin.downloader.ui.GameCloudAppDownloadUI;
import gx.p1;
import hx.i1;
import hx.q1;
import java.util.Arrays;

/* loaded from: classes9.dex */
public final class a0 implements i1 {

    /* renamed from: a */
    public final /* synthetic */ GameCloudAppDownloadUI f339460a;

    public a0(GameCloudAppDownloadUI gameCloudAppDownloadUI) {
        this.f339460a = gameCloudAppDownloadUI;
    }

    @Override // hx.i1
    public final void P(int i16, long j16) {
        GameCloudAppDownloadUI gameCloudAppDownloadUI = this.f339460a;
        if (gameCloudAppDownloadUI.f91860g == j16) {
            ((p1) ((q1) n0.c(q1.class))).getClass();
            os1.a aVarC = m0.c(j16);
            switch (i16) {
                case 1:
                    gameCloudAppDownloadUI.N6().f272315k.setVisibility(0);
                    gameCloudAppDownloadUI.N6().f272306b.setText(gameCloudAppDownloadUI.getString(R.string.m9y, Integer.valueOf((int) ((aVarC.field_downloadedSize / aVarC.field_totalSize) * 100))));
                    gameCloudAppDownloadUI.N6().f272306b.setOnClickListener(new q(gameCloudAppDownloadUI, j16));
                    break;
                case 2:
                    gameCloudAppDownloadUI.N6().f272306b.setText(gameCloudAppDownloadUI.getString(R.string.lp4));
                    gameCloudAppDownloadUI.N6().f272306b.setOnClickListener(new w(gameCloudAppDownloadUI, j16));
                    break;
                case 3:
                    gameCloudAppDownloadUI.N6().f272315k.setVisibility(8);
                    gameCloudAppDownloadUI.N6().f272306b.setText(gameCloudAppDownloadUI.getString(R.string.flg));
                    gameCloudAppDownloadUI.N6().f272306b.setOnClickListener(new x(j16, gameCloudAppDownloadUI));
                    break;
                case 4:
                    Button button = gameCloudAppDownloadUI.N6().f272306b;
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(gameCloudAppDownloadUI.getString(R.string.flz));
                    String str = String.format("(%.1fMB)", Arrays.copyOf(new Object[]{Float.valueOf(aVarC.field_totalSize / 1048576)}, 1));
                    kotlin.jvm.internal.o.f(str, "format(...)");
                    sb6.append(str);
                    button.setText(sb6.toString());
                    gameCloudAppDownloadUI.N6().f272306b.setOnClickListener(new t(gameCloudAppDownloadUI));
                    break;
                case 5:
                    gameCloudAppDownloadUI.N6().f272306b.setText(gameCloudAppDownloadUI.getString(R.string.ceh));
                    gameCloudAppDownloadUI.N6().f272306b.setOnClickListener(new u(gameCloudAppDownloadUI));
                    break;
                case 6:
                    gameCloudAppDownloadUI.N6().f272306b.setText(gameCloudAppDownloadUI.getString(R.string.m9y, Integer.valueOf((int) ((aVarC.field_downloadedSize / aVarC.field_totalSize) * 100))));
                    gameCloudAppDownloadUI.N6().f272306b.setOnClickListener(new s(gameCloudAppDownloadUI, j16));
                    break;
                case 8:
                    gameCloudAppDownloadUI.N6().f272315k.setVisibility(8);
                    gameCloudAppDownloadUI.N6().f272306b.setText(gameCloudAppDownloadUI.getString(R.string.m7e));
                    break;
                case 9:
                    gameCloudAppDownloadUI.N6().f272315k.setVisibility(8);
                    gameCloudAppDownloadUI.N6().f272306b.setText(gameCloudAppDownloadUI.getString(R.string.flh));
                    gameCloudAppDownloadUI.N6().f272306b.setOnClickListener(new z(gameCloudAppDownloadUI, aVarC));
                    break;
            }
        }
    }
}
