package kz3;

import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Arrays;
import pp2.m8;
import pp2.o8;
import tq4.nf;
import vr.v1;
import wq4.kw5;

/* loaded from: classes4.dex */
public final class h implements o8 {

    /* renamed from: a */
    public final /* synthetic */ kw5 f294716a;

    /* renamed from: b */
    public final /* synthetic */ Intent f294717b;

    /* renamed from: c */
    public final /* synthetic */ i f294718c;

    /* renamed from: d */
    public final /* synthetic */ TimeLineObject f294719d;

    public h(kw5 kw5Var, Intent intent, i iVar, TimeLineObject timeLineObject) {
        this.f294716a = kw5Var;
        this.f294717b = intent;
        this.f294718c = iVar;
        this.f294719d = timeLineObject;
    }

    @Override // pp2.o8
    public void a(m8 type) {
        String str;
        SnsMethodCalculate.markStartTimeMs("onPoiRedirect", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAddressClick$click$1");
        kotlin.jvm.internal.o.g(type, "type");
        m8 m8Var = m8.f329513d;
        kw5 kw5Var = this.f294716a;
        boolean z16 = type == m8Var ? !x8.K0(kw5Var.getString(5)) : type != m8.f329514e;
        i iVar = this.f294718c;
        Intent intent = this.f294717b;
        if (z16) {
            if (x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("SnsPOICommentFeedNewUrlSwitch"), 0) == 0) {
                String MM_NEAR_LIFE_URI = nf.f366638a;
                kotlin.jvm.internal.o.f(MM_NEAR_LIFE_URI, "MM_NEAR_LIFE_URI");
                str = String.format(MM_NEAR_LIFE_URI, Arrays.copyOf(new Object[]{kw5Var.getString(5)}, 1));
                kotlin.jvm.internal.o.f(str, "format(...)");
            } else {
                String MM_NEAR_LIFE_URI_DETAIL = nf.f366639b;
                kotlin.jvm.internal.o.f(MM_NEAR_LIFE_URI_DETAIL, "MM_NEAR_LIFE_URI_DETAIL");
                str = String.format(MM_NEAR_LIFE_URI_DETAIL, Arrays.copyOf(new Object[]{kw5Var.getString(5), this.f294719d.Id}, 2));
                kotlin.jvm.internal.o.f(str, "format(...)");
            }
            intent.putExtra("rawUrl", str);
            ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.z(intent, iVar.b());
        } else {
            intent.putExtra("map_view_type", 7);
            intent.putExtra("kwebmap_slat", kw5Var.getFloat(1));
            intent.putExtra("kwebmap_lng", kw5Var.getFloat(0));
            intent.putExtra("kPoiName", kw5Var.getString(3));
            intent.putExtra("Kwebmap_locaion", kw5Var.getString(4));
            oq4.l.j(iVar.b(), oa.b.LOCATION, ".ui.RedirectUI", intent, null);
        }
        SnsMethodCalculate.markEndTimeMs("onPoiRedirect", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAddressClick$click$1");
    }
}
