package gm1;

import com.tencent.mm.sdk.platformtools.m2;
import gl.p1;
import java.util.List;
import wq4.rr;
import wq4.xq;

/* loaded from: classes13.dex */
public class k extends p1 {
    public static final ht4.e0 D1 = p1.initAutoDBInfo(k.class);
    public boolean B1;

    /* renamed from: r1, reason: collision with root package name */
    public String f254446r1;

    /* renamed from: s1, reason: collision with root package name */
    public String f254447s1;

    /* renamed from: t1, reason: collision with root package name */
    public String f254448t1;

    /* renamed from: v1, reason: collision with root package name */
    public xq f254450v1;

    /* renamed from: w1, reason: collision with root package name */
    public rr f254451w1;

    /* renamed from: p1, reason: collision with root package name */
    public String f254444p1 = "";

    /* renamed from: q1, reason: collision with root package name */
    public String f254445q1 = "";

    /* renamed from: u1, reason: collision with root package name */
    public boolean f254449u1 = false;

    /* renamed from: x1, reason: collision with root package name */
    public List f254452x1 = null;

    /* renamed from: y1, reason: collision with root package name */
    public List f254453y1 = null;

    /* renamed from: z1, reason: collision with root package name */
    public int f254454z1 = 0;
    public int A1 = 0;
    public List C1 = null;

    public rr D0() {
        rr rrVar = this.f254451w1;
        if (rrVar != null) {
            return rrVar;
        }
        try {
            rr rrVar2 = (rr) new rr().parseFrom(this.field_operData);
            this.f254451w1 = rrVar2;
            return rrVar2;
        } catch (Exception e16) {
            m2.e("MicroMsg.CardMsgInfo", "getOperationRegion fail, ex = %s", e16.getMessage());
            m2.n("MicroMsg.CardMsgInfo", e16, "", new Object[0]);
            return new rr();
        }
    }

    @Override // gl.p1, ht4.f0
    public ht4.e0 getDBInfo() {
        return D1;
    }

    public xq y0() {
        xq xqVar = this.f254450v1;
        if (xqVar != null) {
            return xqVar;
        }
        try {
            xq xqVar2 = (xq) new xq().parseFrom(this.field_buttonData);
            this.f254450v1 = xqVar2;
            return xqVar2;
        } catch (Exception e16) {
            m2.e("MicroMsg.CardMsgInfo", "getCardButton fail, ex = %s", e16.getMessage());
            m2.n("MicroMsg.CardMsgInfo", e16, "", new Object[0]);
            return new xq();
        }
    }
}
