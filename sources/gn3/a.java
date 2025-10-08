package gn3;

import com.tencent.mm.autogen.events.ScanBankCardResultEvent;
import dl.qs;
import fn3.j;

/* loaded from: classes10.dex */
public class a implements j {

    /* renamed from: a */
    public final /* synthetic */ b f254726a;

    public a(b bVar) {
        this.f254726a = bVar;
    }

    public void a(int i16, int i17, String str) {
        b bVar = this.f254726a;
        if (i16 != 0 || i17 != 0) {
            bVar.a(2, null);
            return;
        }
        ScanBankCardResultEvent scanBankCardResultEvent = new ScanBankCardResultEvent();
        qs qsVar = scanBankCardResultEvent.f52073g;
        qsVar.f213947a = str;
        qsVar.f213948b = null;
        scanBankCardResultEvent.e();
        bVar.a(3, null);
    }
}
