package xm2;

import com.tencent.mm.plugin.finder.storage.FeedData;

/* loaded from: classes14.dex */
public final class u6 implements s64.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b6 f425222a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f425223b;

    public u6(b6 b6Var, int i16) {
        this.f425222a = b6Var;
        this.f425223b = i16;
    }

    @Override // s64.t
    public dm.n a(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        int i16 = this.f425223b;
        b6 b6Var = this.f425222a;
        ha haVar = b6Var.f424832e;
        String string = haVar.f424939e.e().getString(54);
        if (string == null) {
            string = "";
        }
        oe2.s4 s4Var = haVar.f424939e;
        String string2 = s4Var.e().getString(55);
        if (string2 == null) {
            string2 = "";
        }
        zi2.f fVar = new zi2.f(string, string2, s4Var.d());
        zi2.d dVar = zi2.d.f445007a;
        FeedData feedData = haVar.f424940f;
        int position = feedData.getPosition();
        long feedId = feedData.getFeedId();
        String str = b6Var.f424834g.field_originMediaId;
        if (str == null) {
            str = "";
        }
        String str2 = b6Var.f424831d;
        String str3 = haVar.f424935a;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = haVar.f424936b;
        int iDa = ((gb0.z0) ((hb0.m0) bv4.n0.c(hb0.m0.class))).da(1, haVar.f424936b);
        String str5 = b6Var.f424834g.field_fileFormat;
        String str6 = str5 == null ? "" : str5;
        String strI = s4Var.i();
        String string3 = s4Var.e().getString(17);
        if (string3 == null) {
            string3 = "";
        }
        boolean z16 = s4Var.e().getInteger(39) == 1;
        String fTPPTag = b6Var.f424838n.getFTPPTag();
        com.tencent.mm.protobuf.g byteString = s4Var.e().getByteString(66);
        return dVar.a(position, feedId, str, str2, str3, str4, iDa, str6, strI, string3, z16, b6Var, i16, fTPPTag, fVar, byteString != null ? byteString.f181696a : null);
    }
}
