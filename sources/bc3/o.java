package bc3;

import android.content.Context;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import f60.x;
import fc3.n0;
import java.util.HashMap;
import org.json.JSONException;
import wq4.kr2;

/* loaded from: classes9.dex */
public final class o extends ug0.g {

    /* renamed from: f */
    public String f14172f;

    /* renamed from: g */
    public ra f14173g;

    /* renamed from: h */
    public kr2 f14174h;

    /* renamed from: i */
    public long f14175i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(ug0.o service) {
        super(service);
        kotlin.jvm.internal.o.g(service, "service");
    }

    @Override // ug0.g
    public void D3(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        C3(new n(this));
    }

    public final void I3(String str, long j16, int i16) throws JSONException {
        m2.j("MicroMsg.NewLife.NewLifeRedDotReportFSC", "reportRedDotUnExp uuid:" + str + " exposeTime:" + j16 + " source:" + i16, null);
        if (this.f14173g == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("inner_version", 2);
        map.put("expose_time", Long.valueOf(j16));
        ((n0) ((x) bv4.n0.c(x.class))).Ca("view_unexp", this.f14173g, this.f14174h, map, false, i16);
    }
}
