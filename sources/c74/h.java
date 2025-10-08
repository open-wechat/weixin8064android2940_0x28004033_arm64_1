package c74;

import com.tencent.mm.autogen.mmdata.rpt.MomentsVideoDownloadSourceStruct;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import oh5.f0;

/* loaded from: classes4.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f20256d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f20257e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, e eVar) {
        super(0);
        this.f20256d = str;
        this.f20257e = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        MomentsVideoDownloadSourceStruct momentsVideoDownloadSourceStruct;
        HashMap map = u.f20289b;
        String str = this.f20256d;
        MomentsVideoDownloadSourceStruct momentsVideoDownloadSourceStruct2 = (MomentsVideoDownloadSourceStruct) map.get(str);
        e eVar = this.f20257e;
        if (momentsVideoDownloadSourceStruct2 != null) {
            m2.j("MicroMsg.SnsVideoDownloadReporter", "SnsVideoDownloadReporter to report " + str + ", >> " + momentsVideoDownloadSourceStruct2.n() + ' ' + eVar + ' ' + Thread.currentThread().getName(), null);
            if (momentsVideoDownloadSourceStruct2.F <= 0 && momentsVideoDownloadSourceStruct2.H <= 0) {
                m2.e("MicroMsg.SnsVideoDownloadReporter", "struct is no to download, " + str, null);
                map.remove(str);
                return f0.f319900a;
            }
            momentsVideoDownloadSourceStruct2.k();
            momentsVideoDownloadSourceStruct = (MomentsVideoDownloadSourceStruct) map.remove(str);
        } else {
            momentsVideoDownloadSourceStruct = null;
        }
        if (momentsVideoDownloadSourceStruct == null) {
            m2.e("MicroMsg.SnsVideoDownloadReporter", "report >> " + str + " >> is no have struct, " + eVar, null);
        }
        return f0.f319900a;
    }
}
