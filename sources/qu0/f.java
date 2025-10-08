package qu0;

import com.tencent.mm.modelbase.l1;
import tq4.og;
import tq4.pg;
import tq4.tg;
import tq4.ug;

/* loaded from: classes7.dex */
public class f extends l1 {

    /* renamed from: a */
    public final tg f340163a = new tg();

    /* renamed from: b */
    public final ug f340164b = new ug();

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public int getOptions() {
        return 1;
    }

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f340163a;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f340164b;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return 145;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return "/cgi-bin/micromsg-bin/bindopmobileforreg";
    }
}
