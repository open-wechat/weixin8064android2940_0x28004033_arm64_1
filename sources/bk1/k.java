package bk1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.autogen.events.BizPreSearchEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.brandservice.ui.BizSearchDetailPageUI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;
import wq4.un;
import wq4.wj5;

/* loaded from: classes9.dex */
public class k implements u0 {

    /* renamed from: d */
    public final Context f16624d;

    /* renamed from: e */
    public final String f16625e;

    /* renamed from: f */
    public final long f16626f;

    /* renamed from: g */
    public final int f16627g;

    /* renamed from: h */
    public final int f16628h;

    /* renamed from: i */
    public final String f16629i;

    /* renamed from: m */
    public final boolean f16630m;

    /* renamed from: n */
    public final BizPreSearchEvent f16631n;

    public k(Context context, String str, long j16, int i16, int i17, String str2, boolean z16, BizPreSearchEvent bizPreSearchEvent) {
        this.f16624d = context;
        this.f16625e = str;
        this.f16626f = j16;
        this.f16627g = i16;
        this.f16628h = i17;
        this.f16629i = str2;
        this.f16630m = z16;
        this.f16631n = bizPreSearchEvent;
    }

    public final void a(boolean z16) {
        Runnable runnable;
        j1.d().s(1071, this);
        BizPreSearchEvent bizPreSearchEvent = this.f16631n;
        if (bizPreSearchEvent == null || (runnable = bizPreSearchEvent.f51353g.f214523g) == null) {
            return;
        }
        bizPreSearchEvent.f51354h.f214614a = z16;
        ((com.tencent.mm.plugin.fts.ui.r) runnable).run();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.BrandService.BrandServiceLogic", "errType (%d) , errCode (%d) , errMsg (errMsg)", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 != 0 || i17 != 0) {
            a(false);
            return;
        }
        if (n1Var == null) {
            m2.e("MicroMsg.BrandService.BrandServiceLogic", "scene is null.", null);
            a(false);
            return;
        }
        if (n1Var.getType() != 1071) {
            m2.j("MicroMsg.BrandService.BrandServiceLogic", "The NetScene is not a instanceof BizSearchDetailPage.", null);
            return;
        }
        m2.j("MicroMsg.BrandService.BrandServiceLogic", "BizSearchDetailPage.", null);
        wj5 wj5Var = ((d0) n1Var).f16601f;
        un unVar = wj5Var == null ? null : wj5Var.f413491d;
        if (unVar == null || unVar.f411789h == null) {
            m2.e("MicroMsg.BrandService.BrandServiceLogic", "response or BusinessContent or itemList is null.", null);
            a(false);
            return;
        }
        Context context = this.f16624d;
        Intent intent = new Intent(context, (Class<?>) BizSearchDetailPageUI.class);
        intent.putExtra("addContactScene", 35);
        intent.putExtra("fromScene", this.f16628h);
        intent.putExtra("keyword", this.f16625e);
        intent.putExtra("businessType", this.f16626f);
        intent.putExtra("offset", this.f16627g);
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.f16629i);
        intent.putExtra("showEditText", this.f16630m);
        try {
            intent.putExtra("result", unVar.toByteArray());
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            a(true);
        } catch (Exception e16) {
            a(false);
            m2.n("MicroMsg.BrandService.BrandServiceLogic", e16, "", new Object[0]);
        }
    }
}
