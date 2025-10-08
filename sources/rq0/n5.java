package rq0;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.material.MJMaterialInfo;
import java.util.HashMap;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class n5 extends ao0.p {
    public kotlinx.coroutines.q2 A;

    /* renamed from: w */
    public final MJMaterialInfo f348177w;

    /* renamed from: x */
    public final MJMaterialInfo f348178x;

    /* renamed from: y */
    public final MJMaterialInfo f348179y;

    /* renamed from: z */
    public volatile zj0.r0 f348180z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f348177w = new MJMaterialInfo(0, "publisher_title_6", 61132L, "", "http://wxapp.tc.qq.com/269/20304/stodownload?m=&filekey=30240201010410300e0202010d040253480400020215d8040d00000004627466730000000132&hy=SH&storeid=264db2f0e00081f93be38d92e0000010d00004f5053481748bbc1e654f0d95&bizid=1023", "", new HashMap());
        this.f348178x = new MJMaterialInfo(1, "publisher_text_9", 64539L, "", "http://wxapp.tc.qq.com/269/20304/stodownload?m=&filekey=30240201010410300e0202010d0402534804000202195c040d00000004627466730000000132&hy=SH&storeid=2652e4d87000b0c3abe38d92e0000010d00004f50534813b36031509d2b43d&bizid=1023", "http://wxapp.tc.qq.com/269/20303/stodownload?m=&filekey=30240201010410300e0202010d040253480400020202e8040d00000004627466730000000132&hy=SH&storeid=2652e4d8b0004c158be38d92e0000010d00004f4f534822181bc1e6ecb50ce&bizid=1023", ph5.c1.h(new oh5.l("support_multi_subtitles", "1")));
        this.f348179y = new MJMaterialInfo(1, "publisher_text_white", 69063L, "", "http://wxapp.tc.qq.com/269/20304/stodownload?m=&filekey=30240201010410300e0202010d04025348040002021a0b040d00000004627466730000000132&hy=SH&storeid=265659d1f000be851be38d92e0000010d00004f50534825f34b00b702d7f89&bizid=1023", "http://wxapp.tc.qq.com/269/20303/stodownload?m=&filekey=30240201010410300e0202010d040253480400020202ec040d00000004627466730000000132&hy=SH&storeid=265659d210000b5b4be38d92e0000010d00004f4f534806361b01e6e967006&bizid=1023", new HashMap());
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0036 A[Catch: all -> 0x00e6, TryCatch #1 {all -> 0x00e6, blocks: (B:56:0x000f, B:58:0x001c, B:60:0x0024, B:61:0x002c, B:64:0x0036, B:65:0x003e, B:67:0x005a, B:68:0x005d, B:70:0x0063, B:71:0x0066, B:75:0x00a9, B:77:0x00bd, B:78:0x00d1, B:88:0x00e2, B:89:0x00e5, B:86:0x00e0, B:72:0x0094, B:74:0x00a6, B:83:0x00db, B:84:0x00de), top: B:98:0x000f, inners: #0, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x003e A[Catch: all -> 0x00e6, TryCatch #1 {all -> 0x00e6, blocks: (B:56:0x000f, B:58:0x001c, B:60:0x0024, B:61:0x002c, B:64:0x0036, B:65:0x003e, B:67:0x005a, B:68:0x005d, B:70:0x0063, B:71:0x0066, B:75:0x00a9, B:77:0x00bd, B:78:0x00d1, B:88:0x00e2, B:89:0x00e5, B:86:0x00e0, B:72:0x0094, B:74:0x00a6, B:83:0x00db, B:84:0x00de), top: B:98:0x000f, inners: #0, #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void O3(rq0.n5 r11, com.tencent.maas.material.MJMaterialInfo r12, com.tencent.mm.vfs.r6 r13) {
        /*
            r11.getClass()
            java.lang.String r0 = ".zip"
            java.lang.String r1 = "MaterialResourceLoadUIC"
            java.lang.String r2 = "tryRegisterLocalMaterial "
            java.lang.String r3 = "materials/"
            java.lang.String r4 = "tryRegisterLocalMaterial: absolutePath "
            kotlin.Result$Companion r5 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> Le6
            java.lang.String r5 = r12.f29674b     // Catch: java.lang.Throwable -> Le6
            kotlin.jvm.internal.o.d(r5)     // Catch: java.lang.Throwable -> Le6
            zj0.r0 r6 = r11.f348180z     // Catch: java.lang.Throwable -> Le6
            r7 = 0
            r8 = 0
            if (r6 == 0) goto L33
            ls0.i5 r6 = (ls0.i5) r6     // Catch: java.lang.Throwable -> Le6
            boolean r9 = r6.a()     // Catch: java.lang.Throwable -> Le6
            if (r9 == 0) goto L2c
            java.lang.String r6 = "MaasMaterialManager"
            java.lang.String r9 = "loadMaterialPack when call is release"
            com.tencent.mm.sdk.platformtools.m2.s(r6, r9, r7)     // Catch: java.lang.Throwable -> Le6
            goto L33
        L2c:
            com.tencent.maas.material.MJMaterialManager r6 = r6.f299686a     // Catch: java.lang.Throwable -> Le6
            boolean r6 = r6.d(r5)     // Catch: java.lang.Throwable -> Le6
            goto L34
        L33:
            r6 = r8
        L34:
            if (r6 == 0) goto L3e
            java.lang.String r11 = "tryRegisterLocalMaterial: already load success"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r11, r7)     // Catch: java.lang.Throwable -> Le6
            goto Lfe
        L3e:
            com.tencent.mm.vfs.r6 r6 = new com.tencent.mm.vfs.r6     // Catch: java.lang.Throwable -> Le6
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Le6
            r9.<init>()     // Catch: java.lang.Throwable -> Le6
            java.lang.String r10 = r12.f29674b     // Catch: java.lang.Throwable -> Le6
            r9.append(r10)     // Catch: java.lang.Throwable -> Le6
            r9.append(r0)     // Catch: java.lang.Throwable -> Le6
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> Le6
            r6.<init>(r13, r9)     // Catch: java.lang.Throwable -> Le6
            boolean r13 = r6.m()     // Catch: java.lang.Throwable -> Le6
            if (r13 == 0) goto L5d
            r6.l()     // Catch: java.lang.Throwable -> Le6
        L5d:
            boolean r13 = r6.m()     // Catch: java.lang.Throwable -> Le6
            if (r13 != 0) goto L66
            r6.k()     // Catch: java.lang.Throwable -> Le6
        L66:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Le6
            r13.<init>(r4)     // Catch: java.lang.Throwable -> Le6
            java.lang.String r4 = r6.o()     // Catch: java.lang.Throwable -> Le6
            r13.append(r4)     // Catch: java.lang.Throwable -> Le6
            java.lang.String r13 = r13.toString()     // Catch: java.lang.Throwable -> Le6
            com.tencent.mm.sdk.platformtools.m2.j(r1, r13, r7)     // Catch: java.lang.Throwable -> Le6
            androidx.appcompat.app.AppCompatActivity r13 = r11.getActivity()     // Catch: java.lang.Throwable -> Le6
            android.content.res.AssetManager r13 = r13.getAssets()     // Catch: java.lang.Throwable -> Le6
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Le6
            r4.<init>(r3)     // Catch: java.lang.Throwable -> Le6
            r4.append(r5)     // Catch: java.lang.Throwable -> Le6
            r4.append(r0)     // Catch: java.lang.Throwable -> Le6
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> Le6
            java.io.InputStream r13 = r13.open(r0)     // Catch: java.lang.Throwable -> Le6
            java.lang.String r0 = r6.o()     // Catch: java.lang.Throwable -> Ldf
            java.io.OutputStream r0 = com.tencent.mm.vfs.w6.L(r0, r8)     // Catch: java.lang.Throwable -> Ldf
            kotlin.jvm.internal.o.d(r13)     // Catch: java.lang.Throwable -> Ld8
            kotlin.jvm.internal.o.d(r0)     // Catch: java.lang.Throwable -> Ld8
            r3 = 2
            ai5.a.b(r13, r0, r8, r3, r7)     // Catch: java.lang.Throwable -> Ld8
            ai5.b.a(r0, r7)     // Catch: java.lang.Throwable -> Ldf
            ai5.b.a(r13, r7)     // Catch: java.lang.Throwable -> Le6
            long r12 = r12.f29675c     // Catch: java.lang.Throwable -> Le6
            java.lang.String r0 = r6.o()     // Catch: java.lang.Throwable -> Le6
            java.lang.String r3 = "getAbsolutePath(...)"
            kotlin.jvm.internal.o.f(r0, r3)     // Catch: java.lang.Throwable -> Le6
            boolean r11 = r11.T3(r5, r12, r0)     // Catch: java.lang.Throwable -> Le6
            if (r11 == 0) goto Ld1
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Le6
            r11.<init>(r2)     // Catch: java.lang.Throwable -> Le6
            r11.append(r5)     // Catch: java.lang.Throwable -> Le6
            java.lang.String r12 = ": success"
            r11.append(r12)     // Catch: java.lang.Throwable -> Le6
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> Le6
            com.tencent.mm.sdk.platformtools.m2.j(r1, r11, r7)     // Catch: java.lang.Throwable -> Le6
        Ld1:
            oh5.f0 r11 = oh5.f0.f319900a     // Catch: java.lang.Throwable -> Le6
            java.lang.Object r11 = kotlin.Result.m311constructorimpl(r11)     // Catch: java.lang.Throwable -> Le6
            goto Lf1
        Ld8:
            r11 = move-exception
            throw r11     // Catch: java.lang.Throwable -> Lda
        Lda:
            r12 = move-exception
            ai5.b.a(r0, r11)     // Catch: java.lang.Throwable -> Ldf
            throw r12     // Catch: java.lang.Throwable -> Ldf
        Ldf:
            r11 = move-exception
            throw r11     // Catch: java.lang.Throwable -> Le1
        Le1:
            r12 = move-exception
            ai5.b.a(r13, r11)     // Catch: java.lang.Throwable -> Le6
            throw r12     // Catch: java.lang.Throwable -> Le6
        Le6:
            r11 = move-exception
            kotlin.Result$Companion r12 = kotlin.Result.INSTANCE
            java.lang.Object r11 = kotlin.ResultKt.createFailure(r11)
            java.lang.Object r11 = kotlin.Result.m311constructorimpl(r11)
        Lf1:
            java.lang.Throwable r11 = kotlin.Result.m314exceptionOrNullimpl(r11)
            if (r11 == 0) goto Lfe
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            com.tencent.mm.sdk.platformtools.m2.e(r1, r2, r11)
        Lfe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.n5.O3(rq0.n5, com.tencent.maas.material.MJMaterialInfo, com.tencent.mm.vfs.r6):void");
    }

    public final List P3(String materialID) {
        List listC;
        kotlin.jvm.internal.o.g(materialID, "materialID");
        zj0.r0 r0Var = this.f348180z;
        if (r0Var != null) {
            ls0.i5 i5Var = (ls0.i5) r0Var;
            if (i5Var.a()) {
                listC = null;
                com.tencent.mm.sdk.platformtools.m2.s("MaasMaterialManager", "cancelAll when call is release", null);
            } else {
                listC = i5Var.f299686a.c(materialID);
            }
            if (listC != null) {
                return listC;
            }
        }
        return ph5.p0.f327427d;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean Q3(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "materialID"
            kotlin.jvm.internal.o.g(r5, r0)
            zj0.r0 r0 = r4.f348180z
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L17
            ls0.i5 r0 = (ls0.i5) r0
            com.tencent.maas.material.MJMaterialManager r0 = r0.f299686a
            boolean r0 = r0.e(r5)
            if (r0 != r1) goto L17
            r0 = r1
            goto L18
        L17:
            r0 = r2
        L18:
            if (r0 != 0) goto L3f
            zj0.r0 r0 = r4.f348180z
            if (r0 == 0) goto L3a
            ls0.i5 r0 = (ls0.i5) r0
            boolean r3 = r0.a()
            if (r3 == 0) goto L30
            java.lang.String r5 = "MaasMaterialManager"
            java.lang.String r0 = "loadMaterialPack when call is release"
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.s(r5, r0, r3)
            r5 = r2
            goto L36
        L30:
            com.tencent.maas.material.MJMaterialManager r0 = r0.f299686a
            boolean r5 = r0.d(r5)
        L36:
            if (r5 != r1) goto L3a
            r5 = r1
            goto L3b
        L3a:
            r5 = r2
        L3b:
            if (r5 == 0) goto L3e
            goto L3f
        L3e:
            r1 = r2
        L3f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.n5.Q3(java.lang.String):boolean");
    }

    public final Object R3(int i16, Continuation continuation) {
        com.tencent.maas.material.g gVarA = com.tencent.maas.material.g.a(i16);
        if (gVarA == com.tencent.maas.material.g.None) {
            return null;
        }
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        g5 g5Var = new g5(nVar);
        zj0.r0 r0Var = this.f348180z;
        if (r0Var != null) {
            f5 f5Var = new f5(gVarA, g5Var);
            ls0.i5 i5Var = (ls0.i5) r0Var;
            if (i5Var.a()) {
                com.tencent.mm.sdk.platformtools.m2.s("MaasMaterialManager", "loadMaterialPack when call is release", null);
            } else {
                i5Var.f299686a.g(gVarA, f5Var);
            }
        }
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public final Object S3(String materialID, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MaterialResourceLoadUIC", "loadMaterialWithResult: materialID " + materialID, null);
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        h5 h5Var = h5.f347996d;
        i5 i5Var = new i5(nVar);
        kotlin.jvm.internal.o.g(materialID, "materialID");
        com.tencent.mm.sdk.platformtools.m2.j("MaterialResourceLoadUIC", "loadMaterial: materialID ".concat(materialID), null);
        zj0.r0 r0Var = this.f348180z;
        if (r0Var != null) {
            d5 d5Var = new d5(h5Var);
            e5 e5Var = new e5(materialID, i5Var);
            ls0.i5 i5Var2 = (ls0.i5) r0Var;
            if (i5Var2.a()) {
                com.tencent.mm.sdk.platformtools.m2.s("MaasMaterialManager", "loadMaterial when call is release", null);
            } else {
                i5Var2.f299686a.f(materialID, d5Var, e5Var);
            }
        }
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public final boolean T3(String materialID, long j16, String zipFilepath) {
        kotlin.jvm.internal.o.g(materialID, "materialID");
        kotlin.jvm.internal.o.g(zipFilepath, "zipFilepath");
        zj0.r0 r0Var = this.f348180z;
        if (r0Var == null) {
            return false;
        }
        ls0.i5 i5Var = (ls0.i5) r0Var;
        if (i5Var.a()) {
            com.tencent.mm.sdk.platformtools.m2.s("MaasMaterialManager", "loadMaterialPack when call is release", null);
            return false;
        }
        MJError mJErrorH = i5Var.f299686a.h(materialID, j16, zipFilepath);
        if (mJErrorH == null) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MaasMaterialManager", "registerLocalStickerMaterial errorCode  " + mJErrorH.f29625ec.getErrorCode() + " message " + mJErrorH.message, null);
        return false;
    }

    public final Object U3(Continuation continuation) {
        kotlinx.coroutines.q2 q2Var;
        Object objS;
        kotlinx.coroutines.q2 q2Var2 = this.A;
        boolean z16 = false;
        if (q2Var2 != null && ((kotlinx.coroutines.a) q2Var2).a()) {
            z16 = true;
        }
        return (z16 && (q2Var = this.A) != null && (objS = ((kotlinx.coroutines.b3) q2Var).S(continuation)) == uh5.a.f373049d) ? objS : oh5.f0.f319900a;
    }

    @Override // d05.o, d05.e, androidx.lifecycle.c1
    public void onCleared() {
        zj0.r0 r0Var = this.f348180z;
        if (r0Var != null) {
            ls0.i5 i5Var = (ls0.i5) r0Var;
            if (i5Var.a()) {
                com.tencent.mm.sdk.platformtools.m2.s("MaasMaterialManager", "cancelAll when call is release", null);
            } else {
                i5Var.f299686a.b();
            }
        }
        zj0.r0 r0Var2 = this.f348180z;
        if (r0Var2 != null) {
            ls0.i5 i5Var2 = (ls0.i5) r0Var2;
            i5Var2.f299689d = kotlinx.coroutines.l.d(i5Var2.f299687b, null, null, new ls0.h5(i5Var2, null), 3, null);
        }
        super.onCleared();
    }
}
