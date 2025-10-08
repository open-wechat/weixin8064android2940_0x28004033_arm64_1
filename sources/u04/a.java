package u04;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes4.dex */
public final class a implements com.tencent.mm.ui.tools.o0 {

    /* renamed from: a, reason: collision with root package name */
    public static final a f368788a = new a();

    @Override // com.tencent.mm.ui.tools.o0
    public final String a(String str) throws NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("genOutputPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicActivityResultPc$dealActivityResult$1");
        byte[] bytes = (str + System.currentTimeMillis()).getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        String str2 = l4.ma() + rj.k.g(bytes);
        SnsMethodCalculate.markEndTimeMs("genOutputPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicActivityResultPc$dealActivityResult$1");
        return str2;
    }
}
