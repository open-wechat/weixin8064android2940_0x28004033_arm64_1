package es4;

import com.tencent.mm.repairer.config.textstatus.multiple.RepairerGroupTextStatusMultipleTest;
import java.util.List;
import ph5.c0;
import ur4.c;

/* loaded from: classes3.dex */
public abstract class b extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_".concat(getClass().getName());
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupTextStatusMultipleTest.class;
    }

    @Override // ur4.c
    public List m() {
        return c0.k("\u9ed8\u8ba4(x\u5b9e\u9a8c)", "\u5f3a\u5236\u4f7f\u7528", "\u5f3a\u5236\u4e0d\u4f7f\u7528");
    }

    @Override // ur4.c
    public List n() {
        return c0.k("0", "2", "3");
    }
}
