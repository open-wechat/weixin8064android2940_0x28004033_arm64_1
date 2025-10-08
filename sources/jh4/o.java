package jh4;

import android.util.Base64;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import wq4.kd;
import wq4.oh5;
import wq4.vi;

/* loaded from: classes6.dex */
public final class o implements h3 {

    /* renamed from: d */
    public final /* synthetic */ q f280091d;

    /* renamed from: e */
    public final /* synthetic */ int f280092e;

    /* renamed from: f */
    public final /* synthetic */ String f280093f;

    public o(q qVar, int i16, String str) {
        this.f280091d = qVar;
        this.f280092e = i16;
        this.f280093f = str;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o rr5, n1 n1Var) {
        kotlin.jvm.internal.o.g(rr5, "rr");
        q qVar = this.f280091d;
        m2.j(qVar.f280077c, "do cgi callback cmdId=" + this.f280092e, null);
        com.tencent.mm.modelbase.n nVar = rr5.f66621b;
        if (!x8.M0(nVar.f66604a.initialProtobufBytes())) {
            byte[] bArrEncode = Base64.encode(nVar.f66604a.initialProtobufBytes(), 2);
            kotlin.jvm.internal.o.f(bArrEncode, "encode(...)");
            Charset UTF_8 = StandardCharsets.UTF_8;
            kotlin.jvm.internal.o.f(UTF_8, "UTF_8");
            String str2 = new String(bArrEncode, UTF_8);
            c.v((c) qVar.f280076b, this.f280093f, "'" + str2 + '\'', null, 4, null);
            return 0;
        }
        String str3 = this.f280093f;
        qVar.getClass();
        vi viVar = new vi();
        kd kdVar = new kd();
        viVar.BaseResponse = kdVar;
        oh5 oh5Var = new oh5();
        oh5Var.c("fail response data is empty");
        kdVar.f403045e = oh5Var;
        viVar.BaseResponse.f403044d = -1;
        byte[] bArrEncode2 = Base64.encode(viVar.toByteArray(), 2);
        kotlin.jvm.internal.o.f(bArrEncode2, "encode(...)");
        Charset UTF_82 = StandardCharsets.UTF_8;
        kotlin.jvm.internal.o.f(UTF_82, "UTF_8");
        String str4 = new String(bArrEncode2, UTF_82);
        c.v((c) qVar.f280076b, str3, "'" + str4 + '\'', null, 4, null);
        return 0;
    }
}
