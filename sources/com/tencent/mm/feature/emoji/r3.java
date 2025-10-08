package com.tencent.mm.feature.emoji;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONObject;
import wq4.af0;

@cv4.b
/* loaded from: classes10.dex */
public final class r3 extends bv4.w implements com.tencent.mm.feature.emoji.api.o6 {

    /* renamed from: d */
    public final String f62610d = "MicroMsg.EmoticonAPICollectionJsApiService";

    /* JADX WARN: Removed duplicated region for block: B:78:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object Ba(java.lang.String r10, java.util.List r11, kotlin.coroutines.Continuation r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.emoji.r3.Ba(java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public IEmojiInfo Ca(String md52, String str) {
        kotlin.jvm.internal.o.g(md52, "md5");
        IEmojiInfo iEmojiInfoFa = Fa(md52, str);
        if (iEmojiInfoFa != null) {
            return iEmojiInfoFa;
        }
        EmojiInfo emojiInfo = new EmojiInfo();
        emojiInfo.field_md5 = md52;
        return emojiInfo;
    }

    public IEmojiInfo Fa(String md52, String str) {
        kotlin.jvm.internal.o.g(md52, "md5");
        EmojiInfo emojiInfoY = ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).fa().y(md52);
        if (emojiInfoY == null) {
            emojiInfoY = new EmojiInfo();
            emojiInfoY.field_md5 = md52;
            if (str == null) {
                return null;
            }
            af0 af0Var = new af0();
            byte[] bArrNa = Na(str);
            if (bArrNa != null) {
                try {
                    af0Var.parseFrom(bArrNa);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            if (!kotlin.jvm.internal.o.b(af0Var.f394713d, emojiInfoY.getMd5())) {
                return null;
            }
            ru1.m.a(af0Var, emojiInfoY);
        }
        return emojiInfoY;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x00d1 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x008b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object Ia(java.lang.String r9, kotlin.coroutines.Continuation r10) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.emoji.r3.Ia(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object Ka(java.lang.String r10, kotlin.coroutines.Continuation r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.emoji.r3.Ka(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void Ma(IEmojiInfo emojiInfo, boolean z16, di5.l callBack) {
        String strFa;
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        kotlin.jvm.internal.o.g(callBack, "callBack");
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        if (emojiInfo instanceof EmojiInfo) {
            h0Var.f292782d = (EmojiInfo) emojiInfo;
        } else {
            EmojiInfo emojiInfo2 = new EmojiInfo();
            h0Var.f292782d = emojiInfo2;
            emojiInfo2.field_md5 = emojiInfo.getMd5();
            ((EmojiInfo) h0Var.f292782d).field_aeskey = emojiInfo.getAesKey();
            ((EmojiInfo) h0Var.f292782d).field_cdnUrl = emojiInfo.k0();
            ((EmojiInfo) h0Var.f292782d).field_encrypturl = emojiInfo.O1();
            ((EmojiInfo) h0Var.f292782d).field_externMd5 = emojiInfo.n1();
            ((EmojiInfo) h0Var.f292782d).field_externUrl = emojiInfo.d0();
            ((EmojiInfo) h0Var.f292782d).field_tpurl = emojiInfo.A0();
            ((EmojiInfo) h0Var.f292782d).field_tpauthkey = emojiInfo.getAuthKey();
        }
        if (!((EmojiInfo) h0Var.f292782d).H0()) {
            up.h.f374649a.f((EmojiInfo) h0Var.f292782d, true, new x2(this, h0Var, z16, callBack));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f62610d, "already have local downloaded emoticon. md5:" + ((EmojiInfo) h0Var.f292782d).getMd5(), null);
        if (z16) {
            strFa = ((EmojiInfo) h0Var.f292782d).b0();
            kotlin.jvm.internal.o.f(strFa, "getDecryptPath(...)");
        } else {
            strFa = fa((EmojiInfo) h0Var.f292782d);
            if (strFa.length() == 0) {
                callBack.invoke("");
                return;
            }
        }
        callBack.invoke(strFa);
    }

    public final byte[] Na(String str) {
        try {
            return Base64.decode(str, 2);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.m("getEmojiInfo decode base64 fail.", "", e16);
            return null;
        }
    }

    public void Pa(Context context, String md52, String str) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(md52, "md5");
        da(md52, str);
        bx4.a aVar = new bx4.a();
        aVar.o(md52);
        ds2.b0 b0Var = (ds2.b0) bv4.n0.c(ds2.b0.class);
        ds2.r rVar = new ds2.r();
        rVar.f215816a = true;
        rVar.f215819d.f215830a = 5;
        ((b45.d0) b0Var).da(context, aVar, rVar);
    }

    public void Ra(Context context, String md52, String str, Integer num, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(md52, "md5");
        String strConcat = "goToEmoticonPreview: ".concat(md52);
        String str2 = this.f62610d;
        com.tencent.mm.sdk.platformtools.m2.j(str2, strConcat, null);
        vj.u uVar = new vj.u(md52, Ca(md52, str));
        uVar.f383170a = com.tencent.mm.sdk.platformtools.x8.j1(num, 44);
        uVar.f383174e = z16;
        com.tencent.mm.feature.emoji.api.p6 p6Var = (com.tencent.mm.feature.emoji.api.p6) bv4.n0.c(com.tencent.mm.feature.emoji.api.p6.class);
        if (p6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e(str2, "unable to get emoticon liteapp feature service", null);
        } else {
            ((t3) p6Var).aa(context, uVar);
        }
    }

    public void Sa(Context context, String md52, String str, int i16, String str2, Long l16, Integer num, Boolean bool, di5.a aVar, di5.a aVar2, di5.a aVar3) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(md52, "md5");
        EmojiInfo emojiInfo = (EmojiInfo) Ca(md52, str);
        nu1.a.b(emojiInfo, 0, 0, 0L, i16);
        com.tencent.mm.sdk.platformtools.m2.j(this.f62610d, "showSinglePage: md5:" + md52 + ", scene:" + i16 + ", addEmojiSource:" + num + ", showEntry:" + bool + ", liteAppId:" + str2 + ", liteAppUuid:" + l16, null);
        ru1.e.d(ru1.e.f349658a, context, emojiInfo, bool != null ? bool.booleanValue() : false, aVar, new o3(aVar2, l16, md52), null, 0, 0L, i16, num != null ? num.intValue() : 0, 0L, null, aVar3, null, 11488, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object Ta(android.content.Context r5, long r6, java.lang.String r8, kotlin.coroutines.Continuation r9) throws org.json.JSONException {
        /*
            r4 = this;
            boolean r5 = r9 instanceof com.tencent.mm.feature.emoji.p3
            if (r5 == 0) goto L13
            r5 = r9
            com.tencent.mm.feature.emoji.p3 r5 = (com.tencent.mm.feature.emoji.p3) r5
            int r0 = r5.f62576i
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r5.f62576i = r0
            goto L18
        L13:
            com.tencent.mm.feature.emoji.p3 r5 = new com.tencent.mm.feature.emoji.p3
            r5.<init>(r4, r9)
        L18:
            java.lang.Object r9 = r5.f62574g
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f62576i
            oh5.f0 r2 = oh5.f0.f319900a
            r3 = 1
            if (r1 == 0) goto L3d
            if (r1 != r3) goto L35
            long r6 = r5.f62573f
            java.lang.Object r8 = r5.f62572e
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r5 = r5.f62571d
            com.tencent.mm.feature.emoji.r3 r5 = (com.tencent.mm.feature.emoji.r3) r5
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: mu1.r0 -> L33
            goto L56
        L33:
            r6 = move-exception
            goto L93
        L35:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3d:
            kotlin.ResultKt.throwOnFailure(r9)
            du1.w r9 = new du1.w
            r1 = 2
            r9.<init>(r8, r1)
            r5.f62571d = r4     // Catch: mu1.r0 -> L91
            r5.f62572e = r8     // Catch: mu1.r0 -> L91
            r5.f62573f = r6     // Catch: mu1.r0 -> L91
            r5.f62576i = r3     // Catch: mu1.r0 -> L91
            java.lang.Object r9 = mu1.u0.a(r9, r5)     // Catch: mu1.r0 -> L91
            if (r9 != r0) goto L55
            return r0
        L55:
            r5 = r4
        L56:
            du1.w r9 = (du1.w) r9     // Catch: mu1.r0 -> L33
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            org.json.JSONObject r9 = new org.json.JSONObject
            r9.<init>()
            java.lang.String r0 = "status"
            r9.put(r0, r3)
            r5.put(r8, r9)
            java.lang.Class<i40.g0> r9 = i40.g0.class
            bv4.m r9 = bv4.n0.c(r9)
            i40.g0 r9 = (i40.g0) r9
            java.lang.String r0 = "onStoreEmoticonDownloadUpdate"
            com.tencent.mm.feature.lite.i r9 = (com.tencent.mm.feature.lite.i) r9
            r9.Ad(r6, r0, r5)
            java.lang.Class<com.tencent.mm.feature.emoji.b0> r5 = com.tencent.mm.feature.emoji.b0.class
            bv4.m r5 = bv4.n0.c(r5)
            com.tencent.mm.feature.emoji.b0 r5 = (com.tencent.mm.feature.emoji.b0) r5
            r5.getClass()
            com.tencent.mm.storage.r4 r5 = com.tencent.mm.storage.r4.f()
            uu4.d r5 = r5.b()
            r5.S0(r8)
            return r2
        L91:
            r6 = move-exception
            r5 = r4
        L93:
            java.lang.String r5 = r5.f62610d
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "uninstallEmoticon Failed to send net scene: "
            r7.<init>(r8)
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            r7 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r5, r6, r7)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.emoji.r3.Ta(android.content.Context, long, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public boolean aa(Context context, String md52, String str, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(md52, "md5");
        bq.v vVar = bq.v.f17352a;
        vVar.a(false);
        if (!vVar.c().getBoolean("custom_full", false)) {
            ((b0) bv4.n0.c(b0.class)).ma().W(context, da(md52, str), i16 + 1000000, null, -1, true, false, false, null, null, null, z16);
            return true;
        }
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
        r1Var.g(context.getString(R.string.c0g));
        r1Var.n(context.getString(R.string.byz));
        r1Var.b(new o2(context));
        r1Var.o();
        return false;
    }

    public final EmojiInfo da(String str, String str2) {
        EmojiInfo emojiInfoY = ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).fa().y(str);
        if (emojiInfoY == null) {
            emojiInfoY = new EmojiInfo();
            emojiInfoY.field_md5 = str;
            ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).fa().o(str, 65, 0, 0);
            if (str2 != null) {
                af0 af0Var = new af0();
                byte[] bArrNa = Na(str2);
                if (bArrNa != null) {
                    try {
                        af0Var.parseFrom(bArrNa);
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                    }
                }
                ru1.m.a(af0Var, emojiInfoY);
                ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).fa().m(emojiInfoY);
            }
        }
        return emojiInfoY;
    }

    public final String fa(EmojiInfo emojiInfo) {
        String str = emojiInfo.X0() + "_gif";
        if (com.tencent.mm.vfs.w6.l(str) <= 0) {
            String str2 = "convert wxam to gif for md5: " + emojiInfo.getMd5();
            String str3 = this.f62610d;
            com.tencent.mm.sdk.platformtools.m2.j(str3, str2, null);
            byte[] bArrAa = ((q0) ((com.tencent.mm.feature.emoji.api.z5) bv4.n0.c(com.tencent.mm.feature.emoji.api.z5.class))).aa(emojiInfo);
            if (bArrAa == null) {
                com.tencent.mm.sdk.platformtools.m2.e(str3, "failed to decode gif. delete origin file and return empty for user to retry", null);
                String strX0 = emojiInfo.X0();
                if (!com.tencent.mm.vfs.w6.k(strX0)) {
                    return "";
                }
                com.tencent.mm.vfs.w6.h(strX0);
                return "";
            }
            com.tencent.mm.vfs.w6.T(str, bArrAa, 0, bArrAa.length);
        }
        return str;
    }

    public final void ga(Context context, String str, String str2, String str3, long j16) {
        Intent intent = new Intent();
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(str);
        intent.putStringArrayListExtra("k_outside_expose_proof_item_list", arrayList);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            intent.putExtra("k_username", str3);
        } else {
            intent.putExtra("k_username", str2);
        }
        intent.putExtra("k_expose_msg_id", j16);
        intent.putExtra("k_expose_msg_type", 47);
        intent.putExtra("showShare", false);
        String KExposeH5Url = com.tencent.mm.ui.p2.f196340a;
        kotlin.jvm.internal.o.f(KExposeH5Url, "KExposeH5Url");
        String str4 = String.format(KExposeH5Url, Arrays.copyOf(new Object[]{51}, 1));
        kotlin.jvm.internal.o.f(str4, "format(...)");
        intent.putExtra("rawUrl", str4);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public void ma(Context context, Object obj, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(context, "context");
        if (obj instanceof hu1.h0) {
            ((hu1.h0) obj).b(context);
            return;
        }
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("emojiInfoBuf");
            int iOptInt = jSONObject.optInt("emotionScene");
            String strOptString2 = jSONObject.optString("sdkSessionId");
            EmojiInfo emojiInfo = new EmojiInfo();
            af0 af0Var = new af0();
            kotlin.jvm.internal.o.d(strOptString);
            byte[] bArrNa = Na(strOptString);
            if (bArrNa != null) {
                try {
                    af0Var.parseFrom(bArrNa);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            ru1.m.a(af0Var, emojiInfo);
            String md52 = emojiInfo.getMd5();
            kotlin.jvm.internal.o.f(md52, "getMd5(...)");
            if (md52.length() > 0) {
                hu1.h0 h0Var = new hu1.h0(emojiInfo);
                h0Var.f383251a = iOptInt;
                h0Var.f383254d = strOptString2;
                h0Var.b(context);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0198 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x01f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object sa(android.content.Context r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, int r34, int r35, kotlin.coroutines.Continuation r36) {
        /*
            Method dump skipped, instructions count: 614
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.emoji.r3.sa(android.content.Context, java.lang.String, java.lang.String, java.lang.String, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object ya(java.lang.String r6, kotlin.coroutines.Continuation r7) throws org.json.JSONException {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.tencent.mm.feature.emoji.t2
            if (r0 == 0) goto L13
            r0 = r7
            com.tencent.mm.feature.emoji.t2 r0 = (com.tencent.mm.feature.emoji.t2) r0
            int r1 = r0.f62645h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f62645h = r1
            goto L18
        L13:
            com.tencent.mm.feature.emoji.t2 r0 = new com.tencent.mm.feature.emoji.t2
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f62643f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f62645h
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r6 = r0.f62642e
            org.json.JSONObject r6 = (org.json.JSONObject) r6
            java.lang.Object r0 = r0.f62641d
            com.tencent.mm.feature.emoji.r3 r0 = (com.tencent.mm.feature.emoji.r3) r0
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: mu1.r0 -> L2f
            goto L57
        L2f:
            r7 = move-exception
            goto L6e
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            kotlin.ResultKt.throwOnFailure(r7)
            org.json.JSONObject r7 = new org.json.JSONObject
            r7.<init>()
            du1.p r2 = new du1.p     // Catch: mu1.r0 -> L69
            r2.<init>(r6)     // Catch: mu1.r0 -> L69
            r0.f62641d = r5     // Catch: mu1.r0 -> L69
            r0.f62642e = r7     // Catch: mu1.r0 -> L69
            r0.f62645h = r3     // Catch: mu1.r0 -> L69
            java.lang.Object r6 = mu1.u0.a(r2, r0)     // Catch: mu1.r0 -> L69
            if (r6 != r1) goto L53
            return r1
        L53:
            r0 = r5
            r4 = r7
            r7 = r6
            r6 = r4
        L57:
            du1.p r7 = (du1.p) r7     // Catch: mu1.r0 -> L2f
            com.tencent.mm.modelbase.o r7 = r7.f216123d
            com.tencent.mm.modelbase.n r7 = r7.f66621b
            com.tencent.mm.protobuf.f r7 = r7.f66604a
            wq4.p53 r7 = (wq4.p53) r7
            java.lang.String r7 = r7.f407101g
            java.lang.String r0 = "desc"
            r6.put(r0, r7)
            return r6
        L69:
            r6 = move-exception
            r0 = r5
            r4 = r7
            r7 = r6
            r6 = r4
        L6e:
            java.lang.String r0 = r0.f62610d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "emoticonPackButtonDesc Failed to send net scene: "
            r1.<init>(r2)
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            r1 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r7, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.emoji.r3.ya(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
