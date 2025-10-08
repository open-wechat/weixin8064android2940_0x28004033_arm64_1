package com.tencent.mm.plugin.finder.storage;

import android.text.TextUtils;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class j10 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final j10 f119847d = new j10();

    public j10() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        a20 a20Var = a20.f118939a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = ph5.c0.i(iw1.d0.clicfg_finder_ftpp_codec_reuse_model_list_0, iw1.d0.clicfg_finder_ftpp_codec_reuse_model_list_1, iw1.d0.clicfg_finder_ftpp_codec_reuse_model_list_2, iw1.d0.clicfg_finder_ftpp_codec_reuse_model_list_3, iw1.d0.clicfg_finder_ftpp_codec_reuse_model_list_4, iw1.d0.clicfg_finder_ftpp_codec_reuse_model_list_5, iw1.d0.clicfg_finder_ftpp_codec_reuse_model_list_6, iw1.d0.clicfg_finder_ftpp_codec_reuse_model_list_7, iw1.d0.clicfg_finder_ftpp_codec_reuse_model_list_8, iw1.d0.clicfg_finder_ftpp_codec_reuse_model_list_9).iterator();
        boolean z16 = false;
        while (it.hasNext()) {
            String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa((iw1.d0) it.next(), (String) ((oh5.n) a20.A).getValue(), true);
            if (!TextUtils.isEmpty(strFa)) {
                try {
                    JSONObject jSONObject = new JSONObject(strFa);
                    if (jSONObject.getInt("mode") == 1) {
                        JSONArray jSONArray = jSONObject.getJSONArray("whitelist");
                        int length = jSONArray.length();
                        int i16 = 0;
                        while (true) {
                            if (i16 >= length) {
                                break;
                            }
                            if (wk5.i0.n(vn.w0.m(), jSONArray.getString(i16), true)) {
                                z16 = true;
                                break;
                            }
                            i16++;
                        }
                        if (z16) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("FinderConfig", th6, "", new Object[0]);
                }
            }
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1505L, 9L, z16 ? 1L : 0L);
        com.tencent.mm.sdk.platformtools.m2.j("FinderConfig", "checkEnableCodecReuse enableCodecReuse:" + z16 + " duration:" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        return Boolean.valueOf(z16);
    }
}
