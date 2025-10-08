package wy4;

import android.net.Uri;
import android.util.Base64;
import com.tencent.mm.autogen.mmdata.rpt.MMBizExcerptsOpReportStruct;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import hx4.s1;
import java.net.URLDecoder;

@ym.c(exportInterface = s1.class)
/* loaded from: classes12.dex */
public final class f extends com.tencent.mm.ui.chatting.component.a implements s1 {

    /* renamed from: e, reason: collision with root package name */
    public static final f f418163e = new f();

    /* renamed from: f, reason: collision with root package name */
    public static final oh5.g f418164f = oh5.h.a(d.f418161d);

    /* renamed from: g, reason: collision with root package name */
    public static final oh5.g f418165g = oh5.h.a(e.f418162d);

    private f() {
    }

    public static final void i0(int i16, boolean z16, String str) {
        c cVar;
        c cVar2;
        if (str == null) {
            return;
        }
        f418163e.getClass();
        char[] cArr = z2.f182641a;
        String strB = z2.b(str.getBytes());
        oh5.g gVar = f418165g;
        if (((u2) ((oh5.n) gVar).getValue()).k(strB)) {
            Object obj = ((u2) ((oh5.n) gVar).getValue()).get(strB);
            kotlin.jvm.internal.o.d(obj);
            cVar2 = (c) obj;
        } else {
            try {
                Uri uri = Uri.parse(str);
                String queryParameter = uri.getQueryParameter("__biz");
                boolean z17 = x8.f182599a;
                if (queryParameter == null) {
                    queryParameter = "";
                }
                byte[] bArrDecode = Base64.decode(URLDecoder.decode(queryParameter), 0);
                kotlin.jvm.internal.o.d(bArrDecode);
                long jU = x8.U(new String(bArrDecode, wk5.c.f393260a), 0L);
                long jU2 = x8.U(uri.getQueryParameter("mid"), 0L);
                long jU3 = x8.U(uri.getQueryParameter("idx"), 0L);
                long jU4 = x8.U(uri.getQueryParameter("start"), 0L);
                long jU5 = x8.U(uri.getQueryParameter("end"), 0L);
                String queryParameter2 = uri.getQueryParameter("contentMd5");
                cVar = new c(jU, jU2, jU3, jU4, jU5, queryParameter2 == null ? "" : queryParameter2);
            } catch (Exception unused) {
                cVar = new c(0L, 0L, 0L, 0L, 0L, "");
            }
            ((u2) ((oh5.n) gVar).getValue()).put(strB, cVar);
            cVar2 = cVar;
        }
        long j16 = z16 ? 1L : 2L;
        MMBizExcerptsOpReportStruct mMBizExcerptsOpReportStruct = new MMBizExcerptsOpReportStruct();
        mMBizExcerptsOpReportStruct.f55936d = cVar2.f418155a;
        mMBizExcerptsOpReportStruct.f55937e = cVar2.f418156b;
        mMBizExcerptsOpReportStruct.f55938f = cVar2.f418157c;
        mMBizExcerptsOpReportStruct.f55939g = cVar2.f418158d;
        mMBizExcerptsOpReportStruct.f55940h = cVar2.f418159e;
        mMBizExcerptsOpReportStruct.f55941i = mMBizExcerptsOpReportStruct.b("content_md5", cVar2.f418160f, true);
        mMBizExcerptsOpReportStruct.f55943k = i16;
        mMBizExcerptsOpReportStruct.f55942j = j16;
        mMBizExcerptsOpReportStruct.m();
        mMBizExcerptsOpReportStruct.k();
    }
}
