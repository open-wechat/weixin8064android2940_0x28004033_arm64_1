package bz1;

import android.content.Context;
import android.database.MatrixCursor;
import com.tencent.mm.autogen.events.ExtRecordEvent;
import com.tencent.mm.autogen.events.ExtVoiceFileNameToMsgIdEvent;
import com.tencent.mm.plugin.ext.key.AESUtil;
import com.tencent.mm.plugin.ext.provider.ExtControlProviderMsg;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.storage.d3;
import dl.a9;
import dl.q8;
import dl.r8;

/* loaded from: classes9.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f18696d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f18697e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xo4.b f18698f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String[] f18699g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ExtControlProviderMsg f18700h;

    public c(ExtControlProviderMsg extControlProviderMsg, int i16, long j16, xo4.b bVar, String[] strArr) {
        this.f18700h = extControlProviderMsg;
        this.f18696d = i16;
        this.f18697e = j16;
        this.f18698f = bVar;
        this.f18699g = strArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        String[] strArr = this.f18699g;
        xo4.b bVar = this.f18698f;
        ExtControlProviderMsg extControlProviderMsg = this.f18700h;
        int i16 = this.f18696d;
        if (i16 == 1) {
            d3 d3VarFa = uy1.k.ga().fa(this.f18697e);
            if (d3VarFa == null || ((int) d3VarFa.f61774x2) <= 0) {
                extControlProviderMsg.k(3);
                bVar.a();
                return;
            }
            ExtRecordEvent extRecordEvent = new ExtRecordEvent();
            q8 q8Var = extRecordEvent.f51554g;
            q8Var.f213905a = 1;
            q8Var.f213906b = d3VarFa.h1();
            if (!extRecordEvent.e()) {
                extControlProviderMsg.k(4);
                bVar.a();
                return;
            }
            extControlProviderMsg.f94353o = new MatrixCursor(ExtControlProviderMsg.f94349w);
            int i17 = (int) d3VarFa.f61774x2;
            r8 r8Var = extRecordEvent.f51555h;
            if (i17 <= 0 || !r8Var.f213982a) {
                extControlProviderMsg.f94353o.addRow(new Object[]{strArr[1], 2, "0"});
                extControlProviderMsg.k(3);
            } else {
                extControlProviderMsg.f94353o.addRow(new Object[]{strArr[1], 1, "0"});
                extControlProviderMsg.k(0);
            }
            boolean z16 = r8Var.f213982a;
            String str = r8Var.f213983b;
        } else if (i16 == 2) {
            ExtRecordEvent extRecordEvent2 = new ExtRecordEvent();
            extRecordEvent2.f51554g.f213905a = 2;
            if (!extRecordEvent2.e()) {
                extControlProviderMsg.k(4);
                bVar.a();
                return;
            }
            r8 r8Var2 = extRecordEvent2.f51555h;
            String str2 = r8Var2.f213983b;
            extControlProviderMsg.f94353o = new MatrixCursor(ExtControlProviderMsg.f94349w);
            ExtVoiceFileNameToMsgIdEvent extVoiceFileNameToMsgIdEvent = new ExtVoiceFileNameToMsgIdEvent();
            extVoiceFileNameToMsgIdEvent.f51563g.f214725a = str2;
            if (!extVoiceFileNameToMsgIdEvent.e()) {
                extControlProviderMsg.k(4);
                extControlProviderMsg.f94353o.close();
                bVar.a();
                return;
            }
            a9 a9Var = extVoiceFileNameToMsgIdEvent.f51564h;
            long j16 = a9Var.f212291a;
            long j17 = a9Var.f212291a;
            if (j17 > 0) {
                try {
                    if (r8Var2.f213982a) {
                        Context context = a3.f181960a;
                        if (context == null || !w4.s(context)) {
                            extControlProviderMsg.f94353o.addRow(new Object[]{strArr[1], 6, AESUtil.b(j17)});
                            extControlProviderMsg.k(4);
                        } else {
                            extControlProviderMsg.f94353o.addRow(new Object[]{strArr[1], 1, AESUtil.b(j17)});
                            extControlProviderMsg.k(0);
                        }
                    } else {
                        extControlProviderMsg.f94353o.addRow(new Object[]{strArr[1], 4, AESUtil.b(j17)});
                        extControlProviderMsg.k(4);
                    }
                } catch (Exception e16) {
                    m2.s("MicroMsg.ExtControlProviderMsg", e16.getMessage(), null);
                    m2.n("MicroMsg.ExtControlProviderMsg", e16, "", new Object[0]);
                    extControlProviderMsg.k(4);
                }
            } else {
                extControlProviderMsg.k(3);
            }
        }
        bVar.a();
    }
}
