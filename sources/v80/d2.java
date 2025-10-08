package v80;

import android.content.Intent;
import com.tencent.mm.autogen.events.DealQBarStrEvent;
import com.tencent.mm.modelscan.ScanCodeInfo;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r7;
import dl.s3;
import wq4.nk5;
import wq4.q70;
import wq4.yb4;

@cv4.b
/* loaded from: classes9.dex */
public final class d2 extends bv4.w implements w80.i2 {
    public final void aa(DealQBarStrEvent dealQBarStrEvent) {
        s3 s3Var = dealQBarStrEvent.f51426g;
        if (s3Var.f214068p == null) {
            s3Var.f214068p = new q70();
        }
        q70 q70Var = dealQBarStrEvent.f51426g.f214068p;
        if (q70Var.f408079d == null) {
            q70Var.f408079d = new nk5();
        }
    }

    public void da(DealQBarStrEvent dealQBarStrEvent, int i16, yb4 yb4Var) {
        kotlin.jvm.internal.o.g(dealQBarStrEvent, "dealQBarStrEvent");
        aa(dealQBarStrEvent);
        nk5 nk5Var = dealQBarStrEvent.f51426g.f214068p.f408079d;
        nk5Var.f405721d = i16;
        nk5Var.f405724g = yb4Var;
    }

    public void fa(Intent intent, ScanCodeInfo scanCodeInfo) {
        kotlin.jvm.internal.o.g(intent, "intent");
        if (scanCodeInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanExtService", "fillScanCodeInfo scanCodeInfo null and ignore", null);
        } else {
            intent.putExtra("scanCodeInfo", scanCodeInfo);
        }
    }

    public void ga(Intent intent, String codeContent, int i16) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(codeContent, "codeContent");
        if (codeContent.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanExtService", "fillScanCodeInfo codeContent empty and ignore", null);
        } else {
            fa(intent, new ScanCodeInfo(codeContent, i16));
        }
    }

    public String ma(String fileName) {
        kotlin.jvm.internal.o.g(fileName, "fileName");
        StringBuilder sb6 = new StringBuilder();
        r7 r7Var = q7.f199827a;
        sb6.append(vj0.b.i0("scan").o());
        sb6.append('/');
        sb6.append(fileName);
        return sb6.toString();
    }
}
