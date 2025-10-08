package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.tavkit.component.TAVPlayer;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import wq4.q64;
import wq4.q84;
import wq4.s84;

/* loaded from: classes4.dex */
public final class p1 extends b5 {
    public final MMActivity G0;
    public final int H0;
    public final q64 I0;
    public final q84 J0;
    public final View K0;
    public String L0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(MMActivity context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.G0 = context;
        this.H0 = TAVPlayer.VIDEO_PLAYER_WIDTH;
        this.I0 = new q64();
        this.J0 = new q84();
        this.K0 = c04.c.f18975a.b(context);
        this.L0 = "";
    }

    @Override // com.tencent.mm.plugin.sns.ui.b5, com.tencent.mm.plugin.sns.ui.z4
    public View b() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.BizCardWidget");
        new CdnImageView(this.G0, null).setUrl(this.f158094i);
        o1 o1Var = new o1(this);
        View view = this.K0;
        view.setOnClickListener(o1Var);
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.BizCardWidget");
        return view;
    }

    @Override // com.tencent.mm.plugin.sns.ui.b5, com.tencent.mm.plugin.sns.ui.z4
    public boolean h() {
        SnsMethodCalculate.markStartTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.BizCardWidget");
        if (((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).fa(this.f158094i) == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LinkWidget", "block for non thumb bitmap", null);
            SnsMethodCalculate.markEndTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.BizCardWidget");
            return false;
        }
        vu0.a aVarB = vu0.a.b();
        c04.c cVar = c04.c.f18975a;
        String Url = this.J0.f408102g;
        kotlin.jvm.internal.o.f(Url, "Url");
        Bitmap bitmapE = aVarB.e(cVar.c(Url));
        if (bitmapE == null || bitmapE.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LinkWidget", "block for non cover bitmap", null);
            SnsMethodCalculate.markEndTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.BizCardWidget");
            return false;
        }
        super.h();
        SnsMethodCalculate.markEndTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.BizCardWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.b5, com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public void i(Bundle bundle) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.BizCardWidget");
        super.i(bundle);
        Intent intent = this.G0.getIntent();
        String stringExtra = intent.getStringExtra("ksnsupload_bizstyle_username");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.L0 = stringExtra;
        String stringExtra2 = intent.getStringExtra("ksnsupload_bizstyle_cover_url");
        String str = stringExtra2 != null ? stringExtra2 : "";
        q84 q84Var = this.J0;
        q84Var.f408102g = str;
        s84 s84Var = new s84();
        s84Var.f409681d = intent.getIntExtra("ksnsupload_bizstyle_cover_width", 0);
        s84Var.f409682e = intent.getIntExtra("ksnsupload_bizstyle_cover_height", 0);
        q84Var.f408109p = s84Var;
        int intExtra = intent.getIntExtra("ksnsupload_bizstyle_pic_count", 0);
        q64 q64Var = this.I0;
        q64Var.f408056d = 8;
        q64Var.f408067r = intExtra;
        String stringExtra3 = intent.getStringExtra("Ksnsupload_title");
        c04.c cVar = c04.c.f18975a;
        View view = this.K0;
        String Url = q84Var.f408102g;
        kotlin.jvm.internal.o.f(Url, "Url");
        cVar.e(view, Url, s84Var.f409681d, s84Var.f409682e, this.L0, stringExtra3, intExtra);
        nt0.i2 i2VarC = nt0.k2.d().c(this.K, true);
        if (((ConcurrentHashMap) i2VarC.f314265a).isEmpty()) {
            i2VarC.i("_DATA_CENTER_ITEM_SHOW_TYPE", 8);
            i2VarC.i("_DATA_CENTER_BIZ_PIC_COUNT", Integer.valueOf(intExtra));
        }
        SnsMethodCalculate.markEndTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.BizCardWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.b5
    public void o(com.tencent.mm.plugin.sns.model.h8 h8Var) throws IOException {
        SnsMethodCalculate.markStartTimeMs("subCommit", "com.tencent.mm.plugin.sns.ui.BizCardWidget");
        super.o(h8Var);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(com.tencent.mm.plugin.sns.model.l4.ma());
        q84 q84Var = this.J0;
        String Url = q84Var.f408102g;
        kotlin.jvm.internal.o.f(Url, "Url");
        byte[] bytes = Url.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        sb6.append(rj.k.g(bytes));
        String string = sb6.toString();
        vu0.a aVarB = vu0.a.b();
        c04.c cVar = c04.c.f18975a;
        String Url2 = q84Var.f408102g;
        kotlin.jvm.internal.o.f(Url2, "Url");
        Bitmap bitmapE = aVarB.e(cVar.c(Url2));
        float width = bitmapE.getWidth();
        int i16 = this.H0;
        float fMin = Math.min(width / i16, bitmapE.getHeight() / i16);
        if (fMin > 1.01d) {
            Bitmap bitmapB0 = com.tencent.mm.sdk.platformtools.x.B0(bitmapE, bitmapE.getWidth() / fMin, bitmapE.getHeight() / fMin, false);
            com.tencent.mm.sdk.platformtools.x.z0(bitmapB0, 70, Bitmap.CompressFormat.JPEG, string, !kotlin.jvm.internal.o.b(bitmapB0, bitmapE));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LinkWidget", "save bitmap1 width:" + bitmapB0.getWidth() + " height:" + bitmapB0.getHeight(), null);
        } else {
            com.tencent.mm.sdk.platformtools.x.z0(bitmapE, 70, Bitmap.CompressFormat.JPEG, string, false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LinkWidget", "save bitmap2 width:" + bitmapE.getWidth() + " height:" + bitmapE.getHeight(), null);
        }
        if (h8Var != null) {
            h8Var.a(string, "");
        }
        if (h8Var != null) {
            String str = this.L0;
            SnsMethodCalculate.markStartTimeMs("setPublishUserName", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            h8Var.f154464f.publicUserName = str != null ? str : "";
            SnsMethodCalculate.markEndTimeMs("setPublishUserName", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        }
        if (h8Var != null) {
            SnsMethodCalculate.markStartTimeMs("setReaderShare", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
            h8Var.f154464f.ContentObj.f408753n = this.I0;
            SnsMethodCalculate.markEndTimeMs("setReaderShare", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        }
        SnsMethodCalculate.markEndTimeMs("subCommit", "com.tencent.mm.plugin.sns.ui.BizCardWidget");
    }
}
