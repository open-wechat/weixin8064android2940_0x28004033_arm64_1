package w61;

import com.tencent.mm.plugin.appbrand.utils.s3;
import com.tencent.mm.plugin.appbrand.utils.t3;
import com.tencent.mm.plugin.appbrand.utils.u3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tenpay.ndk.WxSmCryptoUtil;
import com.tenpay.tsm.TSMException;
import com.tenpay.tsm.TSMStorage;
import gl.d4;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes15.dex */
public abstract class q1 extends Enum implements a {

    /* renamed from: f */
    public static final a0 f389146f;

    /* renamed from: g */
    public static final /* synthetic */ q1[] f389147g;

    /* renamed from: d */
    public final r1 f389148d;

    /* renamed from: e */
    public final String f389149e;

    static {
        final String str = "Sm2GenKeyPair";
        final int i16 = 0;
        q1 q1Var = new q1(str, i16) { // from class: w61.r0
            {
                r1 r1Var = r1.f389153e;
            }

            @Override // w61.a
            public s a(r params) {
                byte[] bArr;
                kotlin.jvm.internal.o.g(params, "params");
                byte[][] bArrSm2GenKeyPair = WxSmCryptoUtil.getInstance().sm2GenKeyPair();
                if (bArrSm2GenKeyPair == null || 2 > bArrSm2GenKeyPair.length || (bArr = bArrSm2GenKeyPair[0]) == null || bArrSm2GenKeyPair[1] == null) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "Sm2GenKeyPair.operate, keyPair is illegal", null);
                    return new s(f51.f.f225949d, null, 2, null);
                }
                f51.d dVar = f51.f.f225946a;
                Map mapK = ph5.c1.k(new oh5.l("privateKey", u3.e(bArr)), new oh5.l("publicKey", u3.e(bArrSm2GenKeyPair[1])));
                com.tencent.luggage.sdk.jsapi.component.service.x env = params.f389150a;
                kotlin.jvm.internal.o.g(env, "env");
                return t3.FAIL_SIZE_EXCEED_LIMIT == u3.d(env.getF139120e(), mapK, (s3) env.b(s3.class)) ? new s(new f51.d(2, "fail:convert native buffer parameter fail. native buffer exceed size limit."), mapK) : new s(dVar, mapK);
            }
        };
        final String str2 = "Sm2GenPublicKey";
        final int i17 = 1;
        q1 q1Var2 = new q1(str2, i17) { // from class: w61.s0
            {
                r1 r1Var = r1.f389153e;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                y yVarD = a0.d(q1.f389146f, params, "privateKey");
                if (!(yVarD instanceof x)) {
                    return ((w) yVarD).f389167a;
                }
                Object obj = ((x) yVarD).f389168a;
                boolean z16 = obj instanceof byte[];
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArrSm2GenPublicKey = WxSmCryptoUtil.getInstance().sm2GenPublicKey((byte[]) obj);
                if (bArrSm2GenPublicKey == null) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "Sm2GenPublicKey.operate, publicKey is null", null);
                    return new s(dVar, null, 2, null);
                }
                f51.d dVar2 = f51.f.f225946a;
                Map mapK = ph5.c1.k(new oh5.l("publicKey", u3.e(bArrSm2GenPublicKey)));
                com.tencent.luggage.sdk.jsapi.component.service.x env = params.f389150a;
                kotlin.jvm.internal.o.g(env, "env");
                return t3.FAIL_SIZE_EXCEED_LIMIT == u3.d(env.getF139120e(), mapK, (s3) env.b(s3.class)) ? new s(new f51.d(2, "fail:convert native buffer parameter fail. native buffer exceed size limit."), mapK) : new s(dVar2, mapK);
            }
        };
        final String str3 = "Sm2EncryptWithMode";
        final int i18 = 2;
        q1 q1Var3 = new q1(str3, i18) { // from class: w61.q0
            {
                r1 r1Var = r1.f389152d;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarD = a0.d(a0Var, params, "plaintext");
                if (!(yVarD instanceof x)) {
                    return ((w) yVarD).f389167a;
                }
                Object obj = ((x) yVarD).f389168a;
                boolean z16 = obj instanceof byte[];
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr = (byte[]) obj;
                y yVarD2 = a0.d(a0Var, params, "publicKey");
                if (!(yVarD2 instanceof x)) {
                    return ((w) yVarD2).f389167a;
                }
                Object obj2 = ((x) yVarD2).f389168a;
                if (!(obj2 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr2 = (byte[]) obj2;
                y yVarC = a0.c(a0Var, params, "cipherMode");
                if (!(yVarC instanceof x)) {
                    return ((w) yVarC).f389167a;
                }
                Object obj3 = ((x) yVarC).f389168a;
                if (!(obj3 instanceof k)) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArrSm2EncryptWithMode = WxSmCryptoUtil.getInstance().sm2EncryptWithMode(bArr, bArr2, ((k) obj3).f389133e);
                if (bArrSm2EncryptWithMode == null) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "Sm2EncryptWithMode.operate, ciphertext is null", null);
                    return new s(dVar, null, 2, null);
                }
                f51.d dVar2 = f51.f.f225946a;
                Map mapK = ph5.c1.k(new oh5.l("ciphertext", u3.e(bArrSm2EncryptWithMode)));
                com.tencent.luggage.sdk.jsapi.component.service.x env = params.f389150a;
                kotlin.jvm.internal.o.g(env, "env");
                return t3.FAIL_SIZE_EXCEED_LIMIT == u3.d(env.getF139120e(), mapK, (s3) env.b(s3.class)) ? new s(new f51.d(2, "fail:convert native buffer parameter fail. native buffer exceed size limit."), mapK) : new s(dVar2, mapK);
            }
        };
        final String str4 = "Sm2DecryptWithMode";
        final int i19 = 3;
        q1 q1Var4 = new q1(str4, i19) { // from class: w61.o0
            {
                r1 r1Var = r1.f389153e;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarD = a0.d(a0Var, params, "ciphertext");
                if (!(yVarD instanceof x)) {
                    return ((w) yVarD).f389167a;
                }
                Object obj = ((x) yVarD).f389168a;
                boolean z16 = obj instanceof byte[];
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr = (byte[]) obj;
                y yVarD2 = a0.d(a0Var, params, "privateKey");
                if (!(yVarD2 instanceof x)) {
                    return ((w) yVarD2).f389167a;
                }
                Object obj2 = ((x) yVarD2).f389168a;
                if (!(obj2 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr2 = (byte[]) obj2;
                y yVarC = a0.c(a0Var, params, "cipherMode");
                if (!(yVarC instanceof x)) {
                    return ((w) yVarC).f389167a;
                }
                Object obj3 = ((x) yVarC).f389168a;
                if (!(obj3 instanceof k)) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArrSm2DecryptWithMode = WxSmCryptoUtil.getInstance().sm2DecryptWithMode(bArr, bArr2, ((k) obj3).f389133e);
                if (bArrSm2DecryptWithMode == null) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "Sm2DecryptWithMode.operate, plaintext is null", null);
                    return new s(dVar, null, 2, null);
                }
                f51.d dVar2 = f51.f.f225946a;
                Map mapK = ph5.c1.k(new oh5.l("plaintext", u3.e(bArrSm2DecryptWithMode)));
                com.tencent.luggage.sdk.jsapi.component.service.x env = params.f389150a;
                kotlin.jvm.internal.o.g(env, "env");
                return t3.FAIL_SIZE_EXCEED_LIMIT == u3.d(env.getF139120e(), mapK, (s3) env.b(s3.class)) ? new s(new f51.d(2, "fail:convert native buffer parameter fail. native buffer exceed size limit."), mapK) : new s(dVar2, mapK);
            }
        };
        final String str5 = "Sm2SignWithMode";
        final int i26 = 4;
        q1 q1Var5 = new q1(str5, i26) { // from class: w61.u0
            {
                r1 r1Var = r1.f389153e;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarD = a0.d(a0Var, params, StateEvent.Name.MESSAGE);
                if (!(yVarD instanceof x)) {
                    return ((w) yVarD).f389167a;
                }
                Object obj = ((x) yVarD).f389168a;
                boolean z16 = obj instanceof byte[];
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr = (byte[]) obj;
                y yVarD2 = a0.d(a0Var, params, "uid");
                if (!(yVarD2 instanceof x)) {
                    return ((w) yVarD2).f389167a;
                }
                Object obj2 = ((x) yVarD2).f389168a;
                if (!(obj2 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr2 = (byte[]) obj2;
                y yVarD3 = a0.d(a0Var, params, "privateKey");
                if (!(yVarD3 instanceof x)) {
                    return ((w) yVarD3).f389167a;
                }
                Object obj3 = ((x) yVarD3).f389168a;
                if (!(obj3 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr3 = (byte[]) obj3;
                y yVarD4 = a0.d(a0Var, params, "publicKey");
                if (!(yVarD4 instanceof x)) {
                    return ((w) yVarD4).f389167a;
                }
                Object obj4 = ((x) yVarD4).f389168a;
                if (!(obj4 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr4 = (byte[]) obj4;
                y yVarE = a0.e(a0Var, params, "signMode");
                if (!(yVarE instanceof x)) {
                    return ((w) yVarE).f389167a;
                }
                Object obj5 = ((x) yVarE).f389168a;
                if (!(obj5 instanceof o)) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArrSm2SignWithMode = WxSmCryptoUtil.getInstance().sm2SignWithMode(bArr, bArr2, bArr3, bArr4, ((o) obj5).f389142e);
                if (bArrSm2SignWithMode == null) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "Sm2SignWithMode.operate, signed is null", null);
                    return new s(dVar, null, 2, null);
                }
                f51.d dVar2 = f51.f.f225946a;
                Map mapK = ph5.c1.k(new oh5.l("signed", u3.e(bArrSm2SignWithMode)));
                com.tencent.luggage.sdk.jsapi.component.service.x env = params.f389150a;
                kotlin.jvm.internal.o.g(env, "env");
                return t3.FAIL_SIZE_EXCEED_LIMIT == u3.d(env.getF139120e(), mapK, (s3) env.b(s3.class)) ? new s(new f51.d(2, "fail:convert native buffer parameter fail. native buffer exceed size limit."), mapK) : new s(dVar2, mapK);
            }
        };
        final String str6 = "Sm2VerifyWithMode";
        final int i27 = 5;
        q1 q1Var6 = new q1(str6, i27) { // from class: w61.w0
            {
                r1 r1Var = r1.f389152d;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarD = a0.d(a0Var, params, StateEvent.Name.MESSAGE);
                if (!(yVarD instanceof x)) {
                    return ((w) yVarD).f389167a;
                }
                Object obj = ((x) yVarD).f389168a;
                boolean z16 = obj instanceof byte[];
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr = (byte[]) obj;
                y yVarD2 = a0.d(a0Var, params, "uid");
                if (!(yVarD2 instanceof x)) {
                    return ((w) yVarD2).f389167a;
                }
                Object obj2 = ((x) yVarD2).f389168a;
                if (!(obj2 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr2 = (byte[]) obj2;
                y yVarD3 = a0.d(a0Var, params, "signed");
                if (!(yVarD3 instanceof x)) {
                    return ((w) yVarD3).f389167a;
                }
                Object obj3 = ((x) yVarD3).f389168a;
                if (!(obj3 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr3 = (byte[]) obj3;
                y yVarD4 = a0.d(a0Var, params, "publicKey");
                if (!(yVarD4 instanceof x)) {
                    return ((w) yVarD4).f389167a;
                }
                Object obj4 = ((x) yVarD4).f389168a;
                if (!(obj4 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr4 = (byte[]) obj4;
                y yVarE = a0.e(a0Var, params, "signMode");
                if (!(yVarE instanceof x)) {
                    return ((w) yVarE).f389167a;
                }
                Object obj5 = ((x) yVarE).f389168a;
                if (!(obj5 instanceof o)) {
                    return new s(dVar, null, 2, null);
                }
                boolean zSm2VerifyWithMode = WxSmCryptoUtil.getInstance().sm2VerifyWithMode(bArr, bArr2, bArr3, bArr4, ((o) obj5).f389142e);
                m2.j("MicroMsg.AppBrand.SmCryptoInvoker", "Sm2VerifyWithMode.operate, success: " + zSm2VerifyWithMode, null);
                return new s(f51.f.f225946a, ph5.c1.k(new oh5.l(oa.b.SUCCESS, Boolean.valueOf(zSm2VerifyWithMode))));
            }
        };
        final String str7 = "Sm3";
        final int i28 = 6;
        q1 q1Var7 = new q1(str7, i28) { // from class: w61.x0
            {
                r1 r1Var = r1.f389152d;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                y yVarD = a0.d(q1.f389146f, params, StateEvent.Name.MESSAGE);
                if (!(yVarD instanceof x)) {
                    return ((w) yVarD).f389167a;
                }
                Object obj = ((x) yVarD).f389168a;
                boolean z16 = obj instanceof byte[];
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArrSm3 = WxSmCryptoUtil.getInstance().sm3((byte[]) obj);
                if (bArrSm3 == null) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "Sm3.operate, digest is null", null);
                    return new s(dVar, null, 2, null);
                }
                f51.d dVar2 = f51.f.f225946a;
                Map mapK = ph5.c1.k(new oh5.l("digest", u3.e(bArrSm3)));
                com.tencent.luggage.sdk.jsapi.component.service.x env = params.f389150a;
                kotlin.jvm.internal.o.g(env, "env");
                return t3.FAIL_SIZE_EXCEED_LIMIT == u3.d(env.getF139120e(), mapK, (s3) env.b(s3.class)) ? new s(new f51.d(2, "fail:convert native buffer parameter fail. native buffer exceed size limit."), mapK) : new s(dVar2, mapK);
            }
        };
        final String str8 = "Sm3Hmac";
        final int i29 = 7;
        q1 q1Var8 = new q1(str8, i29) { // from class: w61.y0
            {
                r1 r1Var = r1.f389153e;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarD = a0.d(a0Var, params, StateEvent.Name.MESSAGE);
                if (!(yVarD instanceof x)) {
                    return ((w) yVarD).f389167a;
                }
                Object obj = ((x) yVarD).f389168a;
                boolean z16 = obj instanceof byte[];
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr = (byte[]) obj;
                y yVarD2 = a0.d(a0Var, params, "key");
                if (!(yVarD2 instanceof x)) {
                    return ((w) yVarD2).f389167a;
                }
                Object obj2 = ((x) yVarD2).f389168a;
                if (!(obj2 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArrSm3Hmac = WxSmCryptoUtil.getInstance().sm3Hmac(bArr, (byte[]) obj2);
                if (bArrSm3Hmac == null) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "Sm3Hmac.operate, mac is null", null);
                    return new s(dVar, null, 2, null);
                }
                f51.d dVar2 = f51.f.f225946a;
                Map mapK = ph5.c1.k(new oh5.l(TPDownloadProxyEnum.USER_MAC, u3.e(bArrSm3Hmac)));
                com.tencent.luggage.sdk.jsapi.component.service.x env = params.f389150a;
                kotlin.jvm.internal.o.g(env, "env");
                return t3.FAIL_SIZE_EXCEED_LIMIT == u3.d(env.getF139120e(), mapK, (s3) env.b(s3.class)) ? new s(new f51.d(2, "fail:convert native buffer parameter fail. native buffer exceed size limit."), mapK) : new s(dVar2, mapK);
            }
        };
        final String str9 = "GenRandomBytes";
        final int i36 = 8;
        q1 q1Var9 = new q1(str9, i36) { // from class: w61.h0
            {
                r1 r1Var = r1.f389152d;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                try {
                    int i37 = params.f389151b.getInt("length");
                    m2.j("MicroMsg.AppBrand.SmCryptoInvoker", "GenRandomBytes.operate, len: " + i37, null);
                    byte[] bArrRandomBytes = WxSmCryptoUtil.getInstance().randomBytes(i37);
                    if (bArrRandomBytes == null) {
                        m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "GenRandomBytes.operate, randomBytes is null", null);
                        return new s(f51.f.f225949d, null, 2, null);
                    }
                    f51.d dVar = f51.f.f225946a;
                    Map mapK = ph5.c1.k(new oh5.l("randomBytes", u3.e(bArrRandomBytes)));
                    com.tencent.luggage.sdk.jsapi.component.service.x env = params.f389150a;
                    kotlin.jvm.internal.o.g(env, "env");
                    return t3.FAIL_SIZE_EXCEED_LIMIT == u3.d(env.getF139120e(), mapK, (s3) env.b(s3.class)) ? new s(new f51.d(2, "fail:convert native buffer parameter fail. native buffer exceed size limit."), mapK) : new s(dVar, mapK);
                } catch (JSONException unused) {
                    return new s(f51.f.f225952g, null, 2, null);
                }
            }
        };
        final String str10 = "Sm4CbcEncrypt";
        final int i37 = 9;
        q1 q1Var10 = new q1(str10, i37) { // from class: w61.a1
            {
                r1 r1Var = r1.f389153e;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarD = a0.d(a0Var, params, "plaintext");
                if (!(yVarD instanceof x)) {
                    return ((w) yVarD).f389167a;
                }
                Object obj = ((x) yVarD).f389168a;
                boolean z16 = obj instanceof byte[];
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr = (byte[]) obj;
                y yVarD2 = a0.d(a0Var, params, "key");
                if (!(yVarD2 instanceof x)) {
                    return ((w) yVarD2).f389167a;
                }
                Object obj2 = ((x) yVarD2).f389168a;
                if (!(obj2 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr2 = (byte[]) obj2;
                y yVarD3 = a0.d(a0Var, params, "iv");
                if (!(yVarD3 instanceof x)) {
                    return ((w) yVarD3).f389167a;
                }
                Object obj3 = ((x) yVarD3).f389168a;
                if (!(obj3 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                try {
                    byte[] bArrSm4CbcEncrypt = WxSmCryptoUtil.getInstance().sm4CbcEncrypt(bArr, bArr2, (byte[]) obj3, params.f389151b.getBoolean("noPadding"));
                    if (bArrSm4CbcEncrypt == null) {
                        m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "Sm4CbcEncrypt.operate, ciphertext is null", null);
                        return new s(dVar, null, 2, null);
                    }
                    f51.d dVar2 = f51.f.f225946a;
                    Map mapK = ph5.c1.k(new oh5.l("ciphertext", u3.e(bArrSm4CbcEncrypt)));
                    com.tencent.luggage.sdk.jsapi.component.service.x env = params.f389150a;
                    kotlin.jvm.internal.o.g(env, "env");
                    return t3.FAIL_SIZE_EXCEED_LIMIT == u3.d(env.getF139120e(), mapK, (s3) env.b(s3.class)) ? new s(new f51.d(2, "fail:convert native buffer parameter fail. native buffer exceed size limit."), mapK) : new s(dVar2, mapK);
                } catch (JSONException unused) {
                    return new s(f51.f.f225952g, null, 2, null);
                }
            }
        };
        final String str11 = "Sm4CbcDecrypt";
        final int i38 = 10;
        q1 q1Var11 = new q1(str11, i38) { // from class: w61.z0
            {
                r1 r1Var = r1.f389153e;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarD = a0.d(a0Var, params, "ciphertext");
                if (!(yVarD instanceof x)) {
                    return ((w) yVarD).f389167a;
                }
                Object obj = ((x) yVarD).f389168a;
                boolean z16 = obj instanceof byte[];
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr = (byte[]) obj;
                y yVarD2 = a0.d(a0Var, params, "key");
                if (!(yVarD2 instanceof x)) {
                    return ((w) yVarD2).f389167a;
                }
                Object obj2 = ((x) yVarD2).f389168a;
                if (!(obj2 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr2 = (byte[]) obj2;
                y yVarD3 = a0.d(a0Var, params, "iv");
                if (!(yVarD3 instanceof x)) {
                    return ((w) yVarD3).f389167a;
                }
                Object obj3 = ((x) yVarD3).f389168a;
                if (!(obj3 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                try {
                    byte[] bArrSm4CbcDecrypt = WxSmCryptoUtil.getInstance().sm4CbcDecrypt(bArr, bArr2, (byte[]) obj3, params.f389151b.getBoolean("noPadding"));
                    if (bArrSm4CbcDecrypt == null) {
                        m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "Sm4CbcDecrypt.operate, plaintext is null", null);
                        return new s(dVar, null, 2, null);
                    }
                    f51.d dVar2 = f51.f.f225946a;
                    Map mapK = ph5.c1.k(new oh5.l("plaintext", u3.e(bArrSm4CbcDecrypt)));
                    com.tencent.luggage.sdk.jsapi.component.service.x env = params.f389150a;
                    kotlin.jvm.internal.o.g(env, "env");
                    return t3.FAIL_SIZE_EXCEED_LIMIT == u3.d(env.getF139120e(), mapK, (s3) env.b(s3.class)) ? new s(new f51.d(2, "fail:convert native buffer parameter fail. native buffer exceed size limit."), mapK) : new s(dVar2, mapK);
                } catch (JSONException unused) {
                    return new s(f51.f.f225952g, null, 2, null);
                }
            }
        };
        final String str12 = "Sm4GcmEncrypt";
        final int i39 = 11;
        q1 q1Var12 = new q1(str12, i39) { // from class: w61.g1
            {
                r1 r1Var = r1.f389153e;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                byte[] bArr;
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarD = a0.d(a0Var, params, "plaintext");
                if (!(yVarD instanceof x)) {
                    return ((w) yVarD).f389167a;
                }
                Object obj = ((x) yVarD).f389168a;
                boolean z16 = obj instanceof byte[];
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr2 = (byte[]) obj;
                y yVarD2 = a0.d(a0Var, params, "key");
                if (!(yVarD2 instanceof x)) {
                    return ((w) yVarD2).f389167a;
                }
                Object obj2 = ((x) yVarD2).f389168a;
                if (!(obj2 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr3 = (byte[]) obj2;
                y yVarD3 = a0.d(a0Var, params, "iv");
                if (!(yVarD3 instanceof x)) {
                    return ((w) yVarD3).f389167a;
                }
                Object obj3 = ((x) yVarD3).f389168a;
                if (!(obj3 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr4 = (byte[]) obj3;
                y yVarD4 = a0.d(a0Var, params, "aad");
                if (!(yVarD4 instanceof x)) {
                    return ((w) yVarD4).f389167a;
                }
                Object obj4 = ((x) yVarD4).f389168a;
                if (!(obj4 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[][] bArrSm4GcmEncrypt = WxSmCryptoUtil.getInstance().sm4GcmEncrypt(bArr2, bArr3, bArr4, (byte[]) obj4);
                if (bArrSm4GcmEncrypt == null || 2 > bArrSm4GcmEncrypt.length || (bArr = bArrSm4GcmEncrypt[0]) == null || bArrSm4GcmEncrypt[1] == null) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "Sm4GcmEncrypt.operate, encryptResult is illegal", null);
                    return new s(dVar, null, 2, null);
                }
                f51.d dVar2 = f51.f.f225946a;
                Map mapK = ph5.c1.k(new oh5.l("ciphertext", u3.e(bArr)), new oh5.l("tag", u3.e(bArrSm4GcmEncrypt[1])));
                com.tencent.luggage.sdk.jsapi.component.service.x env = params.f389150a;
                kotlin.jvm.internal.o.g(env, "env");
                return t3.FAIL_SIZE_EXCEED_LIMIT == u3.d(env.getF139120e(), mapK, (s3) env.b(s3.class)) ? new s(new f51.d(2, "fail:convert native buffer parameter fail. native buffer exceed size limit."), mapK) : new s(dVar2, mapK);
            }
        };
        final String str13 = "Sm4GcmDecrypt";
        final int i46 = 12;
        q1 q1Var13 = new q1(str13, i46) { // from class: w61.f1
            {
                r1 r1Var = r1.f389153e;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarD = a0.d(a0Var, params, "ciphertext");
                if (!(yVarD instanceof x)) {
                    return ((w) yVarD).f389167a;
                }
                Object obj = ((x) yVarD).f389168a;
                boolean z16 = obj instanceof byte[];
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr = (byte[]) obj;
                y yVarD2 = a0.d(a0Var, params, "tag");
                if (!(yVarD2 instanceof x)) {
                    return ((w) yVarD2).f389167a;
                }
                Object obj2 = ((x) yVarD2).f389168a;
                if (!(obj2 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr2 = (byte[]) obj2;
                y yVarD3 = a0.d(a0Var, params, "key");
                if (!(yVarD3 instanceof x)) {
                    return ((w) yVarD3).f389167a;
                }
                Object obj3 = ((x) yVarD3).f389168a;
                if (!(obj3 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr3 = (byte[]) obj3;
                y yVarD4 = a0.d(a0Var, params, "iv");
                if (!(yVarD4 instanceof x)) {
                    return ((w) yVarD4).f389167a;
                }
                Object obj4 = ((x) yVarD4).f389168a;
                if (!(obj4 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr4 = (byte[]) obj4;
                y yVarD5 = a0.d(a0Var, params, "aad");
                if (!(yVarD5 instanceof x)) {
                    return ((w) yVarD5).f389167a;
                }
                Object obj5 = ((x) yVarD5).f389168a;
                if (!(obj5 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArrSm4GcmDecrypt = WxSmCryptoUtil.getInstance().sm4GcmDecrypt(bArr, bArr2, bArr3, bArr4, (byte[]) obj5);
                if (bArrSm4GcmDecrypt == null) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "Sm4GcmDecrypt.operate, plaintext is null", null);
                    return new s(dVar, null, 2, null);
                }
                f51.d dVar2 = f51.f.f225946a;
                Map mapK = ph5.c1.k(new oh5.l("plaintext", u3.e(bArrSm4GcmDecrypt)));
                com.tencent.luggage.sdk.jsapi.component.service.x env = params.f389150a;
                kotlin.jvm.internal.o.g(env, "env");
                return t3.FAIL_SIZE_EXCEED_LIMIT == u3.d(env.getF139120e(), mapK, (s3) env.b(s3.class)) ? new s(new f51.d(2, "fail:convert native buffer parameter fail. native buffer exceed size limit."), mapK) : new s(dVar2, mapK);
            }
        };
        final String str14 = "Sm4CtrEncrypt";
        final int i47 = 13;
        q1 q1Var14 = new q1(str14, i47) { // from class: w61.c1
            {
                r1 r1Var = r1.f389153e;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarD = a0.d(a0Var, params, "plaintext");
                if (!(yVarD instanceof x)) {
                    return ((w) yVarD).f389167a;
                }
                Object obj = ((x) yVarD).f389168a;
                boolean z16 = obj instanceof byte[];
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr = (byte[]) obj;
                y yVarD2 = a0.d(a0Var, params, "key");
                if (!(yVarD2 instanceof x)) {
                    return ((w) yVarD2).f389167a;
                }
                Object obj2 = ((x) yVarD2).f389168a;
                if (!(obj2 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr2 = (byte[]) obj2;
                y yVarD3 = a0.d(a0Var, params, "iv");
                if (!(yVarD3 instanceof x)) {
                    return ((w) yVarD3).f389167a;
                }
                Object obj3 = ((x) yVarD3).f389168a;
                if (!(obj3 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArrSm4CtrEncrypt = WxSmCryptoUtil.getInstance().sm4CtrEncrypt(bArr, bArr2, (byte[]) obj3);
                if (bArrSm4CtrEncrypt == null) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "Sm4CtrEncrypt.operate, ciphertext is null", null);
                    return new s(dVar, null, 2, null);
                }
                f51.d dVar2 = f51.f.f225946a;
                Map mapK = ph5.c1.k(new oh5.l("ciphertext", u3.e(bArrSm4CtrEncrypt)));
                com.tencent.luggage.sdk.jsapi.component.service.x env = params.f389150a;
                kotlin.jvm.internal.o.g(env, "env");
                return t3.FAIL_SIZE_EXCEED_LIMIT == u3.d(env.getF139120e(), mapK, (s3) env.b(s3.class)) ? new s(new f51.d(2, "fail:convert native buffer parameter fail. native buffer exceed size limit."), mapK) : new s(dVar2, mapK);
            }
        };
        final String str15 = "Sm4CtrDecrypt";
        final int i48 = 14;
        q1 q1Var15 = new q1(str15, i48) { // from class: w61.b1
            {
                r1 r1Var = r1.f389153e;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarD = a0.d(a0Var, params, "ciphertext");
                if (!(yVarD instanceof x)) {
                    return ((w) yVarD).f389167a;
                }
                Object obj = ((x) yVarD).f389168a;
                boolean z16 = obj instanceof byte[];
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr = (byte[]) obj;
                y yVarD2 = a0.d(a0Var, params, "key");
                if (!(yVarD2 instanceof x)) {
                    return ((w) yVarD2).f389167a;
                }
                Object obj2 = ((x) yVarD2).f389168a;
                if (!(obj2 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr2 = (byte[]) obj2;
                y yVarD3 = a0.d(a0Var, params, "iv");
                if (!(yVarD3 instanceof x)) {
                    return ((w) yVarD3).f389167a;
                }
                Object obj3 = ((x) yVarD3).f389168a;
                if (!(obj3 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArrSm4CtrDecrypt = WxSmCryptoUtil.getInstance().sm4CtrDecrypt(bArr, bArr2, (byte[]) obj3);
                if (bArrSm4CtrDecrypt == null) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "Sm4CtrDecrypt.operate, plaintext is null", null);
                    return new s(dVar, null, 2, null);
                }
                f51.d dVar2 = f51.f.f225946a;
                Map mapK = ph5.c1.k(new oh5.l("plaintext", u3.e(bArrSm4CtrDecrypt)));
                com.tencent.luggage.sdk.jsapi.component.service.x env = params.f389150a;
                kotlin.jvm.internal.o.g(env, "env");
                return t3.FAIL_SIZE_EXCEED_LIMIT == u3.d(env.getF139120e(), mapK, (s3) env.b(s3.class)) ? new s(new f51.d(2, "fail:convert native buffer parameter fail. native buffer exceed size limit."), mapK) : new s(dVar2, mapK);
            }
        };
        final String str16 = "GenerateSm4Key";
        final int i49 = 15;
        q1 q1Var16 = new q1(str16, i49) { // from class: w61.j0
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                if (!(obj instanceof d)) {
                    return new s(f51.f.f225949d, null, 2, null);
                }
                d dVar = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(f51.f.f225949d, null, 2, null);
                }
                String desc = (String) obj2;
                try {
                    v1 v1Var = (v1) dVar;
                    v1Var.getClass();
                    kotlin.jvm.internal.o.g(desc, "desc");
                    synchronized (v1.f389161i) {
                        TSMStorage.init(v1Var.f389162d, v1Var.f389163e, v1Var.f389164f);
                        TSMStorage.generateSM4Key(desc);
                    }
                    return new s(f51.f.f225946a, null, 2, null);
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "GenerateSm4Key.operate, fail since " + e16, null);
                    return q1.f389146f.h(e16);
                }
            }
        };
        final String str17 = "ImportSm4Key";
        final int i56 = 16;
        q1 q1Var17 = new q1(str17, i56) { // from class: w61.m0
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                boolean z16 = obj instanceof d;
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                d dVar2 = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                String str18 = (String) obj2;
                y yVarG2 = a0.g(a0Var, params, "key");
                if (!(yVarG2 instanceof x)) {
                    return ((w) yVarG2).f389167a;
                }
                Object obj3 = ((x) yVarG2).f389168a;
                if (!(obj3 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArrA = a0.a(a0Var, (String) obj3);
                if (bArrA == null) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "ImportSm4Key.operate, decode hexKey fail", null);
                    return new s(f51.f.f225952g, null, 2, null);
                }
                try {
                    ((v1) dVar2).f(str18, bArrA);
                    return new s(f51.f.f225946a, null, 2, null);
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "ImportSm4Key.operate, fail since " + e16, null);
                    return a0Var.h(e16);
                }
            }
        };
        final String str18 = "ExportSm4Key";
        final int i57 = 17;
        q1 q1Var18 = new q1(str18, i57) { // from class: w61.g0
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                boolean z16 = obj instanceof d;
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                d dVar2 = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                try {
                    byte[] bArrC = ((v1) dVar2).c((String) obj2);
                    a0Var.getClass();
                    return new s(f51.f.f225946a, ph5.c1.k(new oh5.l("key", ph5.z.V(bArrC, "", null, null, 0, null, z.f389169d, 30, null))));
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "ExportSm4Key.operate, fail since " + e16, null);
                    return a0Var.h(e16);
                }
            }
        };
        final String str19 = "UpdateSm4Key";
        final int i58 = 18;
        q1 q1Var19 = new q1(str19, i58) { // from class: w61.p1
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                boolean z16 = obj instanceof d;
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                d dVar2 = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                String str20 = (String) obj2;
                y yVarG2 = a0.g(a0Var, params, "key");
                if (!(yVarG2 instanceof x)) {
                    return ((w) yVarG2).f389167a;
                }
                Object obj3 = ((x) yVarG2).f389168a;
                if (!(obj3 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArrA = a0.a(a0Var, (String) obj3);
                if (bArrA == null) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "UpdateSm4Key.operate, decode hexKey fail", null);
                    return new s(f51.f.f225952g, null, 2, null);
                }
                try {
                    ((v1) dVar2).i(str20, bArrA);
                    return new s(f51.f.f225946a, null, 2, null);
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "UpdateSm4Key.operate, fail since " + e16, null);
                    return a0Var.h(e16);
                }
            }
        };
        final String str20 = "DeleteSm4Key";
        final int i59 = 19;
        q1 q1Var20 = new q1(str20, i59) { // from class: w61.d0
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                if (!(obj instanceof d)) {
                    return new s(f51.f.f225949d, null, 2, null);
                }
                d dVar = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(f51.f.f225949d, null, 2, null);
                }
                String desc = (String) obj2;
                try {
                    v1 v1Var = (v1) dVar;
                    v1Var.getClass();
                    kotlin.jvm.internal.o.g(desc, "desc");
                    synchronized (v1.f389161i) {
                        TSMStorage.init(v1Var.f389162d, v1Var.f389163e, v1Var.f389164f);
                        TSMStorage.deleteSM4Key(desc);
                    }
                    return new s(f51.f.f225946a, null, 2, null);
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "DeleteSm4Key.operate, fail since " + e16, null);
                    return q1.f389146f.h(e16);
                }
            }
        };
        final String str21 = "CheckSm4Key";
        final int i66 = 20;
        q1 q1Var21 = new q1(str21, i66) { // from class: w61.v
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) {
                boolean zCheckSM4Key;
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                if (!(obj instanceof d)) {
                    return new s(f51.f.f225949d, null, 2, null);
                }
                d dVar = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(f51.f.f225949d, null, 2, null);
                }
                String desc = (String) obj2;
                try {
                    v1 v1Var = (v1) dVar;
                    v1Var.getClass();
                    kotlin.jvm.internal.o.g(desc, "desc");
                    synchronized (v1.f389161i) {
                        TSMStorage.init(v1Var.f389162d, v1Var.f389163e, v1Var.f389164f);
                        zCheckSM4Key = TSMStorage.checkSM4Key(desc);
                    }
                    return new s(f51.f.f225946a, ph5.c1.k(new oh5.l("exist", Boolean.valueOf(zCheckSM4Key))));
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "CheckSm4Key.operate, fail since " + e16, null);
                    return q1.f389146f.h(e16);
                }
            }
        };
        final String str22 = "GenerateSm2KeyPair";
        final int i67 = 21;
        q1 q1Var22 = new q1(str22, i67) { // from class: w61.i0
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                if (!(obj instanceof d)) {
                    return new s(f51.f.f225949d, null, 2, null);
                }
                d dVar = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(f51.f.f225949d, null, 2, null);
                }
                String desc = (String) obj2;
                try {
                    v1 v1Var = (v1) dVar;
                    v1Var.getClass();
                    kotlin.jvm.internal.o.g(desc, "desc");
                    synchronized (v1.f389161i) {
                        TSMStorage.init(v1Var.f389162d, v1Var.f389163e, v1Var.f389164f);
                        TSMStorage.generateSM2KeyPair(desc);
                    }
                    return new s(f51.f.f225946a, null, 2, null);
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "GenerateSm2KeyPair.operate, fail since " + e16, null);
                    return q1.f389146f.h(e16);
                }
            }
        };
        final String str23 = "ImportSm2PublicKey";
        final int i68 = 22;
        q1 q1Var23 = new q1(str23, i68) { // from class: w61.l0
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                boolean z16 = obj instanceof d;
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                d dVar2 = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                String str24 = (String) obj2;
                y yVarG2 = a0.g(a0Var, params, "publicKey");
                if (!(yVarG2 instanceof x)) {
                    return ((w) yVarG2).f389167a;
                }
                Object obj3 = ((x) yVarG2).f389168a;
                if (!(obj3 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                String str25 = (String) obj3;
                y yVarF = a0.f(a0Var, params, "sm2KeyFormat");
                if (!(yVarF instanceof x)) {
                    return ((w) yVarF).f389167a;
                }
                Object obj4 = ((x) yVarF).f389168a;
                if (!(obj4 instanceof m)) {
                    return new s(dVar, null, 2, null);
                }
                try {
                    ((v1) dVar2).e(str24, str25, ((m) obj4).f389138e);
                    return new s(f51.f.f225946a, null, 2, null);
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "ImportSm2PublicKey.operate, fail since " + e16, null);
                    return a0Var.h(e16);
                }
            }
        };
        final String str24 = "ExportSm2PublicKey";
        final int i69 = 23;
        q1 q1Var24 = new q1(str24, i69) { // from class: w61.f0
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                boolean z16 = obj instanceof d;
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                d dVar2 = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                String str25 = (String) obj2;
                y yVarF = a0.f(a0Var, params, "sm2KeyFormat");
                if (!(yVarF instanceof x)) {
                    return ((w) yVarF).f389167a;
                }
                Object obj3 = ((x) yVarF).f389168a;
                if (!(obj3 instanceof m)) {
                    return new s(dVar, null, 2, null);
                }
                try {
                    return new s(f51.f.f225946a, ph5.c1.k(new oh5.l("publicKey", ((v1) dVar2).b(str25, ((m) obj3).f389138e))));
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "ExportSm2PublicKey.operate, fail since " + e16, null);
                    return a0Var.h(e16);
                }
            }
        };
        final String str25 = "UpdateSm2PublicKey";
        final int i76 = 24;
        q1 q1Var25 = new q1(str25, i76) { // from class: w61.o1
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                boolean z16 = obj instanceof d;
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                d dVar2 = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                String str26 = (String) obj2;
                y yVarG2 = a0.g(a0Var, params, "publicKey");
                if (!(yVarG2 instanceof x)) {
                    return ((w) yVarG2).f389167a;
                }
                Object obj3 = ((x) yVarG2).f389168a;
                if (!(obj3 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                String str27 = (String) obj3;
                y yVarF = a0.f(a0Var, params, "sm2KeyFormat");
                if (!(yVarF instanceof x)) {
                    return ((w) yVarF).f389167a;
                }
                Object obj4 = ((x) yVarF).f389168a;
                if (!(obj4 instanceof m)) {
                    return new s(dVar, null, 2, null);
                }
                try {
                    ((v1) dVar2).h(str26, str27, ((m) obj4).f389138e);
                    return new s(f51.f.f225946a, null, 2, null);
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "UpdateSm2PublicKey.operate, fail since " + e16, null);
                    return a0Var.h(e16);
                }
            }
        };
        final String str26 = "DeleteSm2PublicKey";
        final int i77 = 25;
        q1 q1Var26 = new q1(str26, i77) { // from class: w61.c0
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                if (!(obj instanceof d)) {
                    return new s(f51.f.f225949d, null, 2, null);
                }
                d dVar = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(f51.f.f225949d, null, 2, null);
                }
                String desc = (String) obj2;
                try {
                    v1 v1Var = (v1) dVar;
                    v1Var.getClass();
                    kotlin.jvm.internal.o.g(desc, "desc");
                    synchronized (v1.f389161i) {
                        TSMStorage.init(v1Var.f389162d, v1Var.f389163e, v1Var.f389164f);
                        TSMStorage.deleteSM2PubKey(desc);
                    }
                    return new s(f51.f.f225946a, null, 2, null);
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "DeleteSm2PublicKey.operate, fail since " + e16, null);
                    return q1.f389146f.h(e16);
                }
            }
        };
        final String str27 = "CheckSm2PublicKey";
        final int i78 = 26;
        q1 q1Var27 = new q1(str27, i78) { // from class: w61.u
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) {
                boolean zCheckSM2PubKey;
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                if (!(obj instanceof d)) {
                    return new s(f51.f.f225949d, null, 2, null);
                }
                d dVar = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(f51.f.f225949d, null, 2, null);
                }
                String desc = (String) obj2;
                try {
                    v1 v1Var = (v1) dVar;
                    v1Var.getClass();
                    kotlin.jvm.internal.o.g(desc, "desc");
                    synchronized (v1.f389161i) {
                        TSMStorage.init(v1Var.f389162d, v1Var.f389163e, v1Var.f389164f);
                        zCheckSM2PubKey = TSMStorage.checkSM2PubKey(desc);
                    }
                    return new s(f51.f.f225946a, ph5.c1.k(new oh5.l("exist", Boolean.valueOf(zCheckSM2PubKey))));
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "CheckSm2PublicKey.operate, fail since " + e16, null);
                    return q1.f389146f.h(e16);
                }
            }
        };
        final String str28 = "ImportSm2PrivateKey";
        final int i79 = 27;
        q1 q1Var28 = new q1(str28, i79) { // from class: w61.k0
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                boolean z16 = obj instanceof d;
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                d dVar2 = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                String str29 = (String) obj2;
                y yVarG2 = a0.g(a0Var, params, "privateKey");
                if (!(yVarG2 instanceof x)) {
                    return ((w) yVarG2).f389167a;
                }
                Object obj3 = ((x) yVarG2).f389168a;
                if (!(obj3 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                String str30 = (String) obj3;
                y yVarF = a0.f(a0Var, params, "sm2KeyFormat");
                if (!(yVarF instanceof x)) {
                    return ((w) yVarF).f389167a;
                }
                Object obj4 = ((x) yVarF).f389168a;
                if (!(obj4 instanceof m)) {
                    return new s(dVar, null, 2, null);
                }
                try {
                    ((v1) dVar2).d(str29, str30, ((m) obj4).f389138e);
                    return new s(f51.f.f225946a, null, 2, null);
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "ImportSm2PrivateKey.operate, fail since " + e16, null);
                    return a0Var.h(e16);
                }
            }
        };
        final String str29 = "ExportSm2PrivateKey";
        final int i86 = 28;
        q1 q1Var29 = new q1(str29, i86) { // from class: w61.e0
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                boolean z16 = obj instanceof d;
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                d dVar2 = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                String str30 = (String) obj2;
                y yVarF = a0.f(a0Var, params, "sm2KeyFormat");
                if (!(yVarF instanceof x)) {
                    return ((w) yVarF).f389167a;
                }
                Object obj3 = ((x) yVarF).f389168a;
                if (!(obj3 instanceof m)) {
                    return new s(dVar, null, 2, null);
                }
                try {
                    String[] strArrA = ((v1) dVar2).a(str30, ((m) obj3).f389138e);
                    return new s(f51.f.f225946a, ph5.c1.k(new oh5.l("privateKey", (strArrA.length == 0) ^ true ? strArrA[0] : "")));
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "ExportSm2PrivateKey.operate, fail since " + e16, null);
                    return a0Var.h(e16);
                }
            }
        };
        final String str30 = "UpdateSm2PrivateKey";
        final int i87 = 29;
        q1 q1Var30 = new q1(str30, i87) { // from class: w61.n1
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                boolean z16 = obj instanceof d;
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                d dVar2 = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                String str31 = (String) obj2;
                y yVarG2 = a0.g(a0Var, params, "privateKey");
                if (!(yVarG2 instanceof x)) {
                    return ((w) yVarG2).f389167a;
                }
                Object obj3 = ((x) yVarG2).f389168a;
                if (!(obj3 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                String str32 = (String) obj3;
                y yVarF = a0.f(a0Var, params, "sm2KeyFormat");
                if (!(yVarF instanceof x)) {
                    return ((w) yVarF).f389167a;
                }
                Object obj4 = ((x) yVarF).f389168a;
                if (!(obj4 instanceof m)) {
                    return new s(dVar, null, 2, null);
                }
                try {
                    ((v1) dVar2).g(str31, str32, ((m) obj4).f389138e);
                    return new s(f51.f.f225946a, null, 2, null);
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "UpdateSm2PrivateKey.operate, fail since " + e16, null);
                    return a0Var.h(e16);
                }
            }
        };
        final String str31 = "DeleteSm2PrivateKey";
        final int i88 = 30;
        q1 q1Var31 = new q1(str31, i88) { // from class: w61.b0
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                if (!(obj instanceof d)) {
                    return new s(f51.f.f225949d, null, 2, null);
                }
                d dVar = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(f51.f.f225949d, null, 2, null);
                }
                String desc = (String) obj2;
                try {
                    v1 v1Var = (v1) dVar;
                    v1Var.getClass();
                    kotlin.jvm.internal.o.g(desc, "desc");
                    synchronized (v1.f389161i) {
                        TSMStorage.init(v1Var.f389162d, v1Var.f389163e, v1Var.f389164f);
                        TSMStorage.deleteSM2PriKey(desc);
                    }
                    return new s(f51.f.f225946a, null, 2, null);
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "DeleteSm2PrivateKey.operate, fail since " + e16, null);
                    return q1.f389146f.h(e16);
                }
            }
        };
        final String str32 = "CheckSm2PrivateKey";
        final int i89 = 31;
        q1 q1Var32 = new q1(str32, i89) { // from class: w61.t
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) {
                boolean zCheckSM2PriKey;
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                if (!(obj instanceof d)) {
                    return new s(f51.f.f225949d, null, 2, null);
                }
                d dVar = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(f51.f.f225949d, null, 2, null);
                }
                String desc = (String) obj2;
                try {
                    v1 v1Var = (v1) dVar;
                    v1Var.getClass();
                    kotlin.jvm.internal.o.g(desc, "desc");
                    synchronized (v1.f389161i) {
                        TSMStorage.init(v1Var.f389162d, v1Var.f389163e, v1Var.f389164f);
                        zCheckSM2PriKey = TSMStorage.checkSM2PriKey(desc);
                    }
                    return new s(f51.f.f225946a, ph5.c1.k(new oh5.l("exist", Boolean.valueOf(zCheckSM2PriKey))));
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "CheckSm2PrivateKey.operate, fail since " + e16, null);
                    return q1.f389146f.h(e16);
                }
            }
        };
        final String str33 = "Sm4EcbEncrypt";
        final int i96 = 32;
        q1 q1Var33 = new q1(str33, i96) { // from class: w61.e1
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                boolean z16 = obj instanceof d;
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                d dVar2 = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                String str34 = (String) obj2;
                y yVarD = a0.d(a0Var, params, "plaintext");
                if (!(yVarD instanceof x)) {
                    return ((w) yVarD).f389167a;
                }
                Object obj3 = ((x) yVarD).f389168a;
                if (!(obj3 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                try {
                    byte[] bArrF = ((u1) ((v1) dVar2).f389165g).f(str34, (byte[]) obj3);
                    f51.d dVar3 = f51.f.f225946a;
                    Map mapK = ph5.c1.k(new oh5.l("ciphertext", u3.e(bArrF)));
                    com.tencent.luggage.sdk.jsapi.component.service.x env = params.f389150a;
                    kotlin.jvm.internal.o.g(env, "env");
                    return t3.FAIL_SIZE_EXCEED_LIMIT == u3.d(env.getF139120e(), mapK, (s3) env.b(s3.class)) ? new s(new f51.d(2, "fail:convert native buffer parameter fail. native buffer exceed size limit."), mapK) : new s(dVar3, mapK);
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "Sm4EcbEncrypt.operate, fail since " + e16, null);
                    return a0Var.h(e16);
                }
            }
        };
        final String str34 = "Sm4EcbDecrypt";
        final int i97 = 33;
        q1 q1Var34 = new q1(str34, i97) { // from class: w61.d1
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                boolean z16 = obj instanceof d;
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                d dVar2 = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                String str35 = (String) obj2;
                y yVarD = a0.d(a0Var, params, "ciphertext");
                if (!(yVarD instanceof x)) {
                    return ((w) yVarD).f389167a;
                }
                Object obj3 = ((x) yVarD).f389168a;
                if (!(obj3 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                try {
                    byte[] bArrE = ((u1) ((v1) dVar2).f389165g).e(str35, (byte[]) obj3);
                    f51.d dVar3 = f51.f.f225946a;
                    Map mapK = ph5.c1.k(new oh5.l("plaintext", u3.e(bArrE)));
                    com.tencent.luggage.sdk.jsapi.component.service.x env = params.f389150a;
                    kotlin.jvm.internal.o.g(env, "env");
                    return t3.FAIL_SIZE_EXCEED_LIMIT == u3.d(env.getF139120e(), mapK, (s3) env.b(s3.class)) ? new s(new f51.d(2, "fail:convert native buffer parameter fail. native buffer exceed size limit."), mapK) : new s(dVar3, mapK);
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "Sm4EcbDecrypt.operate, fail since " + e16, null);
                    return a0Var.h(e16);
                }
            }
        };
        final String str35 = "SmStorageSm4CbcEncrypt";
        final int i98 = 34;
        q1 q1Var35 = new q1(str35, i98) { // from class: w61.i1
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                boolean z16 = obj instanceof d;
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                d dVar2 = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                String str36 = (String) obj2;
                y yVarD = a0.d(a0Var, params, "plaintext");
                if (!(yVarD instanceof x)) {
                    return ((w) yVarD).f389167a;
                }
                Object obj3 = ((x) yVarD).f389168a;
                if (!(obj3 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr = (byte[]) obj3;
                y yVarD2 = a0.d(a0Var, params, "iv");
                if (!(yVarD2 instanceof x)) {
                    return ((w) yVarD2).f389167a;
                }
                Object obj4 = ((x) yVarD2).f389168a;
                if (!(obj4 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                try {
                    byte[] bArrB = ((u1) ((v1) dVar2).f389165g).b(str36, bArr, (byte[]) obj4);
                    f51.d dVar3 = f51.f.f225946a;
                    Map mapK = ph5.c1.k(new oh5.l("ciphertext", u3.e(bArrB)));
                    com.tencent.luggage.sdk.jsapi.component.service.x env = params.f389150a;
                    kotlin.jvm.internal.o.g(env, "env");
                    return t3.FAIL_SIZE_EXCEED_LIMIT == u3.d(env.getF139120e(), mapK, (s3) env.b(s3.class)) ? new s(new f51.d(2, "fail:convert native buffer parameter fail. native buffer exceed size limit."), mapK) : new s(dVar3, mapK);
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "SmStorageSm4CbcEncrypt.operate, fail since " + e16, null);
                    return a0Var.h(e16);
                }
            }
        };
        final String str36 = "SmStorageSm4CbcDecrypt";
        final int i99 = 35;
        q1 q1Var36 = new q1(str36, i99) { // from class: w61.h1
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                boolean z16 = obj instanceof d;
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                d dVar2 = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                String str37 = (String) obj2;
                y yVarD = a0.d(a0Var, params, "ciphertext");
                if (!(yVarD instanceof x)) {
                    return ((w) yVarD).f389167a;
                }
                Object obj3 = ((x) yVarD).f389168a;
                if (!(obj3 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr = (byte[]) obj3;
                y yVarD2 = a0.d(a0Var, params, "iv");
                if (!(yVarD2 instanceof x)) {
                    return ((w) yVarD2).f389167a;
                }
                Object obj4 = ((x) yVarD2).f389168a;
                if (!(obj4 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                try {
                    byte[] bArrA = ((u1) ((v1) dVar2).f389165g).a(str37, bArr, (byte[]) obj4);
                    f51.d dVar3 = f51.f.f225946a;
                    Map mapK = ph5.c1.k(new oh5.l("plaintext", u3.e(bArrA)));
                    com.tencent.luggage.sdk.jsapi.component.service.x env = params.f389150a;
                    kotlin.jvm.internal.o.g(env, "env");
                    return t3.FAIL_SIZE_EXCEED_LIMIT == u3.d(env.getF139120e(), mapK, (s3) env.b(s3.class)) ? new s(new f51.d(2, "fail:convert native buffer parameter fail. native buffer exceed size limit."), mapK) : new s(dVar3, mapK);
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "SmStorageSm4CbcDecrypt.operate, fail since " + e16, null);
                    return a0Var.h(e16);
                }
            }
        };
        final String str37 = "SmStorageSm4CtrEncrypt";
        final int i100 = 36;
        q1 q1Var37 = new q1(str37, i100) { // from class: w61.k1
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                boolean z16 = obj instanceof d;
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                d dVar2 = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                String str38 = (String) obj2;
                y yVarD = a0.d(a0Var, params, "plaintext");
                if (!(yVarD instanceof x)) {
                    return ((w) yVarD).f389167a;
                }
                Object obj3 = ((x) yVarD).f389168a;
                if (!(obj3 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr = (byte[]) obj3;
                y yVarD2 = a0.d(a0Var, params, "iv");
                if (!(yVarD2 instanceof x)) {
                    return ((w) yVarD2).f389167a;
                }
                Object obj4 = ((x) yVarD2).f389168a;
                if (!(obj4 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                try {
                    byte[] bArrD = ((u1) ((v1) dVar2).f389165g).d(str38, bArr, (byte[]) obj4);
                    f51.d dVar3 = f51.f.f225946a;
                    Map mapK = ph5.c1.k(new oh5.l("ciphertext", u3.e(bArrD)));
                    com.tencent.luggage.sdk.jsapi.component.service.x env = params.f389150a;
                    kotlin.jvm.internal.o.g(env, "env");
                    return t3.FAIL_SIZE_EXCEED_LIMIT == u3.d(env.getF139120e(), mapK, (s3) env.b(s3.class)) ? new s(new f51.d(2, "fail:convert native buffer parameter fail. native buffer exceed size limit."), mapK) : new s(dVar3, mapK);
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "SmStorageSm4CtrEncrypt.operate, fail since " + e16, null);
                    return a0Var.h(e16);
                }
            }
        };
        final String str38 = "SmStorageSm4CtrDecrypt";
        final int i101 = 37;
        q1 q1Var38 = new q1(str38, i101) { // from class: w61.j1
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                boolean z16 = obj instanceof d;
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                d dVar2 = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                String str39 = (String) obj2;
                y yVarD = a0.d(a0Var, params, "ciphertext");
                if (!(yVarD instanceof x)) {
                    return ((w) yVarD).f389167a;
                }
                Object obj3 = ((x) yVarD).f389168a;
                if (!(obj3 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr = (byte[]) obj3;
                y yVarD2 = a0.d(a0Var, params, "iv");
                if (!(yVarD2 instanceof x)) {
                    return ((w) yVarD2).f389167a;
                }
                Object obj4 = ((x) yVarD2).f389168a;
                if (!(obj4 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                try {
                    byte[] bArrC = ((u1) ((v1) dVar2).f389165g).c(str39, bArr, (byte[]) obj4);
                    f51.d dVar3 = f51.f.f225946a;
                    Map mapK = ph5.c1.k(new oh5.l("plaintext", u3.e(bArrC)));
                    com.tencent.luggage.sdk.jsapi.component.service.x env = params.f389150a;
                    kotlin.jvm.internal.o.g(env, "env");
                    return t3.FAIL_SIZE_EXCEED_LIMIT == u3.d(env.getF139120e(), mapK, (s3) env.b(s3.class)) ? new s(new f51.d(2, "fail:convert native buffer parameter fail. native buffer exceed size limit."), mapK) : new s(dVar3, mapK);
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "SmStorageSm4CtrDecrypt.operate, fail since " + e16, null);
                    return a0Var.h(e16);
                }
            }
        };
        final String str39 = "SmStorageSm4GcmEncrypt";
        final int i102 = 38;
        q1 q1Var39 = new q1(str39, i102) { // from class: w61.m1
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                boolean z16 = obj instanceof d;
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                d dVar2 = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                String str40 = (String) obj2;
                y yVarD = a0.d(a0Var, params, "plaintext");
                if (!(yVarD instanceof x)) {
                    return ((w) yVarD).f389167a;
                }
                Object obj3 = ((x) yVarD).f389168a;
                if (!(obj3 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr = (byte[]) obj3;
                y yVarD2 = a0.d(a0Var, params, "iv");
                if (!(yVarD2 instanceof x)) {
                    return ((w) yVarD2).f389167a;
                }
                Object obj4 = ((x) yVarD2).f389168a;
                if (!(obj4 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr2 = (byte[]) obj4;
                y yVarD3 = a0.d(a0Var, params, "aad");
                if (!(yVarD3 instanceof x)) {
                    return ((w) yVarD3).f389167a;
                }
                Object obj5 = ((x) yVarD3).f389168a;
                if (!(obj5 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                try {
                    byte[][] bArrH = ((u1) ((v1) dVar2).f389165g).h(str40, bArr, bArr2, (byte[]) obj5);
                    f51.d dVar3 = f51.f.f225946a;
                    Map mapK = ph5.c1.k(new oh5.l("ciphertext", u3.e(bArrH[0])), new oh5.l("tag", u3.e(bArrH[1])));
                    com.tencent.luggage.sdk.jsapi.component.service.x env = params.f389150a;
                    kotlin.jvm.internal.o.g(env, "env");
                    return t3.FAIL_SIZE_EXCEED_LIMIT == u3.d(env.getF139120e(), mapK, (s3) env.b(s3.class)) ? new s(new f51.d(2, "fail:convert native buffer parameter fail. native buffer exceed size limit."), mapK) : new s(dVar3, mapK);
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "SmStorageSm4GcmEncrypt.operate, fail since " + e16, null);
                    return a0Var.h(e16);
                }
            }
        };
        final String str40 = "SmStorageSm4GcmDecrypt";
        final int i103 = 39;
        q1 q1Var40 = new q1(str40, i103) { // from class: w61.l1
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                boolean z16 = obj instanceof d;
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                d dVar2 = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                String str41 = (String) obj2;
                y yVarD = a0.d(a0Var, params, "ciphertext");
                if (!(yVarD instanceof x)) {
                    return ((w) yVarD).f389167a;
                }
                Object obj3 = ((x) yVarD).f389168a;
                if (!(obj3 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr = (byte[]) obj3;
                y yVarD2 = a0.d(a0Var, params, "tag");
                if (!(yVarD2 instanceof x)) {
                    return ((w) yVarD2).f389167a;
                }
                Object obj4 = ((x) yVarD2).f389168a;
                if (!(obj4 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr2 = (byte[]) obj4;
                y yVarD3 = a0.d(a0Var, params, "iv");
                if (!(yVarD3 instanceof x)) {
                    return ((w) yVarD3).f389167a;
                }
                Object obj5 = ((x) yVarD3).f389168a;
                if (!(obj5 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr3 = (byte[]) obj5;
                y yVarD4 = a0.d(a0Var, params, "aad");
                if (!(yVarD4 instanceof x)) {
                    return ((w) yVarD4).f389167a;
                }
                Object obj6 = ((x) yVarD4).f389168a;
                if (!(obj6 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                try {
                    byte[] bArrG = ((u1) ((v1) dVar2).f389165g).g(str41, bArr, bArr2, bArr3, (byte[]) obj6);
                    f51.d dVar3 = f51.f.f225946a;
                    Map mapK = ph5.c1.k(new oh5.l("plaintext", u3.e(bArrG)));
                    com.tencent.luggage.sdk.jsapi.component.service.x env = params.f389150a;
                    kotlin.jvm.internal.o.g(env, "env");
                    return t3.FAIL_SIZE_EXCEED_LIMIT == u3.d(env.getF139120e(), mapK, (s3) env.b(s3.class)) ? new s(new f51.d(2, "fail:convert native buffer parameter fail. native buffer exceed size limit."), mapK) : new s(dVar3, mapK);
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "SmStorageSm4GcmDecrypt.operate, fail since " + e16, null);
                    return a0Var.h(e16);
                }
            }
        };
        final String str41 = "Sm2Encrypt";
        final int i104 = 40;
        q1 q1Var41 = new q1(str41, i104) { // from class: w61.p0
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                boolean z16 = obj instanceof d;
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                d dVar2 = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                String str42 = (String) obj2;
                y yVarD = a0.d(a0Var, params, "plaintext");
                if (!(yVarD instanceof x)) {
                    return ((w) yVarD).f389167a;
                }
                Object obj3 = ((x) yVarD).f389168a;
                if (!(obj3 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr = (byte[]) obj3;
                y yVarC = a0.c(a0Var, params, "cipherMode");
                if (!(yVarC instanceof x)) {
                    return ((w) yVarC).f389167a;
                }
                Object obj4 = ((x) yVarC).f389168a;
                if (!(obj4 instanceof k)) {
                    return new s(dVar, null, 2, null);
                }
                try {
                    byte[] bArrB = ((t1) ((v1) dVar2).f389166h).b(str42, bArr, ((k) obj4).f389134f);
                    f51.d dVar3 = f51.f.f225946a;
                    Map mapK = ph5.c1.k(new oh5.l("ciphertext", u3.e(bArrB)));
                    com.tencent.luggage.sdk.jsapi.component.service.x env = params.f389150a;
                    kotlin.jvm.internal.o.g(env, "env");
                    return t3.FAIL_SIZE_EXCEED_LIMIT == u3.d(env.getF139120e(), mapK, (s3) env.b(s3.class)) ? new s(new f51.d(2, "fail:convert native buffer parameter fail. native buffer exceed size limit."), mapK) : new s(dVar3, mapK);
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "Sm2Encrypt.operate, fail since " + e16, null);
                    return a0Var.h(e16);
                }
            }
        };
        final String str42 = "Sm2Decrypt";
        final int i105 = 41;
        q1 q1Var42 = new q1(str42, i105) { // from class: w61.n0
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                boolean z16 = obj instanceof d;
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                d dVar2 = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                String str43 = (String) obj2;
                y yVarD = a0.d(a0Var, params, "ciphertext");
                if (!(yVarD instanceof x)) {
                    return ((w) yVarD).f389167a;
                }
                Object obj3 = ((x) yVarD).f389168a;
                if (!(obj3 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr = (byte[]) obj3;
                y yVarC = a0.c(a0Var, params, "cipherMode");
                if (!(yVarC instanceof x)) {
                    return ((w) yVarC).f389167a;
                }
                Object obj4 = ((x) yVarC).f389168a;
                if (!(obj4 instanceof k)) {
                    return new s(dVar, null, 2, null);
                }
                try {
                    byte[] bArrA = ((t1) ((v1) dVar2).f389166h).a(str43, bArr, ((k) obj4).f389134f);
                    f51.d dVar3 = f51.f.f225946a;
                    Map mapK = ph5.c1.k(new oh5.l("plaintext", u3.e(bArrA)));
                    com.tencent.luggage.sdk.jsapi.component.service.x env = params.f389150a;
                    kotlin.jvm.internal.o.g(env, "env");
                    return t3.FAIL_SIZE_EXCEED_LIMIT == u3.d(env.getF139120e(), mapK, (s3) env.b(s3.class)) ? new s(new f51.d(2, "fail:convert native buffer parameter fail. native buffer exceed size limit."), mapK) : new s(dVar3, mapK);
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "Sm2Decrypt.operate, fail since " + e16, null);
                    return a0Var.h(e16);
                }
            }
        };
        final String str43 = "Sm2Sign";
        final int i106 = 42;
        q1 q1Var43 = new q1(str43, i106) { // from class: w61.t0
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                boolean z16 = obj instanceof d;
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                d dVar2 = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                String str44 = (String) obj2;
                y yVarD = a0.d(a0Var, params, StateEvent.Name.MESSAGE);
                if (!(yVarD instanceof x)) {
                    return ((w) yVarD).f389167a;
                }
                Object obj3 = ((x) yVarD).f389168a;
                if (!(obj3 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr = (byte[]) obj3;
                y yVarG2 = a0.g(a0Var, params, d4.COL_ID);
                if (!(yVarG2 instanceof x)) {
                    return ((w) yVarG2).f389167a;
                }
                Object obj4 = ((x) yVarG2).f389168a;
                if (!(obj4 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                String str45 = (String) obj4;
                y yVarE = a0.e(a0Var, params, "signMode");
                if (!(yVarE instanceof x)) {
                    return ((w) yVarE).f389167a;
                }
                Object obj5 = ((x) yVarE).f389168a;
                if (!(obj5 instanceof o)) {
                    return new s(dVar, null, 2, null);
                }
                try {
                    byte[] bArrC = ((t1) ((v1) dVar2).f389166h).c(str44, bArr, str45, ((o) obj5).f389143f);
                    f51.d dVar3 = f51.f.f225946a;
                    Map mapK = ph5.c1.k(new oh5.l("signed", u3.e(bArrC)));
                    com.tencent.luggage.sdk.jsapi.component.service.x env = params.f389150a;
                    kotlin.jvm.internal.o.g(env, "env");
                    return t3.FAIL_SIZE_EXCEED_LIMIT == u3.d(env.getF139120e(), mapK, (s3) env.b(s3.class)) ? new s(new f51.d(2, "fail:convert native buffer parameter fail. native buffer exceed size limit."), mapK) : new s(dVar3, mapK);
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "Sm2Sign.operate, fail since " + e16, null);
                    return a0Var.h(e16);
                }
            }
        };
        final String str44 = "Sm2Verify";
        final int i107 = 43;
        q1[] q1VarArr = {q1Var, q1Var2, q1Var3, q1Var4, q1Var5, q1Var6, q1Var7, q1Var8, q1Var9, q1Var10, q1Var11, q1Var12, q1Var13, q1Var14, q1Var15, q1Var16, q1Var17, q1Var18, q1Var19, q1Var20, q1Var21, q1Var22, q1Var23, q1Var24, q1Var25, q1Var26, q1Var27, q1Var28, q1Var29, q1Var30, q1Var31, q1Var32, q1Var33, q1Var34, q1Var35, q1Var36, q1Var37, q1Var38, q1Var39, q1Var40, q1Var41, q1Var42, q1Var43, new q1(str44, i107) { // from class: w61.v0
            {
                r1 r1Var = r1.f389154f;
            }

            @Override // w61.a
            public s a(r params) throws JSONException {
                kotlin.jvm.internal.o.g(params, "params");
                a0 a0Var = q1.f389146f;
                y yVarB = a0.b(a0Var, params);
                if (!(yVarB instanceof x)) {
                    return ((w) yVarB).f389167a;
                }
                Object obj = ((x) yVarB).f389168a;
                boolean z16 = obj instanceof d;
                f51.d dVar = f51.f.f225949d;
                if (!z16) {
                    return new s(dVar, null, 2, null);
                }
                d dVar2 = (d) obj;
                y yVarG = a0.g(a0Var, params, "desc");
                if (!(yVarG instanceof x)) {
                    return ((w) yVarG).f389167a;
                }
                Object obj2 = ((x) yVarG).f389168a;
                if (!(obj2 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                String str45 = (String) obj2;
                y yVarD = a0.d(a0Var, params, StateEvent.Name.MESSAGE);
                if (!(yVarD instanceof x)) {
                    return ((w) yVarD).f389167a;
                }
                Object obj3 = ((x) yVarD).f389168a;
                if (!(obj3 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr = (byte[]) obj3;
                y yVarG2 = a0.g(a0Var, params, d4.COL_ID);
                if (!(yVarG2 instanceof x)) {
                    return ((w) yVarG2).f389167a;
                }
                Object obj4 = ((x) yVarG2).f389168a;
                if (!(obj4 instanceof String)) {
                    return new s(dVar, null, 2, null);
                }
                String str46 = (String) obj4;
                y yVarD2 = a0.d(a0Var, params, "signed");
                if (!(yVarD2 instanceof x)) {
                    return ((w) yVarD2).f389167a;
                }
                Object obj5 = ((x) yVarD2).f389168a;
                if (!(obj5 instanceof byte[])) {
                    return new s(dVar, null, 2, null);
                }
                byte[] bArr2 = (byte[]) obj5;
                y yVarE = a0.e(a0Var, params, "signMode");
                if (!(yVarE instanceof x)) {
                    return ((w) yVarE).f389167a;
                }
                Object obj6 = ((x) yVarE).f389168a;
                if (!(obj6 instanceof o)) {
                    return new s(dVar, null, 2, null);
                }
                try {
                    return new s(f51.f.f225946a, ph5.c1.k(new oh5.l(oa.b.SUCCESS, Boolean.valueOf(((t1) ((v1) dVar2).f389166h).d(str45, bArr, str46, bArr2, ((o) obj6).f389143f)))));
                } catch (TSMException e16) {
                    m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "Sm2Verify.operate, fail since " + e16, null);
                    return a0Var.h(e16);
                }
            }
        }};
        f389147g = q1VarArr;
        wh5.b.a(q1VarArr);
        f389146f = new a0(null);
    }

    public q1(String str, int i16, r1 r1Var, String str2, kotlin.jvm.internal.i iVar) {
        super(str, i16);
        this.f389148d = r1Var;
        this.f389149e = str2;
    }

    public static q1 valueOf(String str) {
        return (q1) Enum.valueOf(q1.class, str);
    }

    public static q1[] values() {
        return (q1[]) f389147g.clone();
    }
}
