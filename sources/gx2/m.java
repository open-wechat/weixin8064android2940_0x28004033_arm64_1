package gx2;

import com.tencent.mm.autogen.mmdata.rpt.SolitaireFormatInputEnterReportStruct;
import com.tencent.mm.storage.i8;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f256803d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f256804e;

    public m(p pVar, i8 i8Var) {
        this.f256804e = pVar;
        this.f256803d = i8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ConcurrentHashMap concurrentHashMap = this.f256804e.f256814c;
        i8 i8Var = this.f256803d;
        n nVar = (n) concurrentHashMap.remove(Long.valueOf(i8Var.getMsgId()));
        if (nVar != null) {
            SolitaireFormatInputEnterReportStruct solitaireFormatInputEnterReportStruct = new SolitaireFormatInputEnterReportStruct();
            solitaireFormatInputEnterReportStruct.f57924i = solitaireFormatInputEnterReportStruct.b("Identifier", nVar.f256808d, true);
            solitaireFormatInputEnterReportStruct.f57919d = solitaireFormatInputEnterReportStruct.b("ChatName", nVar.f256805a, true);
            solitaireFormatInputEnterReportStruct.f57920e = i8Var.P0();
            solitaireFormatInputEnterReportStruct.f57921f = nVar.f256806b;
            solitaireFormatInputEnterReportStruct.f57922g = 3L;
            solitaireFormatInputEnterReportStruct.f57923h = nVar.f256807c;
            solitaireFormatInputEnterReportStruct.k();
        }
    }
}
