package cw;

import com.tencent.mm.modelbase.l1;
import tq4.og;
import tq4.pg;

/* loaded from: classes7.dex */
public class d extends l1 {

    /* renamed from: a, reason: collision with root package name */
    public final b f206456a;

    /* renamed from: b, reason: collision with root package name */
    public final c f206457b = new c(null);

    public d(String str, int i16, int i17) {
        this.f206456a = new b(str, i16, i17);
    }

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f206456a;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f206457b;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return 17907;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return "/cgi-bin/micromsg-bin/sendweixinaicommand";
    }
}
