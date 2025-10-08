package ho1;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.d3;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import nt0.p7;
import nt0.t7;
import vj.a8;

@cv4.b(dependencies = {a8.class, t7.class, p53.u0.class, x90.x.class})
/* loaded from: classes10.dex */
public final class f0 extends bv4.w implements p7 {

    /* renamed from: e */
    public static final w f263649e = new w(null);

    /* renamed from: d */
    public volatile v f263650d;

    public void aa(Context context, Bundle jumpChatArg) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(jumpChatArg, "jumpChatArg");
        f263649e.a(context, jumpChatArg);
    }

    public final oh5.l da() throws NoSuchAlgorithmException {
        r4 r4VarE = r4.E("mmkv_compress_original_media_unfinished", rg0.j1.b().h(), 1);
        String strS = r4VarE.s("clean_cache_estimated_detail");
        if (strS == null) {
            strS = "";
        }
        long jO = r4VarE.o("clean_cache_appbrand1") + r4VarE.o("clean_cache_appbrand2");
        long jO2 = r4VarE.o("clean_cache_cached_origin");
        io1.o0 o0VarH = io1.l0.f271564a.h();
        return new oh5.l(ph5.n0.e0(wk5.n0.a0(strS, new char[]{'#'}, false, 0, 6, null), "#", null, null, 0, null, new e0(o0VarH.f271623c, jO2, o0VarH.f271622b, jO), 30, null), strS);
    }

    public String fa(Context context, Bundle jumpChatArg) {
        String strC;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(jumpChatArg, "jumpChatArg");
        String[] stringArray = jumpChatArg.getStringArray("u");
        if (stringArray == null) {
            throw new IllegalArgumentException(jumpChatArg.toString());
        }
        if (stringArray.length != 1) {
            String string = context.getString(R.string.n8u, Integer.valueOf(stringArray.length));
            kotlin.jvm.internal.o.f(string, "getString(...)");
            return string;
        }
        String str = stringArray[0];
        if (d3.E4(str)) {
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            strC = nt0.x1.d(str, str);
        } else {
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            strC = nt0.x1.c(str);
        }
        String string2 = context.getString(R.string.n8v, strC);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        return string2;
    }

    public CharSequence ga(Context context, Bundle jumpChatArg, float f16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(jumpChatArg, "jumpChatArg");
        String[] stringArray = jumpChatArg.getStringArray("u");
        if (stringArray == null) {
            throw new IllegalArgumentException(jumpChatArg.toString());
        }
        String strFa = fa(context, jumpChatArg);
        if (stringArray.length != 1) {
            return strFa;
        }
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
        SpannableString spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(context, strFa, f16);
        kotlin.jvm.internal.o.d(spannableStringJ);
        return spannableStringJ;
    }

    public final void ma(o oVar) {
        v vVar = this.f263650d;
        if (vVar == null || oVar == null) {
            return;
        }
        vVar.f263748o = false;
        HashSet hashSet = vVar.f263738e;
        synchronized (hashSet) {
            hashSet.remove(oVar);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanService", "Clean cache callback removed: " + oVar, null);
    }

    public final void sa() throws NoSuchAlgorithmException {
        v vVar = this.f263650d;
        if (vVar == null) {
            r4 r4VarE = r4.E("mmkv_compress_original_media_unfinished", rg0.j1.b().h(), 1);
            r4VarE.remove("clean_cache_last_clean_size");
            r4VarE.remove("clean_cache_estimated_size");
            r4VarE.remove("clean_cache_session_id");
            r4VarE.remove("clean_cache_typed_deleted_size");
            r4VarE.remove("clean_cache_appbrand1");
            r4VarE.remove("clean_cache_appbrand2");
            r4VarE.remove("clean_cache_cached_origin");
            r4VarE.remove("clean_cache_cached_origin_image");
            r4VarE.remove("clean_cache_cached_origin_video");
            r4VarE.remove("clean_cache_estimated_detail");
            r4VarE.remove("clean_cache_reported");
            io1.l0 l0Var = io1.l0.f271564a;
            r4 r4Var = io1.l0.f271575l;
            r4Var.remove("mmkv_compress_original_media_last_task_compressed_size");
            r4Var.remove("mmkv_compress_original_media_last_task_send_compressed_size");
            r4Var.remove("mmkv_compress_original_media_last_task_recv_compressed_size");
            r4Var.remove("mmkv_compress_original_media_last_task_send_expected_size");
            r4Var.remove("mmkv_compress_original_media_last_task_recv_expected_size");
            return;
        }
        vVar.f263739f = 0L;
        vVar.f263740g = 0L;
        vVar.f263741h = 0L;
        vVar.f263742i = 0L;
        vVar.f263743j = 0L;
        vVar.f263744k = 0L;
        io1.l0 l0Var2 = io1.l0.f271564a;
        r4 r4Var2 = io1.l0.f271575l;
        r4Var2.remove("mmkv_compress_original_media_last_task_compressed_size");
        r4Var2.remove("mmkv_compress_original_media_last_task_send_compressed_size");
        r4Var2.remove("mmkv_compress_original_media_last_task_recv_compressed_size");
        r4Var2.remove("mmkv_compress_original_media_last_task_send_expected_size");
        r4Var2.remove("mmkv_compress_original_media_last_task_recv_expected_size");
        r4 r4Var3 = vVar.f263749p;
        r4Var3.remove("clean_cache_last_clean_size");
        r4Var3.remove("clean_cache_estimated_size");
        r4Var3.remove("clean_cache_session_id");
        r4Var3.remove("clean_cache_typed_deleted_size");
        r4Var3.remove("clean_cache_appbrand1");
        r4Var3.remove("clean_cache_appbrand2");
        r4Var3.remove("clean_cache_cached_origin");
        r4Var3.remove("clean_cache_cached_origin_image");
        r4Var3.remove("clean_cache_cached_origin_video");
        r4Var3.remove("clean_cache_estimated_detail");
        r4Var3.remove("clean_cache_reported");
    }

    public final String ya(int i16, o oVar) {
        long j16;
        k0 k0VarA = k0.f263672p.a(i16);
        v vVar = this.f263650d;
        if (vVar != null) {
            vVar.f263734a = k0VarA;
            vVar.f263745l = k0VarA.f263675b;
        } else {
            vVar = new v(this);
            vVar.f263734a = k0VarA;
            vVar.f263745l = k0VarA.f263675b;
            this.f263650d = vVar;
            vVar.e();
        }
        if (oVar != null) {
            HashSet hashSet = vVar.f263738e;
            synchronized (hashSet) {
                hashSet.add(oVar);
            }
            boolean zIsCanceled = vVar.f263737d.isCanceled();
            boolean zB = vVar.b();
            synchronized (vVar) {
                j16 = vVar.f263740g + vVar.f263741h + vVar.f263739f;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanService", "Clean cache callback registered: " + oVar, null);
            oVar.l4(zB, zIsCanceled, j16, vVar.f263744k);
        }
        return vVar.f263746m;
    }
}
