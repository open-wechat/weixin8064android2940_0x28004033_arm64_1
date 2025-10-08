package qs1;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader.model.CloudGameAppInfo;
import com.tencent.mm.plugin.downloader.model.CloudGameAppInfoWrapper;
import com.tencent.mm.plugin.downloader.model.m0;
import com.tencent.mm.plugin.downloader.ui.GameCloudAppDownloadUI;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.vfs.w6;
import java.util.Arrays;
import kotlin.jvm.internal.h0;

/* loaded from: classes9.dex */
public final class b0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ GameCloudAppDownloadUI f339461d;

    /* renamed from: e */
    public final /* synthetic */ h0 f339462e;

    public b0(GameCloudAppDownloadUI gameCloudAppDownloadUI, h0 h0Var) {
        this.f339461d = gameCloudAppDownloadUI;
        this.f339462e = h0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        os1.a aVarD;
        oh5.l lVar;
        int iA;
        CloudGameAppInfoWrapper cloudGameAppInfoWrapper = (CloudGameAppInfoWrapper) this.f339462e.f292782d;
        int i16 = GameCloudAppDownloadUI.f91857n;
        GameCloudAppDownloadUI gameCloudAppDownloadUI = this.f339461d;
        o3 o3Var = new o3(gameCloudAppDownloadUI.getContext(), 0, 0, false, false);
        o3Var.l(new d0(gameCloudAppDownloadUI, cloudGameAppInfoWrapper));
        is1.a aVarN6 = gameCloudAppDownloadUI.N6();
        kotlin.jvm.internal.o.f(aVarN6, "<get-binding>(...)");
        aVarN6.f272317m.setText(cloudGameAppInfoWrapper.f91573h.f91554d);
        CloudGameAppInfo cloudGameAppInfo = cloudGameAppInfoWrapper.f91573h;
        String str = cloudGameAppInfo.f91555e;
        if (str == null) {
            str = "";
        }
        fj0.a aVar = fj0.e.f229622b;
        MMRoundCornerImageView ivCloudAppIcon = aVarN6.f272314j;
        kotlin.jvm.internal.o.f(ivCloudAppIcon, "ivCloudAppIcon");
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        aVar.c(str, ivCloudAppIcon, fVar.a());
        int i17 = cloudGameAppInfoWrapper.f91572g;
        TextView textView = aVarN6.f272320p;
        if (i17 == 2) {
            textView.setText(gameCloudAppDownloadUI.getText(R.string.m_1));
        } else {
            textView.setText(gameCloudAppDownloadUI.getText(R.string.m_2));
        }
        CharSequence text = gameCloudAppDownloadUI.getText(R.string.m9x);
        Button button = aVarN6.f272307c;
        button.setText(text);
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = lk.a(gameCloudAppDownloadUI.getContext(), 40);
        textView.setLayoutParams(marginLayoutParams);
        button.setOnClickListener(new g(gameCloudAppDownloadUI, cloudGameAppInfoWrapper, o3Var));
        h hVar = new h(gameCloudAppDownloadUI, cloudGameAppInfoWrapper, o3Var);
        ImageView imageView = aVarN6.f272313i;
        imageView.setOnClickListener(hVar);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            if (oj.C()) {
                Object obj = u3.j.f369215a;
                iA = u3.f.a(gameCloudAppDownloadUI, R.color.aaz);
            } else {
                Object obj2 = u3.j.f369215a;
                iA = u3.f.a(gameCloudAppDownloadUI, R.color.f7);
            }
            gk.f(drawable, iA);
            imageView.setImageDrawable(drawable);
        }
        i iVar = new i(aVarN6);
        Button button2 = aVarN6.f272306b;
        button2.post(iVar);
        String str2 = cloudGameAppInfoWrapper.f91569d;
        boolean z16 = !(str2 == null || str2.length() == 0);
        TextView textView2 = aVarN6.f272318n;
        LinearLayout linearLayout = aVarN6.f272309e;
        TextView textView3 = aVarN6.f272319o;
        if (z16) {
            imageView.setVisibility(8);
            textView3.setText(gameCloudAppDownloadUI.getText(R.string.m9z));
            textView3.setTextSize(15.0f);
            textView3.setTextColor(gameCloudAppDownloadUI.getContext().getResources().getColor(R.color.FG_1));
            textView2.setVisibility(8);
            aVarN6.f272311g.setVisibility(8);
            button2.setVisibility(8);
            button.setVisibility(8);
            linearLayout.setVisibility(0);
            aVarN6.f272310f.setOnClickListener(new j(gameCloudAppDownloadUI, cloudGameAppInfoWrapper, o3Var));
            aVarN6.f272308d.setOnClickListener(new k(gameCloudAppDownloadUI, cloudGameAppInfoWrapper, o3Var));
        } else {
            linearLayout.setVisibility(8);
            textView3.setText(String.valueOf(cloudGameAppInfo.f91558h));
            textView2.setText(String.valueOf(cloudGameAppInfo.f91560m));
            aVarN6.f272322r.setOnClickListener(new l(gameCloudAppDownloadUI, cloudGameAppInfoWrapper));
            aVarN6.f272321q.setOnClickListener(new m(gameCloudAppDownloadUI, cloudGameAppInfoWrapper));
            aVarN6.f272316l.setOnClickListener(new n(gameCloudAppDownloadUI, cloudGameAppInfoWrapper));
            String str3 = cloudGameAppInfo.f91556f;
            if ((str3 == null || str3.length() == 0) || (aVarD = m0.d(str3)) == null) {
                lVar = new oh5.l(Boolean.FALSE, null);
            } else {
                lVar = w6.k(aVarD.field_filePath) ? new oh5.l(Boolean.TRUE, aVarD) : new oh5.l(Boolean.FALSE, aVarD);
            }
            boolean zBooleanValue = ((Boolean) lVar.f319907d).booleanValue();
            os1.a aVar2 = (os1.a) lVar.f319908e;
            aVarN6.f272312h.setOnClickListener(new o(aVarN6));
            if (zBooleanValue) {
                button2.setText(gameCloudAppDownloadUI.getString(R.string.flg));
            } else {
                if (aVar2 != null) {
                    int i18 = aVar2.field_status;
                    if (1 <= i18 && i18 < 4) {
                        long j16 = aVar2.field_downloadId;
                        gameCloudAppDownloadUI.f91860g = j16;
                        ((a0) gameCloudAppDownloadUI.f91863m).P(i18, j16);
                    }
                }
                StringBuilder sb6 = new StringBuilder();
                sb6.append(gameCloudAppDownloadUI.getString(R.string.flz));
                String str4 = String.format("(%.1fMB)", Arrays.copyOf(new Object[]{Float.valueOf(cloudGameAppInfo.f91564q / 1048576)}, 1));
                kotlin.jvm.internal.o.f(str4, "format(...)");
                sb6.append(str4);
                button2.setText(sb6.toString());
            }
            button2.setOnClickListener(new f(zBooleanValue, aVar2, cloudGameAppInfoWrapper, gameCloudAppDownloadUI));
        }
        o3Var.k(gameCloudAppDownloadUI.N6().f272305a, 0, 0);
        o3Var.A();
        rs1.s.f348964a.c(1L, cloudGameAppInfoWrapper.f91570e, cloudGameAppInfo.f91556f, cloudGameAppInfoWrapper.f91571f);
    }
}
