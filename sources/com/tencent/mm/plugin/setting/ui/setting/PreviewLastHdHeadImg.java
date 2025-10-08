package com.tencent.mm.plugin.setting.ui.setting;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes3.dex */
public class PreviewLastHdHeadImg extends MMActivity implements View.OnClickListener {

    /* renamed from: m */
    public static final /* synthetic */ int f150792m = 0;

    /* renamed from: e */
    public ImageView f150793e;

    /* renamed from: f */
    public Bitmap f150794f;

    /* renamed from: g */
    public TextView f150795g;

    /* renamed from: h */
    public String f150796h;

    /* renamed from: i */
    public String f150797i;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bid;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.irs);
        setActionbarColor(getResources().getColor(R.color.a9e));
        setNavigationbarColor(getResources().getColor(R.color.BW_0));
        this.f150796h = nt0.w1.s();
        this.f150797i = getIntent().getStringExtra("last_avatar_path");
        this.f150793e = (ImageView) findViewById(R.id.gxr);
        this.f150794f = com.tencent.mm.sdk.platformtools.x.d0(this.f150797i);
        this.f150795g = (TextView) findViewById(R.id.ou6);
        this.f150793e.setImageBitmap(this.f150794f);
        this.f150795g.setOnClickListener(this);
        addIconOptionMenu(0, R.raw.icons_outlined_more, new d3(this));
        setBackBtn(new e3(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0067  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(android.view.View r12) {
        /*
            r11 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/setting/ui/setting/PreviewLastHdHeadImg"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r12)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r11
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            android.content.Intent r12 = r11.getIntent()
            java.lang.String r0 = "CropImage_OutputPath"
            java.lang.String r12 = r12.getStringExtra(r0)
            java.lang.String r1 = "(Landroid/view/View;)V"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "android/view/View$OnClickListener"
            java.lang.String r4 = "com/tencent/mm/plugin/setting/ui/setting/PreviewLastHdHeadImg"
            r5 = 0
            if (r12 == 0) goto L7f
            android.graphics.Bitmap r6 = r11.f150794f
            java.lang.String r7 = ""
            boolean r8 = r12.equals(r7)
            if (r8 != 0) goto L64
            android.graphics.Bitmap$CompressFormat r8 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.lang.Exception -> L45
            r9 = 100
            r10 = 1
            com.tencent.mm.sdk.platformtools.x.z0(r6, r9, r8, r12, r10)     // Catch: java.lang.Exception -> L45
            goto L65
        L45:
            r6 = move-exception
            java.lang.Object[] r8 = new java.lang.Object[r5]
            java.lang.String r9 = "MicroMsg.PreviewLastHdHeadImg"
            com.tencent.mm.sdk.platformtools.m2.n(r9, r6, r7, r8)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "saveBitmapToImage failed:"
            r7.<init>(r8)
            java.lang.String r6 = r6.toString()
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            r7 = 0
            com.tencent.mm.sdk.platformtools.m2.e(r9, r6, r7)
        L64:
            r10 = r5
        L65:
            if (r10 == 0) goto L7f
            android.content.Intent r6 = new android.content.Intent
            r6.<init>()
            r6.putExtra(r0, r12)
            java.lang.String r12 = "CropImage_NeedCompress"
            r6.putExtra(r12, r5)
            r12 = -1
            r11.setResult(r12, r6)
            r11.finish()
            ie0.a.h(r11, r4, r3, r2, r1)
            return
        L7f:
            r11.setResult(r5)
            r11.finish()
            ie0.a.h(r11, r4, r3, r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.PreviewLastHdHeadImg.onClick(android.view.View):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        customfixStatusbar(true);
        super.onCreate(bundle);
        getWindow().getDecorView().setSystemUiVisibility(1280);
        initView();
    }
}
