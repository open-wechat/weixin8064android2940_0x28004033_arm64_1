package j05;

import bv4.n0;
import java.util.HashMap;
import kotlin.jvm.internal.q;
import lq1.v;
import oh5.f0;
import oh5.n;

/* loaded from: classes.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f275507d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f275508e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f275509f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, String str, int i16) {
        super(0);
        this.f275507d = dVar;
        this.f275508e = str;
        this.f275509f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        HashMap map = new HashMap();
        map.put("view_id", "blacklist_user_clicks");
        map.put("black_list_sid", (String) ((n) this.f275507d.f275511e).getValue());
        map.put("wx_username", this.f275508e);
        map.put("account_index", String.valueOf(this.f275509f));
        ((kq1.a) ((v) n0.c(v.class))).hc("view_clk", null, map, 33328);
        return f0.f319900a;
    }
}
