package pu4;

import com.tencent.mm.network.f2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sticker.loader.StickerLoadInfo;
import com.tencent.mm.vfs.w6;
import java.io.InputStream;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class q extends o {

    /* renamed from: h, reason: collision with root package name */
    public final String f330821h;

    /* renamed from: i, reason: collision with root package name */
    public final String f330822i;

    /* renamed from: m, reason: collision with root package name */
    public final String f330823m;

    /* renamed from: n, reason: collision with root package name */
    public final String f330824n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(StickerLoadInfo info) {
        super(info);
        kotlin.jvm.internal.o.g(info, "info");
        this.f330821h = "MicroMsg.StickerUrlTask";
        this.f330822i = info.a();
        StringBuilder sb6 = new StringBuilder();
        i iVar = i.f330806a;
        String str = i.f330809d;
        sb6.append(str);
        sb6.append("preview/");
        this.f330823m = sb6.toString();
        this.f330824n = str + "preview.zip";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r6v8 */
    @Override // pj0.d
    public void a() throws Throwable {
        ?? r26;
        StickerLoadInfo stickerLoadInfo;
        InputStream inputStream;
        ?? r66;
        f2 f2VarD;
        int iB;
        String strA;
        ?? B;
        String str = this.f330824n;
        String str2 = this.f330821h;
        String str3 = this.f330823m;
        StickerLoadInfo stickerLoadInfo2 = this.f330818f;
        InputStream inputStream2 = null;
        try {
            f2VarD = com.tencent.mm.network.n.d(stickerLoadInfo2.f183210i, new com.tencent.mm.network.m(stickerLoadInfo2.f183210i));
            iB = f2VarD.b();
            inputStream = f2VarD.getInputStream();
        } catch (Exception e16) {
            e = e16;
            stickerLoadInfo = stickerLoadInfo2;
            inputStream = null;
        } catch (Throwable th6) {
            th = th6;
            r26 = 0;
        }
        try {
            try {
                strA = f2VarD.a();
                m2.j(str2, "http response: " + iB + ", " + strA, null);
            } catch (Exception e17) {
                e = e17;
                stickerLoadInfo = stickerLoadInfo2;
            }
            if (iB != 200) {
                f2VarD.disconnect();
                stickerLoadInfo2.f183211m = 1;
                e(false);
                if (inputStream != null) {
                    inputStream.close();
                    return;
                }
                return;
            }
            w6.v(str3);
            ?? L = w6.L(str, false);
            try {
                try {
                    m2.j(str2, "http save to file: " + ai5.a.b(inputStream, L, 0, 2, null), null);
                    f2VarD.disconnect();
                    B = kotlin.jvm.internal.o.b(strA, "application/zip");
                    try {
                        if (B != 0) {
                            w6.f(str3);
                            w6.v(str3);
                            if (w6.R(str, str3) != 0) {
                                stickerLoadInfo2.f183211m = 2;
                                e(false);
                                inputStream.close();
                                if (L != 0) {
                                    L.close();
                                    return;
                                }
                                return;
                            }
                            ou4.j jVar = new ou4.j();
                            kotlin.jvm.internal.o.g(str3, "<set-?>");
                            jVar.f322570c = str3;
                            jVar.c(str3);
                            if (jVar.a()) {
                                e(true);
                            } else {
                                stickerLoadInfo2.f183211m = 2;
                                e(false);
                            }
                        } else {
                            String strN = w6.N(str);
                            m2.j(str2, "download json " + strN, null);
                            int i16 = new JSONObject(strN).getJSONObject("base_resp").getInt("ret");
                            if (i16 == 1206) {
                                stickerLoadInfo2.f183211m = 4;
                            } else if (i16 != 1207) {
                                stickerLoadInfo2.f183211m = 2;
                            } else {
                                stickerLoadInfo2.f183211m = 5;
                            }
                            e(false);
                        }
                        inputStream.close();
                        r66 = L;
                        if (L == 0) {
                            return;
                        }
                    } catch (Exception e18) {
                        e = e18;
                        inputStream2 = L;
                        stickerLoadInfo = B;
                        m2.n(str2, e, "", new Object[0]);
                        stickerLoadInfo.f183211m = 1;
                        e(false);
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (inputStream2 != null) {
                            r66 = inputStream2;
                            r66.close();
                        }
                        return;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    inputStream2 = L;
                    r26 = inputStream2;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                    if (r26 != 0) {
                        r26.close();
                    }
                    throw th;
                }
            } catch (Exception e19) {
                e = e19;
                B = stickerLoadInfo2;
            }
            r66.close();
        } catch (Throwable th8) {
            th = th8;
        }
    }

    @Override // pj0.d
    public String d() {
        return this.f330822i;
    }

    @Override // pu4.o
    public void e(boolean z16) {
        m2.j(this.f330821h, "onResult: " + z16 + ", " + this.f330818f.f183211m, null);
        super.e(z16);
    }
}
