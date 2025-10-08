package tw;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONObject;
import ph5.n0;

/* loaded from: classes8.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f367390d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f367391e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f367392f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f367393g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(w wVar, String str, String str2, String str3, Continuation continuation) {
        super(2, continuation);
        this.f367390d = wVar;
        this.f367391e = str;
        this.f367392f = str2;
        this.f367393g = str3;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f367390d, this.f367391e, this.f367392f, this.f367393g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        boolean zW;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        w wVar = this.f367390d;
        boolean z16 = wVar.f367398b;
        f0 f0Var = f0.f319900a;
        String str = this.f367391e;
        if (z16) {
            Iterable iterableT = w6.t(str, true);
            if (w6.k(str + "/and_file_count_check." + ((iterableT != null ? n0.N(iterableT) : 0) - 1))) {
                m2.j("Download.SuperDownloaderWrapCore", "#unzipToFolder is exist(new way), return", null);
                return f0Var;
            }
        } else {
            if (w6.t(str, false) != null) {
                m2.j("Download.SuperDownloaderWrapCore", "#unzipToFolder is exist(old way), return", null);
                return f0Var;
            }
        }
        String str2 = str + "_temp";
        String str3 = this.f367392f;
        int iR = 123456;
        if ((str3.length() == 0) || !w6.k(str3)) {
            zW = false;
        } else {
            m2.j("Download.SuperDownloaderWrapCore", "#checkAndMakeToReady-checkAndUnzip zipFilePath:" + str3 + " unzip it", null);
            w6.f(str2);
            w6.f(str);
            w6.v(str2);
            iR = w6.R(str3, str2);
            zW = w6.w(str2, str);
            if (wVar.f367398b) {
                Iterable iterableT2 = w6.t(str, true);
                int iN = iterableT2 != null ? n0.N(iterableT2) : 0;
                w6.e(str + "/and_file_count_check." + iN);
                StringBuilder sb6 = new StringBuilder("#unzipToFolder totalFileSize=");
                sb6.append(iN);
                m2.j("Download.SuperDownloaderWrapCore", sb6.toString(), null);
            }
        }
        m2.j("Download.SuperDownloaderWrapCore", "#unzipToFolder unzipStatus=" + iR + " moveDirStatus=" + zW, null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("reportFor", "unzip");
        jSONObject.put("url", this.f367393g);
        jSONObject.put("isSuccess", iR == 0 && zW);
        jSONObject.put("unzipStatus", iR);
        jSONObject.put("moveDirStatus", zW);
        di5.l lVar = wVar.f367401e;
        if (lVar != null) {
            lVar.invoke(jSONObject);
        }
        return f0Var;
    }
}
