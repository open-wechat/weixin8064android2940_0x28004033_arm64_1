package nd3;

import java.util.Map;

/* loaded from: classes10.dex */
public class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f310267a;

    /* renamed from: b, reason: collision with root package name */
    public final String f310268b;

    /* renamed from: c, reason: collision with root package name */
    public final String f310269c;

    /* renamed from: d, reason: collision with root package name */
    public final String f310270d;

    /* renamed from: e, reason: collision with root package name */
    public final String f310271e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f310272f;

    public a0(c0 c0Var, Map map) {
        this.f310267a = (String) map.get(".sysmsg.paymsg.guide_flag");
        this.f310268b = (String) map.get(".sysmsg.paymsg.guide_wording");
        this.f310269c = (String) map.get(".sysmsg.paymsg.left_button_wording");
        this.f310270d = (String) map.get(".sysmsg.paymsg.right_button_wording");
        this.f310271e = (String) map.get(".sysmsg.paymsg.upload_credit_url");
        this.f310272f = "1".equals(map.get(".sysmsg.paymsg.guide_block"));
    }
}
